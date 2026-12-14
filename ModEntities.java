package com.projekiyamet.registry;

import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.entity.ExecutionerDemonEntity;
import com.projekiyamet.entity.FlameDemonEntity;
import com.projekiyamet.entity.LowerDemonEntity;
import com.projekiyamet.entity.LowerVariant;
import com.projekiyamet.entity.ShadowDemonEntity;
import com.projekiyamet.entity.WatcherDemonEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.EnumMap;
import java.util.Map;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ProjeKiyamet.MODID);

    /** 6 alt şeytan türü */
    public static final Map<LowerVariant, RegistryObject<EntityType<LowerDemonEntity>>> LOWER =
            new EnumMap<>(LowerVariant.class);

    static {
        for (LowerVariant v : LowerVariant.values()) {
            LOWER.put(v, ENTITIES.register(v.id, () ->
                    EntityType.Builder.<LowerDemonEntity>of((t, l) -> new LowerDemonEntity(t, l, v), MobCategory.MONSTER)
                            .sized(v.width, v.height)
                            .clientTrackingRange(8)
                            .build(new ResourceLocation(ProjeKiyamet.MODID, v.id).toString())));
        }
    }

    public static final RegistryObject<EntityType<FlameDemonEntity>> FLAME_DEMON =
            ENTITIES.register("flame_demon", () ->
                    EntityType.Builder.of(FlameDemonEntity::new, MobCategory.MONSTER)
                            .sized(1.0F, 2.5F)
                            .fireImmune()
                            .clientTrackingRange(8)
                            .build(new ResourceLocation(ProjeKiyamet.MODID, "flame_demon").toString()));

    public static final RegistryObject<EntityType<ShadowDemonEntity>> SHADOW_DEMON =
            ENTITIES.register("shadow_demon", () ->
                    EntityType.Builder.of(ShadowDemonEntity::new, MobCategory.MONSTER)
                            .sized(0.7F, 2.4F)
                            .clientTrackingRange(8)
                            .build(new ResourceLocation(ProjeKiyamet.MODID, "shadow_demon").toString()));

    public static final RegistryObject<EntityType<ExecutionerDemonEntity>> EXECUTIONER_DEMON =
            ENTITIES.register("executioner_demon", () ->
                    EntityType.Builder.of(ExecutionerDemonEntity::new, MobCategory.MONSTER)
                            .sized(1.3F, 3.0F)
                            .clientTrackingRange(10)
                            .build(new ResourceLocation(ProjeKiyamet.MODID, "executioner_demon").toString()));

    public static final RegistryObject<EntityType<WatcherDemonEntity>> WATCHER_DEMON =
            ENTITIES.register("watcher_demon", () ->
                    EntityType.Builder.of(WatcherDemonEntity::new, MobCategory.MONSTER)
                            .sized(0.7F, 2.7F)
                            .clientTrackingRange(10)
                            .build(new ResourceLocation(ProjeKiyamet.MODID, "watcher_demon").toString()));
}
