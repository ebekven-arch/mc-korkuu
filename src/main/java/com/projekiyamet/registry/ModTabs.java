package com.projekiyamet.registry;

import com.projekiyamet.ProjeKiyamet;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ProjeKiyamet.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.projekiyamet"))
                    .icon(() -> new ItemStack(ModItems.HOLY_CROSS.get()))
                    .displayItems((params, output) ->
                            ModItems.ITEMS.getEntries().forEach(i -> output.accept(i.get())))
                    .build());
}
