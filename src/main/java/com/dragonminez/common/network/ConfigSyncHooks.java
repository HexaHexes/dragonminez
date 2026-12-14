package com.dragonminez.common.network;

/**
 * The config-sync client notification seam (issue HexaHexes/dragonminez#111).
 *
 * <p>{@code SyncServerConfigS2C} fires {@link #fireCommitted()} after a server
 * config payload applies client-side; the node's client init registers the
 * screen/HUD refresh. The {@code ClientPacketHandler} facade's full API pulls
 * the whole S2C packet closure, which the interim fabric compile excludes -
 * this hook keeps the config-sync path compilable independently. With no
 * callback registered (dedicated server, or a fabric client before its client
 * port) the notification no-ops.
 */
public final class ConfigSyncHooks {

	private static volatile Runnable committed;

	private ConfigSyncHooks() {
	}

	/** Registers the client-side refresh; called from the node's client init. */
	public static void registerCommitted(Runnable callback) {
		committed = callback;
	}

	/** Fires after a synced config payload committed client-side. */
	public static void fireCommitted() {
		Runnable r = committed;
		if (r != null) r.run();
	}
}
