package com.projekiyamet;

import com.projekiyamet.event.DemonEvents;
import com.projekiyamet.registry.ModBlocks;
import com.projekiyamet.registry.ModEffects;
import com.projekiyamet.registry.ModEntities;
import com.projekiyamet.registry.ModFeatures;
import com.projekiyamet.registry.ModItems;
import com.projekiyamet.registry.ModTabs;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ProjeKiyamet.MODID)
public class ProjeKiyamet {
    public static final String MODID = "projekiyamet";

    public ProjeKiyamet() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEffects.EFFECTS.register(bus);
        ModBlocks.BLOCKS.register(bus);
        ModFeatures.FEATURES.register(bus);
        ModItems.ITEMS.register(bus);
        ModEntities.ENTITIES.register(bus);
        ModTabs.TABS.register(bus);
        MinecraftForge.EVENT_BUS.register(new DemonEvents());
    }
}
