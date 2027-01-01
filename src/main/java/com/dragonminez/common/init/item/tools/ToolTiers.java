package com.dragonminez.common.init.item.tools;

import com.dragonminez.common.init.item.weapons.BlankWeaponTier;
import com.dragonminez.common.init.MainTags;
import com.dragonminez.Reference;
import com.dragonminez.common.init.registry.RLCompat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;

public class ToolTiers {
	public static final Tier BLANK_WEAPON_TIER = new BlankWeaponTier(0, 0, -1, 0, 15, Ingredient.EMPTY);

	/**
	 * The gete tier as a vanilla {@link Tier} implementation (the ForgeTier
	 * replacement - the cycle break, issue #106). The forge tier's
	 * incorrect-blocks tag ({@code MainTags.Blocks.NEEDS_GETE_TOOL}) is not
	 * carried over: the vanilla tier-level system (level 5) governs the mining
	 * checks through the blocks' own tool requirements on all loaders.
	 */
	public static final Tier GETE_TIER = new Tier() {
		public int getUses() {
			return 3250;
		}

		public float getSpeed() {
			return 12.0f;
		}

		public float getAttackDamageBonus() {
			return 6.0f;
		}

		public int getLevel() {
			return 5;
		}

		public int getEnchantmentValue() {
			return 25;
		}

		public Ingredient getRepairIngredient() {
			Item item = net.minecraft.core.registries.BuiltInRegistries.ITEM
					.get(RLCompat.create(Reference.MOD_ID, "gete_ingot"));
			return Ingredient.of(item);
		}
	};
}
