package com.projekiyamet.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.client.model.DemonModel;
import com.projekiyamet.client.model.ModModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

/** Tüm şeytanlar için ortak çizici: özgün model + doku + parlayan gözler + ölçek. */
public class DemonRenderer<T extends Mob> extends MobRenderer<T, DemonModel<T>> {
    private final ResourceLocation texture;
    private final float modelScale;

    public DemonRenderer(EntityRendererProvider.Context ctx, String id, float modelScale,
                         boolean quadruped, float shadowRadius) {
        super(ctx, new DemonModel<>(ctx.bakeLayer(ModModelLayers.of(id)), quadruped), shadowRadius);
        this.texture = new ResourceLocation(ProjeKiyamet.MODID, "textures/entity/" + id + ".png");
        this.modelScale = modelScale;
        this.addLayer(new DemonEyesLayer<>(this,
                new ResourceLocation(ProjeKiyamet.MODID, "textures/entity/" + id + "_eyes.png")));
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
