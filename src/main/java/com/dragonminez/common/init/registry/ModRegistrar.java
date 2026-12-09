package com.dragonminez.common.init.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;

import java.util.function.Supplier;

/**
 * The per-loader registrar for the mod's registry entries, discovered through
 * {@link ModPlatforms#registrar()} (issue HexaHexes/dragonminez#111).
 *
 * <p>Each node ships one implementation in its own source tree: the forge node wraps
 * Forge's {@code DeferredRegister} per registry family (entries resolve at the registry
 * event, exactly like the pre-migration line), the fabric node registers immediately
 * into the vanilla registries. Both return {@link ModHolder}s whose lifetime matches
 * what the call sites expect.
 *
 * <p>The generic {@link #register(ResourceKey, String, Supplier)} is the one
 * implementation point; the typed per-family defaults give the init classes a readable
 * surface keyed to the vanilla registry keys (loader-neutral, unlike
 * {@code ForgeRegistries}).
 */
public interface ModRegistrar {

	/** The one implementation point: register into the named vanilla registry. */
	<T> ModHolder<T> register(ResourceKey<Registry<T>> registryKey, String name, Supplier<T> factory);

	default ModHolder<Item> item(String name, Supplier<Item> factory) {
		return register(BuiltInRegistries.ITEM.key(), name, factory);
	}

	default ModHolder<Block> block(String name, Supplier<Block> factory) {
		return register(BuiltInRegistries.BLOCK.key(), name, factory);
	}

	default <T extends Entity> ModHolder<EntityType<T>> entity(String name, Supplier<EntityType<T>> factory) {
		return register(BuiltInRegistries.ENTITY_TYPE.key(), name, factory);
	}

	default ModHolder<SoundEvent> sound(String name, Supplier<SoundEvent> factory) {
		return register(BuiltInRegistries.SOUND_EVENT.key(), name, factory);
	}

	default ModHolder<net.minecraft.world.level.biome.Biome> biome(String name, Supplier<net.minecraft.world.level.biome.Biome> factory) {
		return register(BuiltInRegistries.BIOME.key(), name, factory);
	}

	default ModHolder<net.minecraft.world.level.block.entity.BlockEntityType<?>> blockEntity(String name, Supplier<BlockEntityType<?>> factory) {
		return register(BuiltInRegistries.BLOCK_ENTITY_TYPE.key(), name, factory);
	}

	default ModHolder<net.minecraft.core.particles.ParticleType<?>> particle(String name, Supplier<net.minecraft.core.particles.ParticleType<?>> factory) {
		return register(BuiltInRegistries.PARTICLE_TYPE.key(), name, factory);
	}

	default ModHolder<net.minecraft.world.effect.MobEffect> mobEffect(String name, Supplier<net.minecraft.world.effect.MobEffect> factory) {
		return register(BuiltInRegistries.MOB_EFFECT.key(), name, factory);
	}

	default ModHolder<Potion> potion(String name, Supplier<Potion> factory) {
		return register(BuiltInRegistries.POTION.key(), name, factory);
	}

	default ModHolder<net.minecraft.world.level.material.Fluid> fluid(String name, Supplier<net.minecraft.world.level.material.Fluid> factory) {
		return register(BuiltInRegistries.FLUID.key(), name, factory);
	}

	default ModHolder<Enchantment> enchantment(String name, Supplier<Enchantment> factory) {
		return register(BuiltInRegistries.ENCHANTMENT.key(), name, factory);
	}

	default ModHolder<net.minecraft.world.inventory.MenuType<?>> menu(String name, Supplier<net.minecraft.world.inventory.MenuType<?>> factory) {
		return register(BuiltInRegistries.MENU.key(), name, factory);
	}

	default ModHolder<CreativeModeTab> tab(String name, Supplier<CreativeModeTab> factory) {
		return register(BuiltInRegistries.CREATIVE_MODE_TAB.key(), name, factory);
	}

	default ModHolder<net.minecraft.world.entity.npc.VillagerProfession> villagerProfession(String name, Supplier<net.minecraft.world.entity.npc.VillagerProfession> factory) {
		return register(BuiltInRegistries.VILLAGER_PROFESSION.key(), name, factory);
	}

	default ModHolder<net.minecraft.world.entity.ai.attributes.Attribute> attribute(String name, Supplier<net.minecraft.world.entity.ai.attributes.Attribute> factory) {
		return register(net.minecraftforge.registries.ForgeRegistries.ATTRIBUTES.key(), name, factory);
	}

	/**
	 * Forge-only registries (attributes, loot modifiers, structure pieces...) have no
	 * vanilla key; they ride the forge registry's own key. On the fabric node these
	 * families are the ported-in surface and their keys move to vanilla equivalents as
	 * those subsystems land.
	 */
	static ResourceLocation forgeKey(IForgeRegistry<?> registry) {
		return registry.getRegistryName();
	}
}
