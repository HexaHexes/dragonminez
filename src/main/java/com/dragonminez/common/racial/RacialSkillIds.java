package com.dragonminez.common.racial;

/**
 * The racial-skill identifier constants (issue HexaHexes/dragonminez#111).
 *
 * <p>Single source for the IDs the racial ability implementations register
 * under. The config layer compares against them (e.g. the god-aura downgrade
 * check) without importing the ability classes - the config/racial cycle breaks
 * on this constant surface.
 */
public final class RacialSkillIds {

	/** {@link com.dragonminez.common.racial.impl.GlindDivinity GlindDivinity}'s skill ID. */
	public static final String GLIND_DIVINITY = "glind";

	private RacialSkillIds() {
	}
}
