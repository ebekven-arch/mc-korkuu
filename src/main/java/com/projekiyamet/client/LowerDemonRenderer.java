package com.projekiyamet.client;

import com.projekiyamet.entity.LowerDemonEntity;
import com.projekiyamet.entity.LowerVariant;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class LowerDemonRenderer extends DemonRenderer<LowerDemonEntity> {
    public LowerDemonRenderer(EntityRendererProvider.Context ctx, LowerVariant v) {
        super(ctx, v.id, v.modelScale, v.quadruped, v.width * 0.6F);
    }
}
