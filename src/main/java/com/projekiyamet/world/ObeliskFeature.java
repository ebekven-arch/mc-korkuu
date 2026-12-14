package com.projekiyamet.world;

import com.projekiyamet.registry.ModBlocks;
import com.projekiyamet.registry.ModEntities;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** Kara Dikilitaş: yüksek, gözlü bir anıt. Etrafında mavi ruh ateşleri ve gölge şeytanlar dolaşır. */
public class ObeliskFeature extends Feature<NoneFeatureConfiguration> {

    public ObeliskFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        int cx = ctx.origin().getX();
        int cz = ctx.origin().getZ();
        if (!StructureUtil.isFlat(level, cx, cz, 5, 3)) return false;
        int base = StructureUtil.surface(level, cx, cz);

        BlockState brick = Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
        BlockState obsidian = Blocks.OBSIDIAN.defaultBlockState();

        // taban: 7x7 plaka
        for (int dx = -3; dx <= 3; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                StructureUtil.set(level, cx + dx, base - 1, cz + dz,
                        r.nextInt(4) == 0 ? Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState() : brick);
                for (int yy = base; yy <= base + 16; yy++) StructureUtil.air(level, cx + dx, yy, cz + dz);
            }
        }
        // gövde 3x3, 7 kat
        for (int dy = 0; dy < 7; dy++) {
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    StructureUtil.set(level, cx + dx, base + dy, cz + dz,
                            dy % 3 == 2 ? Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState() : obsidian);
                }
            }
        }
        // göz bandı: dört yüzde parlayan fener
        BlockState lantern = ModBlocks.RITUAL_LANTERN.get().defaultBlockState();
        StructureUtil.set(level, cx + 2, base + 4, cz, lantern);
        StructureUtil.set(level, cx - 2, base + 4, cz, lantern);
        StructureUtil.set(level, cx, base + 4, cz + 2, lantern);
        StructureUtil.set(level, cx, base + 4, cz - 2, lantern);
        // sivri tepe
        for (int dy = 7; dy < 14; dy++) StructureUtil.set(level, cx, base + dy, cz, obsidian);
        StructureUtil.set(level, cx, base + 14, cz, lantern);

        // ruh ateşleri
        for (int i = 0; i < 6; i++) {
            int fx = cx + r.nextInt(7) - 3, fz = cz + r.nextInt(7) - 3;
            if (Math.abs(fx - cx) <= 1 && Math.abs(fz - cz) <= 1) continue;
            StructureUtil.set(level, fx, base - 1, fz, Blocks.SOUL_SOIL.defaultBlockState());
            StructureUtil.set(level, fx, base, fz, Blocks.SOUL_FIRE.defaultBlockState());
        }
        // küçük sütunlar
        for (int k = 0; k < 6; k++) {
            double ang = k * Math.PI / 3.0D;
            int px = cx + (int) Math.round(Math.cos(ang) * 5.0D);
            int pz = cz + (int) Math.round(Math.sin(ang) * 5.0D);
            int py = StructureUtil.surface(level, px, pz);
            int h = 2 + r.nextInt(2);
            for (int i = 0; i < h; i++) StructureUtil.set(level, px, py + i, pz, brick);
            StructureUtil.set(level, px, py + h, pz, Blocks.CRYING_OBSIDIAN.defaultBlockState());
        }

        for (int i = 0; i < 2 + r.nextInt(2); i++) {
            double ang = r.nextDouble() * Math.PI * 2.0D;
            StructureUtil.spawn(level, ModEntities.SHADOW_DEMON.get(),
                    cx + 0.5D + Math.cos(ang) * 4.0D, base, cz + 0.5D + Math.sin(ang) * 4.0D, r);
        }
        if (r.nextInt(3) == 0) {
            StructureUtil.spawn(level, ModEntities.WATCHER_DEMON.get(), cx + 0.5D, base, cz + 4.5D, r);
        }
        return true;
    }
}
