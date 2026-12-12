package com.projekiyamet.registry;

import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.item.CrossItem;
import com.projekiyamet.item.LabJournalItem;
import com.projekiyamet.item.PurificationWaterItem;
import com.projekiyamet.item.SilverSwordItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ProjeKiyamet.MODID);

    // --- Haçlar ---
    public static final RegistryObject<Item> BASIC_CROSS = ITEMS.register("basic_cross",
            () -> new CrossItem(1, new Item.Properties().stacksTo(1).durability(64)));
    public static final RegistryObject<Item> HOLY_CROSS = ITEMS.register("holy_cross",
            () -> new CrossItem(2, new Item.Properties().stacksTo(1).durability(128)));
    public static final RegistryObject<Item> PRISON_CROSS = ITEMS.register("prison_cross",
            () -> new CrossItem(3, new Item.Properties().stacksTo(1).durability(48)));

    // --- Silahlar ---
    public static final RegistryObject<Item> SILVER_SWORD = ITEMS.register("silver_sword",
            () -> new SilverSwordItem(ModTiers.SILVER, 3, -2.4F, new Item.Properties()));

    // --- Şifa ---
    public static final RegistryObject<Item> SERUM = ITEMS.register("serum",
            () -> new Item(new Item.Properties().stacksTo(8).food(new FoodProperties.Builder()
                    .nutrition(0).saturationMod(0F).alwaysEat()
                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 1), 1.0F)
                    .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 600, 0), 1.0F)
                    .build())));
    public static final RegistryObject<Item> PURIFICATION_WATER = ITEMS.register("purification_water",
            () -> new PurificationWaterItem(new Item.Properties().stacksTo(4)));

    // --- Hikaye ---
    public static final RegistryObject<Item> LAB_JOURNAL = ITEMS.register("lab_journal",
            () -> new LabJournalItem(new Item.Properties().stacksTo(1)));

    // --- Spawn yumurtası ---
    public static final RegistryObject<Item> LOWER_DEMON_SPAWN_EGG = ITEMS.register("lower_demon_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.LOWER_DEMON, 0x4A0000, 0xFF2200, new Item.Properties()));
}
