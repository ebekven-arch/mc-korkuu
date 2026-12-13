package com.projekiyamet.client.model;

import com.projekiyamet.ProjeKiyamet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class ModModelLayers {
    public static final String[] IDS = {
            "imp_demon", "glutton_demon", "lanky_demon", "brute_demon",
            "crawler_demon", "wretch_demon", "flame_demon", "shadow_demon",
            "executioner_demon", "watcher_demon"
    };

    public static ModelLayerLocation of(String id) {
        return new ModelLayerLocation(new ResourceLocation(ProjeKiyamet.MODID, id), "main");
    }
}
