package com.projekiyamet.event;

import com.projekiyamet.entity.AbstractDemonEntity;
import com.projekiyamet.entity.LowerVariant;
import com.projekiyamet.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.ArrayList;
import java.util.List;

/** Gün sistemi: geceleri, gün ilerledikçe daha çok, daha güçlü ve daha çeşitli şeytan + jumpscare. */
public class DemonEvents {

    private static final long FIRST_DEMON_DAY = 2L;   // 3. günün gecesinden itibaren
    private static final long MIDDLE_DEMON_DAY = 8L;  // 9. günden itibaren orta şeytanlar
    private static final long STRONG_DEMON_DAY = 14L; // 15. günden itibaren daha sık

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.side.isClient()) return;
        if (!(event.player instanceof ServerPlayer player)) return;

        ServerLevel level = player.serverLevel();
        if (level.dimension() != Level.OVERWORLD) return;
        if (player.tickCount % 24 == 0) heartbeat(level, player);
        if (player.tickCount % 200 != 0) return; // yaklaşık 10 saniyede bir
        if (level.isDay()) return;

        long day = level.getDayTime() / 24000L;
        if (day < FIRST_DEMON_DAY) return;

        RandomSource r = level.random;

        int maxNear = (int) Math.min(2 + day / 3, 12);
        AABB box = player.getBoundingBox().inflate(48.0D);
        int existing = level.getEntitiesOfClass(AbstractDemonEntity.class, box).size();
        double chance = Math.min(0.35D + day * 0.02D, 0.9D);
        if (existing < maxNear && r.nextDouble() < chance) {
            trySpawnAround(level, player, day);
        }

        float scareChance = (float) Math.min(0.04D + day * 0.002D, 0.12D);
        if (r.nextFloat() < scareChance) {
            jumpscare(level, player, day);
        }
    }

    private EntityType<? extends AbstractDemonEntity> pickType(long day, RandomSource r) {
        if (day >= MIDDLE_DEMON_DAY) {
            boolean strong = day >= STRONG_DEMON_DAY;
            float roll = r.nextFloat();
            float acc = strong ? 0.18F : 0.10F;
            if (roll < acc) return ModEntities.FLAME_DEMON.get();
            acc += strong ? 0.18F : 0.14F;
            if (roll < acc) return ModEntities.SHADOW_DEMON.get();
            if (day >= 11) {
                acc += strong ? 0.12F : 0.06F;
                if (roll < acc) return ModEntities.EXECUTIONER_DEMON.get();
            }
            if (day >= 13) {
                acc += 0.08F;
                if (roll < acc) return ModEntities.WATCHER_DEMON.get();
            }
        }
        List<LowerVariant> pool = new ArrayList<>();
        for (LowerVariant v : LowerVariant.values()) {
            if (day >= v.minDay) pool.add(v);
        }
        LowerVariant pick = pool.get(r.nextInt(pool.size()));
        return ModEntities.LOWER.get(pick).get();
    }

    /** Seni hedef alan bir şeytan yakındaysa kalp atışı duyarsın; yaklaştıkça hızlanır. */
    private void heartbeat(ServerLevel level, ServerPlayer player) {
        AbstractDemonEntity nearest = null;
        double best = 24.0D * 24.0D;
        for (AbstractDemonEntity d : level.getEntitiesOfClass(AbstractDemonEntity.class,
                player.getBoundingBox().inflate(24.0D))) {
            if (d.getTarget() == player) {
                double dist = d.distanceToSqr(player);
                if (dist < best) {
                    best = dist;
                    nearest = d;
                }
            }
        }
        if (nearest != null) {
            level.playSound(null, player.blockPosition(), SoundEvents.WARDEN_HEARTBEAT,
                    SoundSource.HOSTILE, 1.0F, best < 100.0D ? 1.3F : 1.0F);
            if (best < 64.0D && level.random.nextInt(6) == 0) {
                level.playSound(null, player.blockPosition(), SoundEvents.WARDEN_NEARBY_CLOSEST,
                        SoundSource.HOSTILE, 1.2F, 0.8F);
            }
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
        EntityType<? extends AbstractDemonEntity> type = pickType(day, level.random);
        AbstractDemonEntity demon = type.create(level);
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
