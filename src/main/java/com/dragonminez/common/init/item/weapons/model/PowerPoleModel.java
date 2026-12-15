package com.dragonminez.common.init.item.weapons.model;

import com.dragonminez.common.init.item.weapons.PowerPoleItem;
import com.dragonminez.Reference;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import com.dragonminez.common.init.registry.RLCompat;


public class PowerPoleModel extends GeoModel<PowerPoleItem> {
    @Override
    public ResourceLocation getModelResource(PowerPoleItem animatable) {
        return RLCompat.create(Reference.MOD_ID, "geo/weapons/power_pole.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(PowerPoleItem animatable) {
        return RLCompat.create(Reference.MOD_ID, "textures/item/weapons/power_pole.png");
    }

    @Override
    public ResourceLocation getAnimationResource(PowerPoleItem animatable) {
        return null;
    }
}
