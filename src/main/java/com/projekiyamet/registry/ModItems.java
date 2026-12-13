package com.projekiyamet.registry;

import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.entity.LowerVariant;
import com.projekiyamet.item.AntiMagicSwordItem;
import com.projekiyamet.item.ContractScrollItem;
import com.projekiyamet.item.CrossItem;
import com.projekiyamet.item.DemonDestroyerItem;
import com.projekiyamet.item.DemonSwordItem;
import com.projekiyamet.item.KatanaItem;
import com.projekiyamet.item.LabJournalItem;
import com.projekiyamet.item.PurificationWaterItem;
import com.projekiyamet.item.SilverSwordItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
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
    public static final RegistryObject<Item> DEMON_SWORD = ITEMS.register("demon_sword",
            () -> new DemonSwordItem(ModTiers.DEMONIC, 3, -2.2F, new Item.Properties()));

    public static final RegistryObject<Item> ANTI_MAGIC_SWORD = ITEMS.register("anti_magic_sword",
            () -> new AntiMagicSwordItem(ModTiers.ANTI_MAGIC, 4, -2.6F, new Item.Properties()));
    public static final RegistryObject<Item> DEMON_DESTROYER = ITEMS.register("demon_destroyer",
            () -> new DemonDestroyerItem(ModTiers.DESTROYER, 6, -3.0F, new Item.Properties()));

    public static final RegistryObject<Item> KATANA = ITEMS.register("katana",
            () -> new KatanaItem(ModTiers.KATANA, 3, -1.6F, new Item.Properties()));

    // --- Şifa ---
    public static final RegistryObject<Item> SERUM = ITEMS.register("serum",
            () -> new Item(new Item.Properties().stacksTo(8).food(new FoodProperties.Builder()
                    .nutrition(0).saturationMod(0F).alwaysEat()
                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 1), 1.0F)
                    .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 600, 0), 1.0F)
                    .build())));
    public static final RegistryObject<Item> PURIFICATION_WATER = ITEMS.register("purification_water",
            () -> new PurificationWaterItem(new Item.Properties().stacksTo(4)));

    // --- Şeytan eşyaları ---
    public static final RegistryObject<Item> DEMON_ESSENCE = ITEMS.register("demon_essence",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CONTRACT_SCROLL = ITEMS.register("contract_scroll",
            () -> new ContractScrollItem(new Item.Properties().stacksTo(8)));

    // --- Hikaye ---
    public static final RegistryObject<Item> LAB_JOURNAL = ITEMS.register("lab_journal",
            () -> new LabJournalItem(new Item.Properties().stacksTo(1)));

    // --- Blok eşyaları ---
    public static final RegistryObject<Item> SEAL_ALTAR = ITEMS.register("seal_altar",
            () -> new BlockItem(ModBlocks.SEAL_ALTAR.get(), new Item.Properties()));

    // --- Spawn yumurtaları ---
    static {
        for (LowerVariant v : LowerVariant.values()) {
            ITEMS.register(v.id + "_spawn_egg", () ->
                    new ForgeSpawnEggItem(ModEntities.LOWER.get(v), v.eggBase, v.eggSpot, new Item.Properties()));
        }
    }

    public static final RegistryObject<Item> FLAME_DEMON_SPAWN_EGG = ITEMS.register("flame_demon_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FLAME_DEMON, 0x8A2A00, 0xFFAA00, new Item.Properties()));
    public static final RegistryObject<Item> SHADOW_DEMON_SPAWN_EGG = ITEMS.register("shadow_demon_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SHADOW_DEMON, 0x0A0A14, 0x9040E0, new Item.Properties()));

    public static final RegistryObject<Item> EXECUTIONER_DEMON_SPAWN_EGG = ITEMS.register("executioner_demon_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.EXECUTIONER_DEMON, 0x78604F, 0xFF321E, new Item.Properties()));
    public static final RegistryObject<Item> WATCHER_DEMON_SPAWN_EGG = ITEMS.register("watcher_demon_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.WATCHER_DEMON, 0xCDCDD4, 0xFF1919, new Item.Properties()));
}
