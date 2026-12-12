package com.projekiyamet.event;

import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.entity.FlameDemonEntity;
import com.projekiyamet.entity.LowerDemonEntity;
import com.projekiyamet.entity.ShadowDemonEntity;
import com.projekiyamet.registry.ModEntities;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ProjeKiyamet.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonModEvents {
    @SubscribeEvent
    public static void onAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.LOWER_DEMON.get(), LowerDemonEntity.createAttributes().build());
        event.put(ModEntities.FLAME_DEMON.get(), FlameDemonEntity.createAttributes().build());
        event.put(ModEntities.SHADOW_DEMON.get(), ShadowDemonEntity.createAttributes().build());
    }
}
