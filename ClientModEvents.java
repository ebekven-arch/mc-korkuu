package com.projekiyamet.client;

import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.client.model.DemonModels;
import com.projekiyamet.client.model.ModModelLayers;
import com.projekiyamet.entity.ExecutionerDemonEntity;
import com.projekiyamet.entity.FlameDemonEntity;
import com.projekiyamet.entity.LowerVariant;
import com.projekiyamet.entity.ShadowDemonEntity;
import com.projekiyamet.entity.WatcherDemonEntity;
import com.projekiyamet.registry.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ProjeKiyamet.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void onLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        for (String id : ModModelLayers.IDS) {
            event.registerLayerDefinition(ModModelLayers.of(id), () -> DemonModels.create(id));
        }
    }

    @SubscribeEvent
    public static void onRenderers(EntityRenderersEvent.RegisterRenderers event) {
        for (LowerVariant v : LowerVariant.values()) {
            event.registerEntityRenderer(ModEntities.LOWER.get(v).get(), ctx -> new LowerDemonRenderer(ctx, v));
        }
        event.registerEntityRenderer(ModEntities.FLAME_DEMON.get(),
                ctx -> new DemonRenderer<FlameDemonEntity>(ctx, "flame_demon", 1.15F, false, 0.7F));
        event.registerEntityRenderer(ModEntities.SHADOW_DEMON.get(),
                ctx -> new DemonRenderer<ShadowDemonEntity>(ctx, "shadow_demon", 1.0F, false, 0.5F));
        event.registerEntityRenderer(ModEntities.EXECUTIONER_DEMON.get(),
                ctx -> new DemonRenderer<ExecutionerDemonEntity>(ctx, "executioner_demon", 1.25F, false, 1.0F));
        event.registerEntityRenderer(ModEntities.WATCHER_DEMON.get(),
                ctx -> new DemonRenderer<WatcherDemonEntity>(ctx, "watcher_demon", 1.0F, false, 0.5F));
    }
}
