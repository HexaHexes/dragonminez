package com.dragonminez.common.events;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

/**
 * The mod's own loader-neutral event bus (issue HexaHexes/dragonminez#111).
 *
 * <p>The gameplay logic communicates through {@link DMZEvent} subclasses; this bus
 * replaces Forge's {@code MinecraftForge.EVENT_BUS} for those events so the shared
 * sources carry no loader imports. Cancelable events stop dispatch to further
 * listeners once canceled, matching Forge's semantics.
 *
 * <p>Node glue registers the listener methods via {@link #subscribe} during init
 * (the shared {@code DMZBusListeners} bootstrap does this for both nodes).
 */
public final class DMZBus {

	private static final Map<Class<?>, List<Consumer<Object>>> LISTENERS = new ConcurrentHashMap<>();

	private DMZBus() {}

	/** Subscribes a handler for the given event type. */
	public static <T extends DMZEvent> void subscribe(Class<T> type, Consumer<T> handler) {
		LISTENERS.computeIfAbsent(type, key -> new ArrayList<>())
				.add(event -> handler.accept(type.cast(event)));
	}

	/** All handlers currently subscribed to the given event type. */
	public static List<Consumer<Object>> listeners(Class<?> type) {
		List<Consumer<Object>> handlers = LISTENERS.get(type);
		return handlers == null ? Collections.emptyList() : Collections.unmodifiableList(handlers);
	}

	/** Posts the event to its subscribed listeners; returns true if the event was canceled (DMZEvent instances only; Forge semantics). */
	public static <T> boolean post(T event) {
		for (Consumer<Object> handler : listeners(event.getClass())) {
			handler.accept(event);
			if (event instanceof DMZEvent dmzEvent && dmzEvent.isCanceled()) return true;
		}
		return false;
	}
}
