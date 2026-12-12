package com.projekiyamet.registry;

import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.entity.FlameDemonEntity;
import com.projekiyamet.entity.LowerDemonEntity;
import com.projekiyamet.entity.ShadowDemonEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ProjeKiyamet.MODID);

    public static final RegistryObject<EntityType<LowerDemonEntity>> LOWER_DEMON =
            ENTITIES.register("lower_demon", () ->
                    EntityType.Builder.of(LowerDemonEntity::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.95F)
                            .clientTrackingRange(8)
                            .build(new ResourceLocation(ProjeKiyamet.MODID, "lower_demon").toString()));

    public static final RegistryObject<EntityType<FlameDemonEntity>> FLAME_DEMON =
            ENTITIES.register("flame_demon", () ->
                    EntityType.Builder.of(FlameDemonEntity::new, MobCategory.MONSTER)
                            .sized(0.75F, 2.4F)
                            .fireImmune()
                            .clientTrackingRange(8)
                            .build(new ResourceLocation(ProjeKiyamet.MODID, "flame_demon").toString()));

    public static final RegistryObject<EntityType<ShadowDemonEntity>> SHADOW_DEMON =
            ENTITIES.register("shadow_demon", () ->
                    EntityType.Builder.of(ShadowDemonEntity::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.95F)
                            .clientTrackingRange(8)
                            .build(new ResourceLocation(ProjeKiyamet.MODID, "shadow_demon").toString()));
}
