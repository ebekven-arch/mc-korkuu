package com.projekiyamet.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.projekiyamet.ProjeKiyamet;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

/** Tüm şeytanlar için ortak çizici: zombi modeli + kendi dokusu + ölçek. */
public class DemonRenderer<T extends Mob> extends HumanoidMobRenderer<T, HumanoidModel<T>> {
    private final ResourceLocation texture;
    private final float modelScale;

    public DemonRenderer(EntityRendererProvider.Context ctx, String name, float modelScale) {
        super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE)), 0.5F * modelScale);
        this.texture = new ResourceLocation(ProjeKiyamet.MODID, "textures/entity/" + name + ".png");
        this.modelScale = modelScale;
    }

    @Override
    protected void scale(T entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(modelScale, modelScale, modelScale);
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return texture;
    }
}
