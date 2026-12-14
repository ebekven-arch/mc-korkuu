package com.projekiyamet.registry;

import com.projekiyamet.ProjeKiyamet;
import com.projekiyamet.block.SealAltarBlock;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, ProjeKiyamet.MODID);

    public static final RegistryObject<Block> SEAL_ALTAR = BLOCKS.register("seal_altar",
            () -> new SealAltarBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(3.5F, 1200.0F)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> 7)
                    .sound(SoundType.STONE)));

    /** Oyulmuş, kırmızı rünlü karanlık taş (yapılarda kullanılır, inşaat için de güzel). */
    public static final RegistryObject<Block> RITUAL_STONE = BLOCKS.register("ritual_stone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(3.0F, 9.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.DEEPSLATE_BRICKS)));

    /** Kızıl ritüel feneri: karanlık yapıların ışığı. */
    public static final RegistryObject<Block> RITUAL_LANTERN = BLOCKS.register("ritual_lantern",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .strength(1.5F, 6.0F)
                    .lightLevel(state -> 13)
                    .sound(SoundType.GLASS)));

    public static final RegistryObject<Block> MANA_CRYSTAL_ORE = BLOCKS.register("mana_crystal_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3.5F, 3.0F)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> 5)
                    .sound(SoundType.AMETHYST_CLUSTER), UniformInt.of(2, 5)));
}
