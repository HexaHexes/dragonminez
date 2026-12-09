package com.dragonminez.common.init;

import com.dragonminez.Reference;
import com.dragonminez.common.loot.AddMusicDiscModifier;
import com.mojang.serialization.Codec;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.eventbus.api.IEventBus;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.DeferredRegister;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.ForgeRegistries;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.RegistryObject;

public class MainLootModifiers {
	public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOT_MODIFIERS =
			DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Reference.MOD_ID);

	public static final ModHolder<Codec<AddMusicDiscModifier>> ADD_MUSIC_DISC =
			LOOT_MODIFIERS.register("add_music_disc", AddMusicDiscModifier.CODEC);

	public static void register(IEventBus eventBus) {
		LOOT_MODIFIERS.register(eventBus);
	}
}
