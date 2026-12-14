package com.dragonminez.common.network;

/**
 * The holder for the node's wired packet transport (issue
 * HexaHexes/dragonminez#111).
 *
 * <p>{@link NetworkHandler#register()} populates the shared packet table,
 * discovers the node's {@link NetworkTransport} through {@code ServiceLoader},
 * wires it and hands it here, so shared classes that only need to <em>send</em>
 * (config sync, stat push, ...) don't have to load the packet table and its
 * whole packet closure. {@link #isAvailable()} reports whether the network
 * chain has initialized; until it has, senders skip with a warning - the
 * interim fabric node boots with the transport unwired.
 */
public final class NetworkTransports {

	private static volatile NetworkTransport instance;

	private NetworkTransports() {
	}

	/** The wired transport; throws when the network chain hasn't initialized. */
	public static NetworkTransport get() {
		NetworkTransport t = instance;
		if (t == null) {
			throw new IllegalStateException(
					"No wired NetworkTransport - NetworkHandler.register() has not run on this node");
		}
		return t;
	}

	/** True once {@link NetworkHandler#register()} wired the node's transport. */
	public static boolean isAvailable() {
		return instance != null;
	}

	/** Publishes the wired transport; called from {@link NetworkHandler#register()}. */
	static void set(NetworkTransport transport) {
		instance = transport;
	}
}
