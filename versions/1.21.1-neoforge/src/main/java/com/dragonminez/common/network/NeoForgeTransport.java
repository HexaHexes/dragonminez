package com.dragonminez.common.network;

import com.dragonminez.Reference;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import io.netty.buffer.Unpooled;
import java.util.function.Consumer;

/**
 * The neoforge node's transport (issue #106, phase 2): one wrapper payload
 * carries the table entry's id plus its encoded bytes - the payload system
 * routes by wrapper type, and the handler dispatches to the packet table by
 * the id. This keeps the table-driven shape (the same encoder/decoder/handler
 * triples the fabric transport walks) without a payload class per packet.
 *
 * <p>The registration happens through {@link RegisterPayloadHandlersEvent} on
 * the mod bus (the neoforge window for payload handlers); the bootstrap hands
 * the bus over via {@link #attach(IEventBus)} before the init chain. Both
 * directions register through {@code playBidirectional} - the flow check in
 * {@link #receive} drops the protocol-violating combinations.
 */
public final class NeoForgeTransport implements NetworkTransport {

	/** The wrapper payload: the table entry's id and its encoded body. */
	public record DmzPacket(String id, byte[] data) implements CustomPacketPayload {
		public static final CustomPacketPayload.Type<DmzPacket> TYPE =
				new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "main"));
		public static final StreamCodec<FriendlyByteBuf, DmzPacket> STREAM_CODEC = StreamCodec.composite(
				ByteBufCodecs.STRING_UTF8, DmzPacket::id,
				ByteBufCodecs.byteArray(2_000_000), DmzPacket::data,
				DmzPacket::new);

		@Override
		public Type<? extends CustomPacketPayload> type() {
			return TYPE;
		}
	}

	private static IEventBus modBus;

	/**
	 * Hands the mod's event bus to the transport and registers the payload
	 * handlers immediately (called from the mod constructor).
	 *
	 * <p>The neoforge payload registration window is
	 * {@link RegisterPayloadHandlersEvent} on the mod bus - earlier than the
	 * {@link NetworkHandler#register()} call the {@link NetworkTransport#setup()}
	 * contract assumes, and {@code NetworkHandler} is gated on this node's
	 * interim compile, so the attachment is the registration point here rather
	 * than the {@code NetworkHandler}-driven flow the other nodes use.
	 */
	public static void attach(IEventBus eventBus) {
		modBus = eventBus;
		eventBus.addListener((RegisterPayloadHandlersEvent event) -> {
			var registrar = event.registrar("1");
			registrar.playBidirectional(DmzPacket.TYPE, DmzPacket.STREAM_CODEC, NeoForgeTransport::receive);
		});
	}

	private NeoForgeTransport() {}

	@Override
	public void setup() {
		// The payload handlers registered at attach() (see above) - the
		// NetworkHandler-driven setup call is a no-op here.
	}

	/** A packet context for a serverbound receiver. */
	private record ServerContext(MinecraftServer server, ServerPlayer player, IPayloadContext ctx) implements PacketContext {
		@Override
		public void enqueueWork(Runnable run) {
			ctx.enqueueWork(run);
		}

		@Override
		public void setPacketHandled(boolean handled) {
			// The payload system consumes the packet by handling it; there is no
			// handled flag to set.
		}

		@Override
		public ServerPlayer sender() {
			return player;
		}

		@Override
		public boolean isClientSide() {
			return false;
		}
	}

	/** A packet context for a clientbound receiver (no sender). */
	private record ClientContext(IPayloadContext ctx) implements PacketContext {
		@Override
		public void enqueueWork(Runnable run) {
			ctx.enqueueWork(run);
		}

		@Override
		public void setPacketHandled(boolean handled) {
		}

		@Override
		public ServerPlayer sender() {
			return null;
		}

		@Override
		public boolean isClientSide() {
			return true;
		}
	}

	private static ResourceLocation identifier(Class<?> type) {
		return ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, type.getSimpleName().toLowerCase());
	}

	private static String identifierString(Class<?> type) {
		return Reference.MOD_ID + ":" + type.getSimpleName().toLowerCase();
	}

	@SuppressWarnings("unchecked")
	private static <T> PacketTable.Entry<T> cast(PacketTable.Entry<?> entry) {
		return (PacketTable.Entry<T>) entry;
	}

	private static void receive(DmzPacket packet, IPayloadContext ctx) {
		PacketTable.Entry<?> entry = null;
		for (PacketTable.Entry<?> e : PacketTable.entries()) {
			if (identifierString(e.type()).equals(packet.id())) {
				entry = e;
				break;
			}
		}
		if (entry == null) {
			throw new IllegalStateException("Unregistered packet id: " + packet.id());
		}
		boolean clientbound = entry.direction() == PacketTable.Direction.TO_CLIENT;
		boolean flowMatches = clientbound
				? ctx.flow() == net.minecraft.network.protocol.PacketFlow.CLIENTBOUND
				: ctx.flow() == net.minecraft.network.protocol.PacketFlow.SERVERBOUND;
		if (!flowMatches) return;

		if (clientbound) {
			decodeAndDispatch(cast(entry), packet.data(), new ClientContext(ctx));
		} else if (ctx.player() instanceof ServerPlayer player) {
			MinecraftServer server = player.getServer();
			decodeAndDispatch(cast(entry), packet.data(), new ServerContext(server, player, ctx));
		}
	}

	private static <T> void decodeAndDispatch(PacketTable.Entry<T> entry, byte[] data, PacketContext context) {
		T message;
		try {
			FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.wrappedBuffer(data));
			message = entry.decoder().apply(buf);
		} catch (Exception e) {
			throw new IllegalStateException("Failed to decode the packet payload", e);
		}
		Runnable dispatch = () -> entry.handler().accept(message, context);
		if (entry.mainThread()) {
			context.enqueueWork(dispatch);
		} else {
			dispatch.run();
		}
	}

	private static <T> DmzPacket encode(PacketTable.Entry<T> entry, T message) {
		FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
		entry.encoder().accept(message, buf);
		return new DmzPacket(identifierString(entry.type()), buf.array());
	}

	private static <MSG> PacketTable.Entry<MSG> entryFor(MSG message) {
		for (PacketTable.Entry<?> entry : PacketTable.entries()) {
			if (entry.type().isInstance(message)) return castFor(entry);
		}
		throw new IllegalArgumentException("Unregistered packet type: " + message.getClass());
	}

	@SuppressWarnings("unchecked")
	private static <MSG> PacketTable.Entry<MSG> castFor(PacketTable.Entry<?> entry) {
		return (PacketTable.Entry<MSG>) entry;
	}

	public <MSG> void sendToServer(MSG message) {
		PacketDistributor.sendToServer(encode(entryFor(message), message));
	}

	public <MSG> void sendToPlayer(MSG message, ServerPlayer player) {
		PacketDistributor.sendToPlayer(player, encode(entryFor(message), message));
	}

	public <MSG> void sendToAllPlayers(MSG message) {
		PacketDistributor.sendToAllPlayers(encode(entryFor(message), message));
	}

	public <MSG> void sendToTrackingEntityAndSelf(MSG message, Entity entity) {
		PacketDistributor.sendToPlayersTrackingEntityAndSelf(entity, encode(entryFor(message), message));
	}

	public <MSG> void sendToTrackingEntity(MSG message, Entity entity) {
		PacketDistributor.sendToPlayersTrackingEntity(entity, encode(entryFor(message), message));
	}
}
