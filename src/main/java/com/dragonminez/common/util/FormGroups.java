package com.dragonminez.common.util;

/**
 * The qualified form-group key format: {@code race@group} (issue
 * HexaHexes/dragonminez#111).
 *
 * <p>The qualifier syntax is shared by the config layer (which must not depend
 * on the stats-side {@code FusionForms}) and the fusion logic (which delegates
 * here) - the config/stats cycle breaks on this pure-string surface.
 */
public final class FormGroups {

	public static final char SEPARATOR = '@';

	private FormGroups() {
	}

	/** The group part of {@code race@group} ({@code group} when unqualified). */
	public static String baseGroup(String group) {
		if (group == null) return null;
		int index = group.indexOf(SEPARATOR);
		return index > 0 ? group.substring(index + 1) : group;
	}

	/** The race part of {@code race@group} ({@code null} when unqualified). */
	public static String qualifierRace(String group) {
		if (group == null) return null;
		int index = group.indexOf(SEPARATOR);
		return index > 0 ? group.substring(0, index) : null;
	}
}
