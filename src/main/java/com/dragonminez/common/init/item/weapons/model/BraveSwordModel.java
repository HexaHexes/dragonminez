package com.dragonminez.common.init.item.weapons.model;

import com.dragonminez.common.init.item.weapons.BraveSwordItem;
import com.dragonminez.Reference;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import com.dragonminez.common.init.registry.RLCompat;


public class BraveSwordModel extends GeoModel<BraveSwordItem> {
	@Override
	public ResourceLocation getModelResource(BraveSwordItem animatable) {
		return RLCompat.create(Reference.MOD_ID, "geo/weapons/brave_sword.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(BraveSwordItem animatable) {
		return RLCompat.create(Reference.MOD_ID, "textures/item/weapons/brave_sword.png");
	}

	@Override
	public ResourceLocation getAnimationResource(BraveSwordItem animatable) {
		return null;
	}
}
