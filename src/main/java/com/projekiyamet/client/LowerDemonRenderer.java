package com.projekiyamet.client;

import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.entity.LowerDemonEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class LowerDemonRenderer extends HumanoidMobRenderer<LowerDemonEntity, HumanoidModel<LowerDemonEntity>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(ProjeKiyamet.MODID, "textures/entity/lower_demon.png");

    public LowerDemonRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(LowerDemonEntity entity) {
        return TEXTURE;
    }
}
