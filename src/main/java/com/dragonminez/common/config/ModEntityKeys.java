package com.dragonminez.common.config;

/**
 * The registry keys of the entities that carry config-side default stats
 * (issue HexaHexes/dragonminez#111).
 *
 * <p>{@code ConfigManager} keys its default entity stats by the entities'
 * registry-key strings - it never needs the {@link net.minecraft.world.entity.EntityType}
 * objects, so this constant surface replaces the compile-time
 * {@code MainEntities} import and breaks the config/entities cycle. The keys
 * mirror {@code MainEntities}' registration names; {@code ModEntityKeysTest}
 * (forge node) asserts the mirror, so a registration rename fails the build
 * instead of silently orphaning a defaults entry.
 */
public final class ModEntityKeys {

	public static final String DINO_KID = "dragonminez:dinokid";
	public static final String DINOSAUR1 = "dragonminez:dino1";
	public static final String DINOSAUR2 = "dragonminez:dino2";
	public static final String DINOSAUR3 = "dragonminez:dino3";
	public static final String SABERTOOTH = "dragonminez:sabertooth";
	public static final String GIANT_FISH = "dragonminez:giant_fish";
	public static final String GIANT_TURTLE = "dragonminez:giant_turtle";
	public static final String BANDIT = "dragonminez:bandit";
	public static final String RED_RIBBON_SOLDIER = "dragonminez:red_ribbon_soldier";
	public static final String RED_RIBBON_ROBOT1 = "dragonminez:robot1";
	public static final String RED_RIBBON_ROBOT2 = "dragonminez:robot2";
	public static final String RED_RIBBON_ROBOT3 = "dragonminez:robot3";
	public static final String MINI_BUU = "dragonminez:mini_buu";
	public static final String SAGA_OGRE_RED = "dragonminez:saga_ogre_red";
	public static final String SAGA_OGRE_BLUE = "dragonminez:saga_ogre_blue";
	public static final String MINI_JANEMBA_STAMPEDE = "dragonminez:mini_janemba_stampede";

	private ModEntityKeys() {
	}
}
