package com.dragonminez.common.init.item.weapons.model;

import com.dragonminez.common.init.item.weapons.ZSwordItem;
import com.dragonminez.Reference;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import com.dragonminez.common.init.registry.RLCompat;


public class ZSwordModel extends GeoModel<ZSwordItem> {
    @Override
    public ResourceLocation getModelResource(ZSwordItem animatable) {
        return RLCompat.create(Reference.MOD_ID, "geo/weapons/z_sword.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(ZSwordItem animatable) {
        return RLCompat.create(Reference.MOD_ID, "textures/item/weapons/z_sword.png");
    }

    @Override
    public ResourceLocation getAnimationResource(ZSwordItem animatable) {
        return null;
    }
}
