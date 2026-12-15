package com.dragonminez.common.init.item.weapons.model;

import com.dragonminez.common.init.item.weapons.YajirobeKatanaItem;
import com.dragonminez.Reference;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import com.dragonminez.common.init.registry.RLCompat;


public class YajirobeKatanaModel extends GeoModel<YajirobeKatanaItem> {
    @Override
    public ResourceLocation getModelResource(YajirobeKatanaItem animatable) {
        return RLCompat.create(Reference.MOD_ID, "geo/weapons/yajirobe_katana.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(YajirobeKatanaItem animatable) {
        return RLCompat.create(Reference.MOD_ID, "textures/item/weapons/yajirobe_katana.png");
    }

    @Override
    public ResourceLocation getAnimationResource(YajirobeKatanaItem animatable) {
        return null;
    }
}
