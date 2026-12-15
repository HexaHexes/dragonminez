package com.dragonminez.common.init.armor.client.model;

import com.dragonminez.common.init.armor.DbzArmorCapeItem;
import com.dragonminez.Reference;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import com.dragonminez.common.init.registry.RLCompat;


public class ArmorCapeModel extends GeoModel<DbzArmorCapeItem> {
    @Override
    public ResourceLocation getModelResource(DbzArmorCapeItem animatable) {
        return RLCompat.create(Reference.MOD_ID, "geo/armor/armorcape.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(DbzArmorCapeItem animatable) {
        return RLCompat.create(Reference.MOD_ID, "textures/armor/blank.png");
    }

    @Override
    public ResourceLocation getAnimationResource(DbzArmorCapeItem animatable) {
        return RLCompat.create(Reference.MOD_ID, "animations/armorcape.animation.json");
    }
}
