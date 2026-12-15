package com.dragonminez.common.world;

import com.dragonminez.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import com.dragonminez.common.init.registry.RLCompat;

/**
 * Loader-neutral dimension keys for the mod's dimensions (issue
 * HexaHexes/dragonminez#111). The keys are pure {@link ResourceKey}
 * constructions shared by the datapack definitions and the server-side
 * dimension classes; the dimension IMPLEMENTATIONS stay in the server tree.
 */
public final class ModDimensions {

	public static final ResourceKey<Level> DEMON_REALM_KEY = levelKey("demon_realm");
	public static final ResourceKey<Level> NAMEK_KEY = levelKey("namek");
	public static final ResourceKey<Level> HTC_KEY = levelKey("time_chamber");
	public static final ResourceKey<Level> OTHERWORLD_KEY = levelKey("otherworld");
	public static final ResourceKey<DimensionType> DEMON_REALM_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE,
			RLCompat.create(Reference.MOD_ID, "demon_realm"));
	public static final ResourceKey<DimensionType> NAMEK_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE,
			RLCompat.create(Reference.MOD_ID, "namek"));

	private ModDimensions() {}

	private static ResourceKey<Level> levelKey(String path) {
		return ResourceKey.create(Registries.DIMENSION, RLCompat.create(Reference.MOD_ID, path));
	}
}
