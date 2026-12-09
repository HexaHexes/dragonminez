package com.dragonminez.common.network;

import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

/**
 * The loader-agnostic packet table: every packet this mod registers, in registration
 * order, with its direction and codec trio.
 *
 * <p>{@link com.dragonminez.common.network.NetworkHandler} fills this table once with the
 * same fluent shape Forge's channel builder uses (mirrored here so the registrations
 * read identically), and each loader walks it to wire the actual transport - Forge's
 * {@code SimpleChannel} registrations on the forge node, Fabric's play-networking
 * receivers on the fabric node. Packet IDs are the table's registration indices, which
 * is what keeps both loaders' ID assignments identical.
 *
 * <p>Nothing in this class imports a loader network class (issue
 * HexaHexes/dragonminez#111).
 */
public final class PacketTable {

	/** The packet's travel direction - the only routing decision the loaders need. */
	public enum Direction {
		TO_SERVER,
		TO_CLIENT;

		/** The loader-side direction value this maps to, named for Forge's enum. */
		public boolean clientside() {
			return this == TO_CLIENT;
		}
	}

	/**
	 * One registered packet: type, direction, codec trio, its handler, and whether the
	 * handler runs on the main thread. {@code mainThread=false} (Forge's
	 * {@code consumerNetworkThread}) preserves as-received timing for the three combat
	 * handlers that measure their own deadlines; such handlers defer to
	 * {@link PacketContext#enqueueWork} themselves where needed.
	 */
	public record Entry<T>(
			Class<T> type,
			int id,
			Direction direction,
			boolean mainThread,
			BiConsumer<T, FriendlyByteBuf> encoder,
			Function<FriendlyByteBuf, T> decoder,
			BiConsumer<T, PacketContext> handler
	) {
	}

	private static final List<Entry<?>> ENTRIES = new ArrayList<>();

	private PacketTable() {}

	public static <T> Builder<T> messageBuilder(Class<T> type, int id, Direction direction) {
		return new Builder<>(type, id, direction);
	}

	public static List<Entry<?>> entries() {
		return Collections.unmodifiableList(ENTRIES);
	}

	public static int size() {
		return ENTRIES.size();
	}

	public static final class Builder<T> {
		private final Class<T> type;
		private final int id;
		private final Direction direction;
		private boolean mainThread = true;
		private BiConsumer<T, FriendlyByteBuf> encoder;
		private Function<FriendlyByteBuf, T> decoder;
		private BiConsumer<T, PacketContext> handler;

		private Builder(Class<T> type, int id, Direction direction) {
			this.type = type;
			this.id = id;
			this.direction = direction;
		}

		public Builder<T> decoder(Function<FriendlyByteBuf, T> decoder) {
			this.decoder = decoder;
			return this;
		}

		public Builder<T> encoder(BiConsumer<T, FriendlyByteBuf> encoder) {
			this.encoder = encoder;
			return this;
		}

		public Builder<T> consumerMainThread(BiConsumer<T, PacketContext> handler) {
			this.mainThread = true;
			this.handler = handler;
			return this;
		}

		public Builder<T> consumerNetworkThread(BiConsumer<T, PacketContext> handler) {
			this.mainThread = false;
			this.handler = handler;
			return this;
		}

		public void add() {
			ENTRIES.add(new Entry<>(type, id, direction, mainThread, encoder, decoder, handler));
		}
	}
}
