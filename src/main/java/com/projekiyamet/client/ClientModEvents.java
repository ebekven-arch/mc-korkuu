package com.projekiyamet.client;

import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.entity.FlameDemonEntity;
import com.projekiyamet.entity.ShadowDemonEntity;
import com.projekiyamet.registry.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ProjeKiyamet.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {
    @SubscribeEvent
    public static void onRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.LOWER_DEMON.get(), LowerDemonRenderer::new);
        event.registerEntityRenderer(ModEntities.FLAME_DEMON.get(),
                ctx -> new DemonRenderer<FlameDemonEntity>(ctx, "flame_demon", 1.25F));
        event.registerEntityRenderer(ModEntities.SHADOW_DEMON.get(),
                ctx -> new DemonRenderer<ShadowDemonEntity>(ctx, "shadow_demon", 1.0F));
    }
}
