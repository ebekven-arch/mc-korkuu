package com.projekiyamet.event;

import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.entity.ExecutionerDemonEntity;
import com.projekiyamet.entity.FlameDemonEntity;
import com.projekiyamet.entity.LowerDemonEntity;
import com.projekiyamet.entity.LowerVariant;
import com.projekiyamet.entity.ShadowDemonEntity;
import com.projekiyamet.entity.WatcherDemonEntity;
import com.projekiyamet.registry.ModEntities;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ProjeKiyamet.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonModEvents {
    @SubscribeEvent
    public static void onAttributes(EntityAttributeCreationEvent event) {
        for (LowerVariant v : LowerVariant.values()) {
            event.put(ModEntities.LOWER.get(v).get(), LowerDemonEntity.createAttributes(v).build());
        }
        event.put(ModEntities.FLAME_DEMON.get(), FlameDemonEntity.createAttributes().build());
        event.put(ModEntities.SHADOW_DEMON.get(), ShadowDemonEntity.createAttributes().build());
        event.put(ModEntities.EXECUTIONER_DEMON.get(), ExecutionerDemonEntity.createAttributes().build());
        event.put(ModEntities.WATCHER_DEMON.get(), WatcherDemonEntity.createAttributes().build());
    }
}
