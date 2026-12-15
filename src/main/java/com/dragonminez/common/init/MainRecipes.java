package com.dragonminez.common.init;

import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModPlatforms;
import com.dragonminez.common.init.registry.ModRegistrar;
import com.dragonminez.Reference;
import com.dragonminez.server.recipes.KikonoRecipe;
import com.dragonminez.server.recipes.PatternRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import com.dragonminez.common.init.registry.RLCompat;


public class MainRecipes {
	public static final ModRegistrar REGISTRAR = ModPlatforms.registrar();
	private static final ResourceLocation RECIPE_SERIALIZERS = RLCompat.create("minecraft", "recipe_serializer");
	private static final ResourceLocation RECIPE_TYPES = RLCompat.create("minecraft", "recipe_type");

	public static final ModHolder<RecipeSerializer<KikonoRecipe>> KIKONO_SERIALIZER =
			REGISTRAR.register(RECIPE_SERIALIZERS, "kikono_crafting", () -> KikonoRecipe.Serializer.INSTANCE);

	public static final ModHolder<RecipeType<KikonoRecipe>> KIKONO_TYPE =
			REGISTRAR.register(RECIPE_TYPES, "kikono_crafting", () -> new RecipeType<KikonoRecipe>() {
				@Override
				public String toString() {
					return "kikono_crafting";
				}
			});

	public static final ModHolder<RecipeSerializer<PatternRecipe>> PATTERN_SERIALIZER =
			REGISTRAR.register(RECIPE_SERIALIZERS, "pattern_crafting", () -> PatternRecipe.Serializer.INSTANCE);

	public static final ModHolder<RecipeType<PatternRecipe>> PATTERN_TYPE =
			REGISTRAR.register(RECIPE_TYPES, "pattern_crafting", () -> new RecipeType<PatternRecipe>() {
				@Override
				public String toString() {
					return "pattern_crafting";
				}
			});

	public static void register() {
	}
}
