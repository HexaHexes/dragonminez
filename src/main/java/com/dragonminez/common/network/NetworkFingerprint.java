package com.dragonminez.common.network;

/**
 * The component of {@link NetworkHandler#protocolVersion()} that identifies *which build's*
 * network classes produced this jar.
 *
 * <p>Both sides compare the resulting string for <b>exact equality</b>
 * ({@code NetworkHandler.isSameProtocol}), and it is advertised in both directions, so an
 * official client will only talk to this fork if the fork advertises byte-for-byte the same
 * value. The official 2.2.1 build's network classes hash to {@link #OFFICIAL_2_2_1} - derived
 * by SHA-256 over, for every {@code .class} under {@code com/dragonminez/common/network},
 * its relative path (slash-separated) followed by its class bytes, taking the first 12 hex
 * characters, exactly as the previous live computation did.
 *
 * <p>The fork has since changed four of those classes in ways that cannot touch the wire
 * format (decompression cap, packet rate limits, transient attribute scope) - which is enough
 * to change the hash and, with it, refuse every official connection. Pinning the value is what
 * restores compatibility; the thing that actually defines the wire format - the packet set and
 * its registration order - is pinned separately by {@code WireCompatibilityTest}, which is the
 * guard that makes this constant safe to pin.
 *
 * <p>Adding, removing or reordering a packet fails that test first. At that point official
 * compatibility is knowingly broken: bump {@code NetworkHandler.NETWORK_REVISION}, recompute
 * this value, and update the baseline in the same change rather than leaving a stale claim.
 */
final class NetworkFingerprint {

	static final String OFFICIAL_2_2_1 = "73d63e8a73aa";

	private NetworkFingerprint() {}

	static String get() {
		return OFFICIAL_2_2_1;
	}
}
