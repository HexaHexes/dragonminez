package com.dragonminez.common.init.registry;

import java.util.function.Supplier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;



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

	/**
	 * Item-registry convenience overload used by {@code MainItems}: preserves the
	 * concrete item type in the returned {@link ModHolder} (e.g. {@code SwordItem}
	 * fields), unlike {@link #item(String, Supplier)} which erases to {@code Item}.
	 */
	default <T extends Item> ModHolder<T> register(String name, Supplier<T> factory) {
		return register(new ResourceLocation("minecraft", "item"), name, factory);
	}

	/**
	 * Spawn egg family. Forge overrides this with its lazy egg item so the
	 * entity-type supplier survives until the registry event; the default uses the
	 * vanilla egg for immediate-registration loaders.
	 */
	default ModHolder<Item> spawnEgg(String name, Supplier<? extends net.minecraft.world.entity.EntityType<? extends net.minecraft.world.entity.Mob>> entity, int backgroundColor, int highlightColor, Item.Properties props) {
		return register(new ResourceLocation("minecraft", "item"), name,
				() -> new net.minecraft.world.item.SpawnEggItem(entity.get(), backgroundColor, highlightColor, props));
	}

	default ModHolder<Item> item(String name, Supplier<Item> factory) {
		return register(new ResourceLocation("minecraft", "item"), name, factory);
	}

	default ModHolder<Item> blockItem(String name, Supplier<Item> factory) {
		return item(name, factory);
	}

	default <B extends net.minecraft.world.level.block.Block> ModHolder<B> block(String name, Supplier<B> factory) {
		return register(new ResourceLocation("minecraft", "block"), name, factory);
	}

	default <T extends net.minecraft.world.entity.Entity> ModHolder<net.minecraft.world.entity.EntityType<T>> entity(String name, Supplier<net.minecraft.world.entity.EntityType<T>> factory) {
		return register(new ResourceLocation("minecraft", "entity_type"), name, factory);
	}

	default ModHolder<SoundEvent> sound(String name, Supplier<SoundEvent> factory) {
		return register(new ResourceLocation("minecraft", "sound_event"), name, factory);
	}

	default <P extends net.minecraft.core.particles.ParticleType<?>> ModHolder<P> particle(String name, Supplier<P> factory) {
		return register(new ResourceLocation("minecraft", "particle_type"), name, factory);
	}

	default ModHolder<net.minecraft.world.effect.MobEffect> mobEffect(String name, Supplier<net.minecraft.world.effect.MobEffect> factory) {
		return register(new ResourceLocation("minecraft", "mob_effect"), name, factory);
	}

	default ModHolder<net.minecraft.world.item.alchemy.Potion> potion(String name, Supplier<net.minecraft.world.item.alchemy.Potion> factory) {
		return register(new ResourceLocation("minecraft", "potion"), name, factory);
	}

	default <F extends net.minecraft.world.level.material.Fluid> ModHolder<F> fluid(String name, Supplier<F> factory) {
		return register(new ResourceLocation("minecraft", "fluid"), name, factory);
	}

	default ModHolder<net.minecraft.world.item.enchantment.Enchantment> enchantment(String name, Supplier<net.minecraft.world.item.enchantment.Enchantment> factory) {
		return register(new ResourceLocation("minecraft", "enchantment"), name, factory);
	}

	default <M extends net.minecraft.world.inventory.MenuType<?>> ModHolder<M> menu(String name, Supplier<M> factory) {
		return register(new ResourceLocation("minecraft", "menu"), name, factory);
	}

	default ModHolder<net.minecraft.world.item.CreativeModeTab> tab(String name, Supplier<net.minecraft.world.item.CreativeModeTab> factory) {
		return register(new ResourceLocation("minecraft", "creative_mode_tab"), name, factory);
	}

	default ModHolder<net.minecraft.world.entity.ai.attributes.Attribute> attribute(String name, Supplier<net.minecraft.world.entity.ai.attributes.Attribute> factory) {
		return register(new ResourceLocation("minecraft", "attribute"), name, factory);
	}

	default ModHolder<net.minecraft.world.entity.npc.VillagerProfession> villagerProfession(String name, Supplier<net.minecraft.world.entity.npc.VillagerProfession> factory) {
		return register(new ResourceLocation("minecraft", "villager_profession"), name, factory);
	}

	default ModHolder<net.minecraft.world.entity.ai.village.poi.PoiType> poiType(String name, Supplier<net.minecraft.world.entity.ai.village.poi.PoiType> factory) {
		return register(new ResourceLocation("minecraft", "point_of_interest_type"), name, factory);
	}

	default ModHolder<net.minecraft.world.item.crafting.RecipeSerializer<?>> recipeSerializer(String name, Supplier<net.minecraft.world.item.crafting.RecipeSerializer<?>> factory) {
		return register(new ResourceLocation("minecraft", "recipe_serializer"), name, factory);
	}

	default ModHolder<net.minecraft.world.item.crafting.RecipeType<?>> recipeType(String name, Supplier<net.minecraft.world.item.crafting.RecipeType<?>> factory) {
		return register(new ResourceLocation("minecraft", "recipe_type"), name, factory);
	}

	default <B extends net.minecraft.world.level.block.entity.BlockEntityType<?>> ModHolder<B> blockEntity(String name, Supplier<B> factory) {
		return register(new ResourceLocation("minecraft", "block_entity_type"), name, factory);
	}
}
