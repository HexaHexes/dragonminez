package com.dragonminez.common.init.armor.client.render;

import com.dragonminez.common.init.armor.client.model.WeightCapeModel;
import com.dragonminez.common.init.item.WeightItem;
import com.dragonminez.Reference;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import com.dragonminez.common.init.registry.RLCompat;


public class WeightCapeRenderer extends GeoArmorRenderer<WeightItem> {
    public WeightCapeRenderer() {
        super(new WeightCapeModel());
    }

    @Override
    public ResourceLocation getTextureLocation(WeightItem animatable) {
        return RLCompat.create(Reference.MOD_ID, "textures/entity/races/weighted_items.png");
    }

    @Override
    public RenderType getRenderType(WeightItem animatable, ResourceLocation texture, @Nullable MultiBufferSource bufferSource, float partialTick) {
        return RenderType.armorCutoutNoCull(texture);
    }
}
