package com.projekiyamet.world;

import com.projekiyamet.entity.LowerVariant;
import com.projekiyamet.registry.ModBlocks;
import com.projekiyamet.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** Terk Edilmiş Araştırma Karakolu: yıkık laboratuvar binası, içinde günlükler ve serumlar. */
public class OutpostFeature extends Feature<NoneFeatureConfiguration> {

    public OutpostFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource r = ctx.random();
        int cx = ctx.origin().getX();
        int cz = ctx.origin().getZ();
        if (!StructureUtil.isFlat(level, cx, cz, 6, 3)) return false;

        int base = StructureUtil.surface(level, cx, cz);
        BlockState[] bricks = {
                Blocks.STONE_BRICKS.defaultBlockState(), Blocks.STONE_BRICKS.defaultBlockState(),
                Blocks.CRACKED_STONE_BRICKS.defaultBlockState(), Blocks.MOSSY_STONE_BRICKS.defaultBlockState()};

        for (int dx = -4; dx <= 4; dx++) {
            for (int dz = -4; dz <= 4; dz++) {
                int x = cx + dx, z = cz + dz;
                StructureUtil.set(level, x, base - 3, z, Blocks.COBBLESTONE.defaultBlockState());
                StructureUtil.set(level, x, base - 2, z, Blocks.COBBLESTONE.defaultBlockState());
                StructureUtil.set(level, x, base - 1, z, Blocks.SMOOTH_STONE.defaultBlockState());
                boolean wall = Math.abs(dx) == 4 || Math.abs(dz) == 4;
                for (int dy = 0; dy <= 5; dy++) {
                    int y = base + dy;
                    if (wall && dy <= 3) {
                        boolean window = dy >= 1 && dy <= 2
                                && ((Math.abs(dx) == 4 && Math.abs(dz) == 2) || (Math.abs(dz) == 4 && Math.abs(dx) == 2));
                        boolean door = dz == -4 && dx == 0 && dy <= 1;
                        if (door) StructureUtil.air(level, x, y, z);
                        else if (window) StructureUtil.set(level, x, y, z, Blocks.IRON_BARS.defaultBlockState());
                        else if (r.nextInt(8) == 0) StructureUtil.air(level, x, y, z);
                        else StructureUtil.set(level, x, y, z, bricks[r.nextInt(bricks.length)]);
                    } else if (dy == 4) {
                        boolean center = dx == 0 && dz == 0;
                        if (center || r.nextInt(4) != 0) StructureUtil.set(level, x, y, z, bricks[r.nextInt(bricks.length)]);
                        else StructureUtil.air(level, x, y, z);
                    } else if (dy == 5) {
                        StructureUtil.air(level, x, y, z);
                    } else if (!wall) {
                        StructureUtil.air(level, x, y, z);
                    }
                }
            }
        }
        // köşe sütunları
        for (int sx = -4; sx <= 4; sx += 8) {
            for (int sz = -4; sz <= 4; sz += 8) {
                StructureUtil.set(level, cx + sx, base + 4, cz + sz, Blocks.CHISELED_STONE_BRICKS.defaultBlockState());
            }
        }

        // iç donanım
        StructureUtil.chest(level, new BlockPos(cx + 3, base, cz + 3), "chests/outpost", Direction.NORTH, r);
        StructureUtil.chest(level, new BlockPos(cx - 3, base, cz + 3), "chests/outpost", Direction.NORTH, r);
        StructureUtil.set(level, cx - 3, base, cz - 3, Blocks.CAULDRON.defaultBlockState());
        StructureUtil.set(level, cx + 3, base, cz - 3, Blocks.LECTERN.defaultBlockState());
        StructureUtil.set(level, cx, base, cz + 3, Blocks.BREWING_STAND.defaultBlockState());
        StructureUtil.set(level, cx, base + 3, cz,
                Blocks.SOUL_LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true));
        StructureUtil.set(level, cx + 3, base + 1, cz - 3, ModBlocks.RITUAL_LANTERN.get().defaultBlockState());
        for (int i = 0; i < 5; i++) {
            int wx = cx + r.nextInt(7) - 3, wz = cz + r.nextInt(7) - 3;
            if (level.isEmptyBlock(new BlockPos(wx, base + 3, wz))) {
                StructureUtil.set(level, wx, base + 3, wz, Blocks.COBWEB.defaultBlockState());
            }
        }

        // sürü
        LowerVariant[] pack = {LowerVariant.IMP, LowerVariant.WRETCH, LowerVariant.CRAWLER};
        int n = 3 + r.nextInt(3);
        for (int i = 0; i < n; i++) {
            double ang = r.nextDouble() * Math.PI * 2.0D;
            double rad = r.nextDouble() * 2.5D;
            StructureUtil.spawn(level, ModEntities.LOWER.get(pack[r.nextInt(pack.length)]).get(),
                    cx + 0.5D + Math.cos(ang) * rad, base, cz + 0.5D + Math.sin(ang) * rad, r);
        }
        return true;
    }
}
