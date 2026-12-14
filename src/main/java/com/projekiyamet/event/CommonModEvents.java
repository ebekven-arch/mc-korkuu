package com.projekiyamet.event;

import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.entity.AbstractDemonEntity;
import com.projekiyamet.entity.ExecutionerDemonEntity;
import com.projekiyamet.entity.FlameDemonEntity;
import com.projekiyamet.entity.LowerDemonEntity;
import com.projekiyamet.entity.LowerVariant;
import com.projekiyamet.entity.ShadowDemonEntity;
import com.projekiyamet.entity.WatcherDemonEntity;
import com.projekiyamet.registry.ModEntities;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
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

    /** Doğal doğuş: karanlıkta ve yalnızca belirli bir günden sonra. */
    @SubscribeEvent
    public static void onSpawnPlacements(SpawnPlacementRegisterEvent event) {
        for (LowerVariant v : LowerVariant.values()) {
            register(event, ModEntities.LOWER.get(v).get(), v.minDay);
        }
        register(event, ModEntities.FLAME_DEMON.get(), 8);
        register(event, ModEntities.SHADOW_DEMON.get(), 8);
        register(event, ModEntities.EXECUTIONER_DEMON.get(), 11);
        register(event, ModEntities.WATCHER_DEMON.get(), 13);
    }

    private static <T extends AbstractDemonEntity> void register(SpawnPlacementRegisterEvent event,
                                                                 EntityType<T> type, int minDay) {
        event.register(type, SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (t, level, reason, pos, rand) ->
                        Monster.checkMonsterSpawnRules(t, level, reason, pos, rand)
                                && level.getLevel().getDayTime() / 24000L >= minDay,
                SpawnPlacementRegisterEvent.Operation.REPLACE);
    }
}
