package com.projekiyamet.client;

import com.projekiyamet.entity.LowerDemonEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class LowerDemonRenderer extends DemonRenderer<LowerDemonEntity> {
    public LowerDemonRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, "lower_demon", 1.0F);
    }
}
