package com.dragonminez.common.network;

import com.dragonminez.Reference;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

/**
 * The forge node's {@link NetworkTransport}: a {@code SimpleChannel} walking the shared
 * {@link PacketTable} in registration order, with the 1.20.1 wire protocol handshake.
 *
 * <p>Lives in this node's own source tree - the shared sources never reference it
 * (discovered through {@code META-INF/services}, issue HexaHexes/dragonminez#111).
 * Packet IDs are the table's registration indices, so the wire layout matches the
 * pre-migration line exactly.
 */
public class ForgeTransport implements NetworkTransport {

	private SimpleChannel channel;

	@Override
	public void setup() {
		SimpleChannel net = NetworkRegistry.ChannelBuilder
				.named(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "network"))
				.networkProtocolVersion(NetworkHandler::protocolVersion)
				// The handshake rule: exact protocol string equality, both directions.
				.clientAcceptedVersions(v -> NetworkHandler.protocolVersion().equals(v))
				.serverAcceptedVersions(v -> NetworkHandler.protocolVersion().equals(v))
				.simpleChannel();

		channel = net;

		for (PacketTable.Entry<?> entry : PacketTable.entries()) {
			registerEntry(net, entry);
		}
	}

	/**
	 * Registers one table entry on the SimpleChannel. The ID must be the table index -
	 * packet IDs are registration indices on the wire.
	 */
	private static <T> void registerEntry(SimpleChannel net, PacketTable.Entry<T> entry) {
		NetworkDirection direction = entry.direction() == PacketTable.Direction.TO_SERVER
				? NetworkDirection.PLAY_TO_SERVER
				: NetworkDirection.PLAY_TO_CLIENT;
		// Explicitly typed: Forge's consumerMainThread/consumerNetworkThread each have
		// two overloads (BiConsumer and ToBooleanBiFunction), and an implicitly-typed
		// lambda is ambiguous between them.
		BiConsumer<T, Supplier<NetworkEvent.Context>> consumer =
				(msg, ctx) -> entry.handler().accept(msg, forgeContext(ctx));
		var builder = net.messageBuilder(entry.type(), entry.id(), direction)
				.decoder(entry.decoder())
				.encoder(entry.encoder());
		if (entry.mainThread()) {
			builder.consumerMainThread(consumer);
		} else {
			builder.consumerNetworkThread(consumer);
		}
		builder.add();
	}

	/** Adapts Forge's lazy context supplier to the shared {@link PacketContext}. */
	private static PacketContext forgeContext(Supplier<NetworkEvent.Context> ctx) {
		return new PacketContext() {
			@Override
			public void enqueueWork(Runnable run) {
				ctx.get().enqueueWork(run);
			}

			@Override
			public void setPacketHandled(boolean handled) {
				ctx.get().setPacketHandled(handled);
			}

			@Override
			public ServerPlayer sender() {
				return ctx.get().getSender();
			}

			@Override
			public boolean isClientSide() {
				return ctx.get().getDirection() == NetworkDirection.PLAY_TO_CLIENT;
			}
		};
	}

	@Override
	public <MSG> void sendToServer(MSG message) {
		channel.sendToServer(message);
	}

	@Override
	public <MSG> void sendToPlayer(MSG message, ServerPlayer player) {
		channel.send(PacketDistributor.PLAYER.with(() -> player), message);
	}

	@Override
	public <MSG> void sendToAllPlayers(MSG message) {
		channel.send(PacketDistributor.ALL.noArg(), message);
	}

	@Override
	public <MSG> void sendToTrackingEntityAndSelf(MSG message, Entity entity) {
		channel.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> entity), message);
	}

	@Override
	public <MSG> void sendToTrackingEntity(MSG message, Entity entity) {
		channel.send(PacketDistributor.TRACKING_ENTITY.with(() -> entity), message);
	}
}
