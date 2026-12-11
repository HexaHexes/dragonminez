package com.dragonminez.common.init;

import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModPlatforms;
import com.dragonminez.common.init.registry.ModRegistrar;
import com.dragonminez.common.loot.AddMusicDiscModifier;
import com.dragonminez.Reference;
import com.mojang.serialization.Codec;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.registries.ForgeRegistries;


/**
 * Global loot modifiers are a Forge registry (fabric wires its own loot API later,
 * tracked on the phase-3 fabric port), so this class stays forge-only for now and
 * registers through the generic registrar seam.
 */
public class MainLootModifiers {
	public static final ModRegistrar REGISTRAR = ModPlatforms.registrar();
	public static final ModHolder<Codec<AddMusicDiscModifier>> ADD_MUSIC_DISC =
			REGISTRAR.register(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS.location(), "add_music_disc",
					AddMusicDiscModifier.CODEC);

	public static void register() {
	}
}
