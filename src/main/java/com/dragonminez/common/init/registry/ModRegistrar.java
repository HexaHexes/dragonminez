package com.dragonminez.common.init.registry;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.sounds.SoundEvent;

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
 * <p>Registries are keyed by {@link ResourceLocation} (e.g. {@code minecraft:item}) —
 * the generic {@link #register(ResourceLocation, String, Supplier)} is the one
 * implementation point; the typed per-family defaults give the init classes a readable
 * surface.
 */
public interface ModRegistrar {

	/** The one implementation point: register into the named registry. */
	<T> ModHolder<T> register(ResourceLocation registryId, String name, Supplier<T> factory);

	default ModHolder<Item> item(String name, Supplier<Item> factory) {
		return register(new ResourceLocation("minecraft", "item"), name, factory);
	}

	default ModHolder<Item> blockItem(String name, Supplier<Item> factory) {
		return item(name, factory);
	}

	default ModHolder<net.minecraft.world.level.block.Block> block(String name, Supplier<net.minecraft.world.level.block.Block> factory) {
		return register(new ResourceLocation("minecraft", "block"), name, factory);
	}

	default <T extends net.minecraft.world.entity.Entity> ModHolder<net.minecraft.world.entity.EntityType<T>> entity(String name, Supplier<net.minecraft.world.entity.EntityType<T>> factory) {
		return register(new ResourceLocation("minecraft", "entity_type"), name, factory);
	}

	default ModHolder<SoundEvent> sound(String name, Supplier<SoundEvent> factory) {
		return register(new ResourceLocation("minecraft", "sound_event"), name, factory);
	}

	default ModHolder<net.minecraft.core.particles.ParticleType<?>> particle(String name, Supplier<net.minecraft.core.particles.ParticleType<?>> factory) {
		return register(new ResourceLocation("minecraft", "particle_type"), name, factory);
	}

	default ModHolder<net.minecraft.world.effect.MobEffect> mobEffect(String name, Supplier<net.minecraft.world.effect.MobEffect> factory) {
		return register(new ResourceLocation("minecraft", "mob_effect"), name, factory);
	}

	default ModHolder<net.minecraft.world.item.alchemy.Potion> potion(String name, Supplier<net.minecraft.world.item.alchemy.Potion> factory) {
		return register(new ResourceLocation("minecraft", "potion"), name, factory);
	}

	default ModHolder<net.minecraft.world.level.material.Fluid> fluid(String name, Supplier<net.minecraft.world.level.material.Fluid> factory) {
		return register(new ResourceLocation("minecraft", "fluid"), name, factory);
	}

	default ModHolder<net.minecraft.world.item.enchantment.Enchantment> enchantment(String name, Supplier<net.minecraft.world.item.enchantment.Enchantment> factory) {
		return register(new ResourceLocation("minecraft", "enchantment"), name, factory);
	}

	default ModHolder<net.minecraft.world.inventory.MenuType<?>> menu(String name, Supplier<net.minecraft.world.inventory.MenuType<?>> factory) {
		return register(new ResourceLocation("minecraft", "menu"), name, factory);
	}

	default ModHolder<net.minecraft.world.item.CreativeModeTab> tab(String name, Supplier<net.minecraft.world.item.CreativeModeTab> factory) {
		return register(new ResourceLocation("minecraft", "creative_mode_tab"), name, factory);
	}

	default ModHolder<net.minecraft.world.entity.ai.attributes.Attribute> attribute(String name, Supplier<net.minecraft.world.entity.ai.attributes.Attribute> factory) {
		return register(new ResourceLocation("forge", "attributes"), name, factory);
	}

	default ModHolder<net.minecraft.world.entity.npc.VillagerProfession> villagerProfession(String name, Supplier<net.minecraft.world.entity.npc.VillagerProfession> factory) {
		return register(new ResourceLocation("minecraft", "villager_profession"), name, factory);
	}

	default ModHolder<net.minecraft.world.entity.ai.village.poi.PoiType> poiType(String name, Supplier<net.minecraft.world.entity.ai.village.poi.PoiType> factory) {
		return register(new ResourceLocation("minecraft", "point_of_interest"), name, factory);
	}

	default ModHolder<net.minecraft.world.item.crafting.RecipeSerializer<?>> recipeSerializer(String name, Supplier<net.minecraft.world.item.crafting.RecipeSerializer<?>> factory) {
		return register(new ResourceLocation("minecraft", "recipe_serializer"), name, factory);
	}

	default ModHolder<net.minecraft.world.item.crafting.RecipeType<?>> recipeType(String name, Supplier<net.minecraft.world.item.crafting.RecipeType<?>> factory) {
		return register(new ResourceLocation("minecraft", "recipe_type"), name, factory);
	}

	default ModHolder<net.minecraft.world.level.block.entity.BlockEntityType<?>> blockEntity(String name, Supplier<net.minecraft.world.level.block.entity.BlockEntityType<?>> factory) {
		return register(new ResourceLocation("minecraft", "block_entity_type"), name, factory);
	}
}
