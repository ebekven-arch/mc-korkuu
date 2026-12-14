package com.projekiyamet.registry;

import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.world.ObeliskFeature;
import com.projekiyamet.world.OutpostFeature;
import com.projekiyamet.world.RitualCircleFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, ProjeKiyamet.MODID);

    public static final RegistryObject<Feature<?>> RITUAL_CIRCLE = FEATURES.register("ritual_circle", RitualCircleFeature::new);
    public static final RegistryObject<Feature<?>> OUTPOST = FEATURES.register("outpost", OutpostFeature::new);
    public static final RegistryObject<Feature<?>> OBELISK = FEATURES.register("obelisk", ObeliskFeature::new);
}
