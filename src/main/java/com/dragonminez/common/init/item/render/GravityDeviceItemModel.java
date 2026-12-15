package com.dragonminez.common.init.item.render;

import com.dragonminez.common.init.item.GravityDeviceItem;
import com.dragonminez.Reference;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import com.dragonminez.common.init.registry.RLCompat;


public class GravityDeviceItemModel extends GeoModel<GravityDeviceItem> {
	@Override
	public ResourceLocation getModelResource(GravityDeviceItem animatable) {
		return RLCompat.create(Reference.MOD_ID, "geo/block/gravitydevice.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(GravityDeviceItem animatable) {
		return RLCompat.create(Reference.MOD_ID, "textures/block/custom/gravitydevice.png");
	}

	@Override
	public ResourceLocation getAnimationResource(GravityDeviceItem animatable) {
		return null;
	}
}
