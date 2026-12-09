package com.dragonminez.common.init;

import com.dragonminez.Reference;
import com.dragonminez.server.recipes.KikonoRecipe;
import com.dragonminez.server.recipes.PatternRecipe;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.item.crafting.RecipeSerializer;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.item.crafting.RecipeType;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.eventbus.api.IEventBus;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.DeferredRegister;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.ForgeRegistries;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.RegistryObject;

public class MainRecipes {
	public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
			DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, Reference.MOD_ID);
	public static final DeferredRegister<RecipeType<?>> TYPES =
			DeferredRegister.create(ForgeRegistries.RECIPE_TYPES, Reference.MOD_ID);

	public static final ModHolder<RecipeSerializer<KikonoRecipe>> KIKONO_SERIALIZER =
			SERIALIZERS.register("kikono_crafting", () -> KikonoRecipe.Serializer.INSTANCE);

	public static final ModHolder<RecipeType<KikonoRecipe>> KIKONO_TYPE =
			TYPES.register("kikono_crafting", () -> new RecipeType<KikonoRecipe>() {
				@Override
				public String toString() {
					return "kikono_crafting";
				}
			});

	public static final ModHolder<RecipeSerializer<PatternRecipe>> PATTERN_SERIALIZER =
			SERIALIZERS.register("pattern_crafting", () -> PatternRecipe.Serializer.INSTANCE);

	public static final ModHolder<RecipeType<PatternRecipe>> PATTERN_TYPE =
			TYPES.register("pattern_crafting", () -> new RecipeType<PatternRecipe>() {
				@Override
				public String toString() {
					return "pattern_crafting";
				}
			});

	public static void register(IEventBus eventBus) {
		SERIALIZERS.register(eventBus);
		TYPES.register(eventBus);
	}
}
