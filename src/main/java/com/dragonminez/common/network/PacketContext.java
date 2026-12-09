package com.dragonminez.common.network;

import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;

import javax.annotation.Nullable;

/**
 * The loader-agnostic context a packet's {@code handle} runs against. Both loaders
 * hand their own context object to a receiver; this interface is the shape every
 * packet handler is written against, so the handler bodies never import a loader
 * network class.
 *
 * <p>Replaces Forge's {@code Supplier<NetworkEvent.Context>} in the packet handlers
 * (issue HexaHexes/dragonminez#111): the operations the handlers actually use are
 * {@code enqueueWork}, {@code setPacketHandled}, {@code getSender} and the direction
 * test, all represented here.
 */
public interface PacketContext {

	/** Runs the work on the game (main) thread; on the client that is the client thread. */
	void enqueueWork(Runnable run);

	/** Marks the packet as handled, stopping further vanilla processing. */
	void setPacketHandled(boolean handled);

	/**
	 * The server player that sent this packet, or {@code null} for clientbound packets
	 * (they have no sender).
	 */
	@Nullable
	ServerPlayer sender();

	/** Whether this context runs on the client (a clientbound packet). */
	boolean isClientSide();
}
