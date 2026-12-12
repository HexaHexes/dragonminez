package com.dragonminez.common.network;

/**
 * Loader-neutral dist guard for packet handlers (issue HexaHexes/dragonminez#111).
 *
 * <p>Replaces the forge-only {@code DistExecutor.unsafeRunWhenOn(Dist.CLIENT, ...)}
 * dance in S2C handlers. Clientbound receivers are registered client-side only (see
 * the node transports' client setup), so a handler body only ever executes on the
 * client; the guard is the belt-and-braces check against a misregistered receiver.
 *
 * <p>Runtime-load safety: handler bodies reference client classes through lambdas,
 * which resolve lazily at first invocation - the same mechanics DistExecutor relied
 * on - so a dedicated server never resolves them.
 */
public final class DistGuard {

	private DistGuard() {}

	/** Runs the action when the packet context is client-side. */
	public static void ifClient(PacketContext ctx, Runnable action) {
		if (ctx.isClientSide()) action.run();
	}
}
