package com.dragonminez.common.network;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

/**
 * The per-loader packet transport, discovered through {@code ServiceLoader} by
 * {@link NetworkHandler#register()}.
 *
 * <p>Each node ships exactly one implementation in its own source tree (the glue the
 * shared sources must not reference by class): the forge node's wraps a
 * {@code SimpleChannel} with the protocol handshake, the fabric node's registers
 * play-networking receivers. Both walk {@link PacketTable#entries()} in table order, so
 * packet IDs are identical across loaders.
 *
 * <p>Discovered via {@code META-INF/services} in the node's resources - the shared
 * sources never import loader classes (issue HexaHexes/dragonminez#111).
 */
public interface NetworkTransport {

	/** Wires the table entries onto the loader's transport. */
	void setup();

	/** Sends a packet to the server; client-side only. */
	<MSG> void sendToServer(MSG message);

	/** Sends a packet to one player; server-side. */
	<MSG> void sendToPlayer(MSG message, ServerPlayer player);

	/** Sends a packet to every connected player; server-side. */
	<MSG> void sendToAllPlayers(MSG message);

	/** Sends a packet to every player tracking the entity, including the entity itself if a player. */
	<MSG> void sendToTrackingEntityAndSelf(MSG message, Entity entity);

	/** Sends a packet to every player tracking the entity. */
	<MSG> void sendToTrackingEntity(MSG message, Entity entity);
}
