package com.dragonminez.common.init.effects;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;


public class DMZEffect extends MobEffect {
	private boolean curable = true;

	public DMZEffect() {
		super(MobEffectCategory.NEUTRAL, 0xAAAAAA);
	}

    public DMZEffect(boolean beneficial) {
        super(beneficial ? MobEffectCategory.BENEFICIAL : MobEffectCategory.HARMFUL, beneficial ? 0x98D982 : 0xD98282);
    }

	public DMZEffect(MobEffectCategory category, int color) {
		super(category, color);
	}

	public DMZEffect uncurable() {
		this.curable = false;
		return this;
	}

	/**
	 * The curative items of this effect (issue HexaHexes/dragonminez#111).
	 *
	 * <p>Deliberately written without {@code @Override} and without the
	 * {@code super} call: {@code getCurativeItems} is a Forge extension of
	 * {@code MobEffect} ({@code IForgeMobEffect}) that vanilla lacks, so this
	 * method must compile against both. On forge it overrides the interface
	 * default with the same milk-bucket default inlined; on vanilla it is an
	 * unused method - vanilla's milk bucket clears every effect unconditionally,
	 * so an uncurable effect can only be honored there by a cure-path patch
	 * (deferred with the mixin-package port).
	 */
	public List<ItemStack> getCurativeItems() {
		if (!curable) return new ArrayList<>();
		List<ItemStack> curatives = new ArrayList<>();
		curatives.add(new ItemStack(Items.MILK_BUCKET));
		return curatives;
	}

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}
