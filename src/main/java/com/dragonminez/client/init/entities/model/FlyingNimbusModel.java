package com.dragonminez.client.init.entities.model;

import com.dragonminez.Reference;
import com.dragonminez.common.init.entities.FlyingNimbusEntity;
import com.dragonminez.common.init.entities.SpacePodEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import com.dragonminez.common.init.registry.RLCompat;

public class FlyingNimbusModel<T extends FlyingNimbusEntity> extends GeoModel<T> {

    @Override
    public ResourceLocation getModelResource(T animatable) {
        return RLCompat.create(Reference.MOD_ID, "geo/entity/kinton.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        return RLCompat.create(Reference.MOD_ID, "textures/entity/kinton.png");
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        return RLCompat.create(Reference.MOD_ID, "animations/entity/kinton.animation.json");
    }

}
