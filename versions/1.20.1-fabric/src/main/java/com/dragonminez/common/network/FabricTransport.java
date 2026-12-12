package com.dragonminez.common.network;

import com.dragonminez.Reference;
import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

import java.util.function.Consumer;

/**
 * The fabric node's transport: registers one play-networking receiver per table entry
 * and implements the send helpers {@link NetworkHandler}'s gated bodies call.
 *
 * <p>Receivers derive their {@link ResourceLocation} from the packet class's simple
 * name ({@code dragonminez:<lowercase name>}), so the sender and receiver agree
 * without a shared ID registry. Fabric's play receivers already run on the server
 * thread; {@code mainThread=false} entries run as-received, matching Forge's
 * {@code consumerNetworkThread}, and main-thread entries are deferred through
 * {@code server.execute} exactly like Forge's {@code consumerMainThread}.
 *
 * <p>Wrapped in a fabric gate by the stonecutter preprocessing (issue
 * HexaHexes/dragonminez#111) - the forge node never sees this class.
 */
public final class FabricTransport implements NetworkTransport {

	private FabricTransport() {}

	/** A packet context for a serverbound receiver. */
	private record ServerContext(MinecraftServer server, ServerPlayer player) implements PacketContext {
		@Override
		public void enqueueWork(Runnable run) {
			server.execute(run);
		}

		@Override
		public void setPacketHandled(boolean handled) {
			// Fabric play receivers consume the packet by handling it; there is no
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
	private record ClientContext(net.minecraft.client.Minecraft client) implements PacketContext {
		@Override
		public void enqueueWork(Runnable run) {
			client.execute(run);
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
		return new ResourceLocation(Reference.MOD_ID, type.getSimpleName().toLowerCase());
	}

	@SuppressWarnings("unchecked")
	private static <T> PacketTable.Entry<T> cast(PacketTable.Entry<?> entry) {
		return (PacketTable.Entry<T>) entry;
	}

	@Override
	public void setup() {
		for (PacketTable.Entry<?> entry : PacketTable.entries()) {
			PacketTable.Entry<Object> typed = cast(entry);
			ResourceLocation id = identifier(typed.type());
			if (typed.direction() == PacketTable.Direction.TO_SERVER) {
				ServerPlayNetworking.registerGlobalReceiver(id, (server, player, handler, buf, responseSender) ->
						receive(typed, id, buf, new ServerContext(server, player)));
			}
		}
	}

	/**
	 * Client-side registration of the clientbound receivers. Called from the client
	 * entrypoint - {@code ClientPlayNetworking} is client-only and this class must stay
	 * server-loadable for the send helpers.
	 */
	public static void setupClient() {
		for (PacketTable.Entry<?> entry : PacketTable.entries()) {
			PacketTable.Entry<Object> typed = cast(entry);
			if (typed.direction() != PacketTable.Direction.TO_CLIENT) continue;
			ResourceLocation id = identifier(typed.type());
			ClientPlayNetworking.registerGlobalReceiver(id, (client, handler, buf, responseSender) ->
					receive(typed, id, buf, new ClientContext(client)));
		}
	}

	private static <T> void receive(PacketTable.Entry<T> entry, ResourceLocation id, FriendlyByteBuf buf,
			PacketContext context) {
		T message;
		try {
			message = entry.decoder().apply(buf);
		} catch (Exception e) {
			throw new IllegalStateException("Failed to decode " + id, e);
		}
		Runnable dispatch = () -> entry.handler().accept(message, context);
		if (entry.mainThread()) {
			context.enqueueWork(dispatch);
		} else {
			dispatch.run();
		}
	}

	private static <T> FriendlyByteBuf encode(PacketTable.Entry<T> entry, T message) {
		FriendlyByteBuf buf = PacketByteBufs.create();
		entry.encoder().accept(message, buf);
		return buf;
	}

	private static ResourceLocation identifierOf(Object message) {
		return identifier(message.getClass());
	}

	public <MSG> void sendToServer(MSG message) {
		ClientPlayNetworking.send(identifierOf(message), encode(entryFor(message), message));
	}

	public <MSG> void sendToPlayer(MSG message, ServerPlayer player) {
		ServerPlayNetworking.send(player, identifierOf(message), encode(entryFor(message), message));
	}

	public <MSG> void sendToAllPlayers(MSG message) {
		MinecraftServer server = currentServer();
		PacketTable.Entry<MSG> entry = entryFor(message);
		FriendlyByteBuf buf = encode(entry, message);
		ResourceLocation id = identifier(message.getClass());
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			// each send needs an independent reader index; copy() returns the raw
			// ByteBuf, so re-wrap it into the FriendlyByteBuf fabric's send expects
			ServerPlayNetworking.send(player, id, new FriendlyByteBuf(buf.copy()));
		}
	}

	public <MSG> void sendToTrackingEntityAndSelf(MSG message, Entity entity) {
		for (ServerPlayer player : trackingPlayers(entity, true)) {
			sendToPlayer(message, player);
		}
	}

	public <MSG> void sendToTrackingEntity(MSG message, Entity entity) {
		for (ServerPlayer player : trackingPlayers(entity, false)) {
			sendToPlayer(message, player);
		}
	}

	private static Iterable<ServerPlayer> trackingPlayers(Entity entity, boolean includeSelf) {
		ServerLevel level = (ServerLevel) entity.level();
		return level.getChunkSource().chunkMap.getPlayers(entity.chunkPosition(), includeSelf);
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

	/** The running server - send helpers are server-side; a client send path uses {@link #sendToServer}. */
	private static MinecraftServer currentServer() {
		net.fabricmc.loader.api.FabricLoader loader = net.fabricmc.loader.api.FabricLoader.getInstance();
		var server = loader.getGameInstance();
		if (server instanceof MinecraftServer s) return s;
		throw new IllegalStateException("No integrated server running - sendToAllPlayers is server-side only");
	}
}
