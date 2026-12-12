package com.projekiyamet.client;

import com.projekiyamet.client.model.DemonModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

/** Şeytanın gözleri ve parlayan kısımları karanlıkta bile parlar. */
public class DemonEyesLayer<T extends Mob> extends EyesLayer<T, DemonModel<T>> {
    private final RenderType renderType;

    public DemonEyesLayer(RenderLayerParent<T, DemonModel<T>> parent, ResourceLocation texture) {
        super(parent);
        this.renderType = RenderType.eyes(texture);
    }

    @Override
    public RenderType renderType() {
        return this.renderType;
    }
}
