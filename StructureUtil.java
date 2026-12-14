package com.projekiyamet.world;

import com.projekiyamet.entity.AbstractDemonEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

/** Yapı üretiminde ortak yardımcılar. */
public final class StructureUtil {
    private StructureUtil() {
    }

    /** Zeminin hemen üstündeki ilk boş blok yüksekliği. */
    public static int surface(WorldGenLevel level, int x, int z) {
        return level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z);
    }

    public static void set(WorldGenLevel level, int x, int y, int z, BlockState state) {
        level.setBlock(new BlockPos(x, y, z), state, 2);
    }

    public static void air(WorldGenLevel level, int x, int y, int z) {
        level.setBlock(new BlockPos(x, y, z), Blocks.AIR.defaultBlockState(), 2);
    }

    public static boolean isWet(WorldGenLevel level, int x, int z) {
        BlockPos p = new BlockPos(x, surface(level, x, z) - 1, z);
        return !level.getFluidState(p).isEmpty() || !level.getFluidState(p.above()).isEmpty();
    }

    /** Merkez ve köşeler çok farklı yükseklikteyse (uçurum) yapı kurulmaz. */
    public static boolean isFlat(WorldGenLevel level, int cx, int cz, int radius, int tolerance) {
        int base = surface(level, cx, cz);
        int[][] pts = {{radius, 0}, {-radius, 0}, {0, radius}, {0, -radius},
                {radius, radius}, {-radius, -radius}, {radius, -radius}, {-radius, radius}};
        for (int[] p : pts) {
            if (Math.abs(surface(level, cx + p[0], cz + p[1]) - base) > tolerance) return false;
            if (isWet(level, cx + p[0], cz + p[1])) return false;
        }
        return !isWet(level, cx, cz);
    }

    public static void spawn(WorldGenLevel level, EntityType<? extends AbstractDemonEntity> type,
                             double x, double y, double z, RandomSource r) {
        AbstractDemonEntity e = type.create(level.getLevel());
        if (e == null) return;
        e.moveTo(x, y, z, r.nextFloat() * 360.0F, 0.0F);
        e.finalizeSpawn(level, level.getCurrentDifficultyAt(e.blockPosition()), MobSpawnType.STRUCTURE, null, null);
        e.setPersistenceRequired();
        level.addFreshEntityWithPassengers(e);
    }

    public static void chest(WorldGenLevel level, BlockPos pos, String lootPath, Direction facing, RandomSource r) {
        level.setBlock(pos, Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing), 2);
        RandomizableContainerBlockEntity.setLootTable(level, r, pos,
                new ResourceLocation("projekiyamet", lootPath));
    }
}
