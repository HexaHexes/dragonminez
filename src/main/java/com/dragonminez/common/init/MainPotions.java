package com.dragonminez.common.init;

import com.dragonminez.Reference;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.effect.MobEffectInstance;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.effect.MobEffects;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.item.ItemStack;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.item.Items;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.item.alchemy.Potion;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.item.alchemy.PotionUtils;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;

public final class MainPotions {

	public static final int CURATIVE_COLOR = 0x9DFF00;

	public static final ModHolder<Potion> CURATIVE = REGISTRAR.potion("curative",
			() -> new Potion("curative", new MobEffectInstance(MobEffects.REGENERATION, 100, 4)));

	public static ItemStack createCurativeFlask() {
		ItemStack stack = PotionUtils.setPotion(new ItemStack(Items.POTION), CURATIVE.get());
		stack.getOrCreateTag().putInt("CustomPotionColor", CURATIVE_COLOR);
		return stack;
	}

	public static void register() {
	}
}
