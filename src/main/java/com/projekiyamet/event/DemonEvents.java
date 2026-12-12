package com.projekiyamet.event;

import com.projekiyamet.entity.LowerDemonEntity;
import com.projekiyamet.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/** Gün sistemi: geceleri, gün ilerledikçe daha çok ve daha güçlü şeytan + jumpscare olayları. */
public class DemonEvents {

    private static final long FIRST_DEMON_DAY = 2L; // 3. günün gecesinden itibaren

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.side.isClient()) return;
        if (!(event.player instanceof ServerPlayer player)) return;

        ServerLevel level = player.serverLevel();
        if (level.dimension() != Level.OVERWORLD) return;
        if (player.tickCount % 200 != 0) return; // yaklaşık 10 saniyede bir
        if (level.isDay()) return;

        long day = level.getDayTime() / 24000L;
        if (day < FIRST_DEMON_DAY) return;

        RandomSource r = level.random;

        int maxNear = (int) Math.min(2 + day / 3, 12);
        AABB box = player.getBoundingBox().inflate(48.0D);
        int existing = level.getEntitiesOfClass(LowerDemonEntity.class, box).size();
        double chance = Math.min(0.35D + day * 0.02D, 0.9D);
        if (existing < maxNear && r.nextDouble() < chance) {
            trySpawnAround(level, player, day);
        }

        if (r.nextFloat() < 0.04F) {
            jumpscare(level, player, day);
        }
    }

    private void trySpawnAround(ServerLevel level, ServerPlayer player, long day) {
        RandomSource r = level.random;
        for (int i = 0; i < 8; i++) {
            double ang = r.nextDouble() * Math.PI * 2.0D;
            double dist = 22 + r.nextInt(16);
            int x = (int) (player.getX() + Math.cos(ang) * dist);
            int z = (int) (player.getZ() + Math.sin(ang) * dist);
            if (!level.hasChunkAt(new BlockPos(x, 64, z))) continue;
            int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
            BlockPos pos = new BlockPos(x, y, z);
            if (level.getMaxLocalRawBrightness(pos) > 7) continue;
            if (spawnDemon(level, x + 0.5D, y, z + 0.5D, day)) return;
        }
    }

    private boolean spawnDemon(ServerLevel level, double x, double y, double z, long day) {
        LowerDemonEntity demon = ModEntities.LOWER_DEMON.get().create(level);
        if (demon == null) return false;
        demon.moveTo(x, y, z, level.random.nextFloat() * 360.0F, 0.0F);
        if (!level.noCollision(demon)) return false;
        demon.scaleForDay(day);
        demon.finalizeSpawn(level, level.getCurrentDifficultyAt(demon.blockPosition()),
                MobSpawnType.EVENT, null, null);
        level.addFreshEntity(demon);
        return true;
    }

    private void jumpscare(ServerLevel level, ServerPlayer player, long day) {
        Vec3 back = player.getLookAngle().multiply(1, 0, 1).normalize().scale(-5.0D);
        switch (level.random.nextInt(3)) {
            case 0 -> {
                player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 80, 0, false, false));
                level.playSound(null, player.blockPosition(), SoundEvents.WARDEN_NEARBY_CLOSEST,
                        SoundSource.AMBIENT, 1.5F, 0.6F);
            }
            case 1 -> level.playSound(null, player.getX() + back.x, player.getY(), player.getZ() + back.z,
                    SoundEvents.GHAST_SCREAM, SoundSource.HOSTILE, 2.0F, 0.5F);
            default -> {
                player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0, false, false));
                level.playSound(null, player.blockPosition(), SoundEvents.ENDERMAN_SCREAM,
                        SoundSource.HOSTILE, 1.5F, 0.5F);
                spawnDemon(level, player.getX() + back.x, player.getY(), player.getZ() + back.z, day);
            }
        }
    }
}
