package com.projekiyamet.world;

import com.projekiyamet.entity.LowerVariant;
import com.projekiyamet.registry.ModBlocks;
import com.projekiyamet.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** Ritüel Halkası: karanlık taştan çember, sekiz sütun, ortasında Mühür Sunağı ve nöbetçi şeytanlar. */
public class RitualCircleFeature extends Feature<NoneFeatureConfiguration> {

    private static final int R = 9;

    public RitualCircleFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        int cx = ctx.origin().getX();
        int cz = ctx.origin().getZ();
        if (!StructureUtil.isFlat(level, cx, cz, R, 4)) return false;

        BlockState[] floor = {
                Blocks.BLACKSTONE.defaultBlockState(), Blocks.BLACKSTONE.defaultBlockState(),
                Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState(),
                Blocks.POLISHED_BLACKSTONE.defaultBlockState(), Blocks.SOUL_SOIL.defaultBlockState()};

        for (int dx = -R; dx <= R; dx++) {
            for (int dz = -R; dz <= R; dz++) {
                double dist = Math.sqrt(dx * dx + dz * dz);
                if (dist > R) continue;
                int x = cx + dx, z = cz + dz;
                int sy = StructureUtil.surface(level, x, z);
                BlockState s;
                if (dist <= 1.5) s = Blocks.OBSIDIAN.defaultBlockState();
                else if (dist >= 6.5 && dist <= 8.0 && r.nextInt(3) != 0) s = Blocks.CRYING_OBSIDIAN.defaultBlockState();
                else if (dist >= 3.5 && dist <= 4.5) s = ModBlocks.RITUAL_STONE.get().defaultBlockState();
                else s = floor[r.nextInt(floor.length)];
                StructureUtil.set(level, x, sy - 1, z, s);
                for (int yy = sy; yy <= sy + 7; yy++) {
                    StructureUtil.air(level, x, yy, z);
                }
            }
        }

        int cy = StructureUtil.surface(level, cx, cz);
        StructureUtil.set(level, cx, cy, cz, ModBlocks.SEAL_ALTAR.get().defaultBlockState());

        for (int k = 0; k < 8; k++) {
            double ang = k * Math.PI / 4.0D;
            int px = cx + (int) Math.round(Math.cos(ang) * 7.5D);
            int pz = cz + (int) Math.round(Math.sin(ang) * 7.5D);
            int py = StructureUtil.surface(level, px, pz);
            int h = 4 + r.nextInt(3);
            for (int i = 0; i < h; i++) {
                BlockState b = (i % 2 == 1) ? Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState()
                        : Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
                StructureUtil.set(level, px, py + i, pz, b);
            }
            StructureUtil.set(level, px, py + h, pz, ModBlocks.RITUAL_LANTERN.get().defaultBlockState());
        }

        StructureUtil.chest(level, new BlockPos(cx + 2, cy, cz), "chests/ritual_circle", Direction.WEST, r);

        // nöbetçiler: bir orta seviye + alt seviye sürü
        double y = cy + 1.0D;
        StructureUtil.spawn(level, r.nextBoolean() ? ModEntities.FLAME_DEMON.get() : ModEntities.SHADOW_DEMON.get(),
                cx + 0.5D, y, cz + 3.5D, r);
        LowerVariant[] pack = {LowerVariant.IMP, LowerVariant.WRETCH, LowerVariant.CRAWLER};
        int n = 3 + r.nextInt(3);
        for (int i = 0; i < n; i++) {
            double ang = r.nextDouble() * Math.PI * 2.0D;
            double rad = 3.0D + r.nextDouble() * 3.0D;
            StructureUtil.spawn(level, ModEntities.LOWER.get(pack[r.nextInt(pack.length)]).get(),
                    cx + 0.5D + Math.cos(ang) * rad, y, cz + 0.5D + Math.sin(ang) * rad, r);
        }
        return true;
    }
}
