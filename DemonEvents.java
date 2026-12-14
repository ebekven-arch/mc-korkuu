package com.projekiyamet.event;

import com.projekiyamet.entity.AbstractDemonEntity;
import com.projekiyamet.entity.LowerVariant;
import com.projekiyamet.item.AntiMagicSwordItem;
import com.projekiyamet.item.CrossItem;
import com.projekiyamet.registry.ModArmorMaterials;
import com.projekiyamet.registry.ModEffects;
import com.projekiyamet.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.ArrayList;
import java.util.List;

/**
 * Gün sistemi, korku seviyesi, kalp atışı, jumpscare ve geceleri ek sürü doğurma.
 * (Normal doğuşlar CommonModEvents + biyom değiştiricisi ile olur.)
 */
public class DemonEvents {

    private static final long FIRST_DEMON_DAY = 2L;
    private static final long MIDDLE_DEMON_DAY = 8L;
    private static final long STRONG_DEMON_DAY = 14L;
    private static final String FEAR = "pk_fear";
    private static final String FEAR_TIER = "pk_fear_tier";

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.side.isClient()) return;
        if (!(event.player instanceof ServerPlayer player)) return;

        ServerLevel level = player.serverLevel();
        if (level.dimension() != Level.OVERWORLD) return;

        long dayTime = level.getDayTime();
        if (dayTime % 24000L == 40L) {
            announceDay(player, dayTime / 24000L + 1L);
        }

        if (player.tickCount % 24 == 0) {
            fearTick(level, player);
        }
        if (player.tickCount % 200 != 0) return;

        applySetBonus(player);

        if (level.isDay()) return;
        long day = dayTime / 24000L;
        if (day < FIRST_DEMON_DAY) return;

        RandomSource r = level.random;
        int maxNear = (int) Math.min(2 + day / 3, 12);
        AABB box = player.getBoundingBox().inflate(48.0D);
        int existing = level.getEntitiesOfClass(AbstractDemonEntity.class, box).size();
        double chance = Math.min(0.20D + day * 0.015D, 0.6D);
        if (existing < maxNear && r.nextDouble() < chance) {
            trySpawnAround(level, player, day);
        }

        int fear = player.getPersistentData().getInt(FEAR);
        float scareChance = (float) Math.min(0.03D + day * 0.002D + fear * 0.0012D, 0.18D);
        if (r.nextFloat() < scareChance) {
            jumpscare(level, player, day);
        }
    }

    // ------------------------------------------------------------ GÜN

    private void announceDay(ServerPlayer player, long day) {
        String sub = "";
        if (day == 3) sub = "Geceleri artık yalnız değilsin.";
        else if (day == 5) sub = "Sürüngenler kaçak değil, avcı.";
        else if (day == 9) sub = "Daha büyük şeyler uyanıyor...";
        else if (day == 12) sub = "Çuvallı bir gölge dolaşıyor.";
        else if (day == 14) sub = "Bakma. Bakarsan donar.";
        else if (day % 10 == 0) sub = "Hâlâ hayattasın.";
        player.connection.send(new ClientboundSetTitlesAnimationPacket(15, 50, 25));
        player.connection.send(new ClientboundSetSubtitleTextPacket(Component.literal("\u00a77" + sub)));
        player.connection.send(new ClientboundSetTitleTextPacket(Component.literal("\u00a74GÜN " + day)));
    }

    // ------------------------------------------------------------ KORKU

    private void fearTick(ServerLevel level, ServerPlayer player) {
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

        CompoundTag data = player.getPersistentData();
        int fear = data.getInt(FEAR);
        int delta = 0;
        if (nearest != null) {
            delta += best < 100.0D ? 6 : 3;
            level.playSound(null, player.blockPosition(), SoundEvents.WARDEN_HEARTBEAT,
                    SoundSource.HOSTILE, 1.0F, best < 100.0D ? 1.3F : 1.0F);
            if (best < 64.0D && level.random.nextInt(6) == 0) {
                level.playSound(null, player.blockPosition(), SoundEvents.WARDEN_NEARBY_CLOSEST,
                        SoundSource.HOSTILE, 1.2F, 0.8F);
            }
        }
        int light = level.getMaxLocalRawBrightness(player.blockPosition());
        if (light <= 4 && !level.isDay()) delta += 1;
        else if (light >= 10) delta -= 2;
        if (protectedFromDread(player)) delta -= 3;
        if (nearest == null && delta > 0 && fear > 50) delta = 0;

        fear = Math.max(0, Math.min(100, fear + delta));
        data.putInt(FEAR, fear);

        int tier = fear >= 90 ? 2 : fear >= 60 ? 1 : 0;
        int oldTier = data.getInt(FEAR_TIER);
        if (tier > oldTier) {
            player.displayClientMessage(Component.literal(tier == 2
                    ? "\u00a74Nefes alamıyorsun..." : "\u00a7cKalbin deli gibi atıyor..."), true);
        }
        data.putInt(FEAR_TIER, tier);
        if (tier == 2 && level.random.nextInt(3) == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, false, false));
        }
    }

    private boolean protectedFromDread(Player p) {
        return p.getMainHandItem().getItem() instanceof CrossItem
                || p.getOffhandItem().getItem() instanceof CrossItem
                || p.getMainHandItem().getItem() instanceof AntiMagicSwordItem
                || hasFullHunterSet(p);
    }

    private boolean isHunter(Player p, EquipmentSlot slot) {
        return p.getItemBySlot(slot).getItem() instanceof ArmorItem a && a.getMaterial() == ModArmorMaterials.HUNTER;
    }

    private boolean hasFullHunterSet(Player p) {
        return isHunter(p, EquipmentSlot.HEAD) && isHunter(p, EquipmentSlot.CHEST)
                && isHunter(p, EquipmentSlot.LEGS) && isHunter(p, EquipmentSlot.FEET);
    }

    /** Avcı Zırhı takımı: işaret tutmaz, karanlıkta görüş verir. */
    private void applySetBonus(ServerPlayer player) {
        if (hasFullHunterSet(player)) {
            player.removeEffect(ModEffects.DEMON_MARK.get());
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 15, 0, false, false));
        }
    }

    // ------------------------------------------------------------ DOĞUŞ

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

    private boolean isLower(EntityType<?> t) {
        for (LowerVariant v : LowerVariant.values()) {
            if (ModEntities.LOWER.get(v).get() == t) return true;
        }
        return false;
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

            EntityType<? extends AbstractDemonEntity> type = pickType(day, r);
            // alt seviyeler çoğunlukla sürü halinde, bazıları tek
            int count = isLower(type) && r.nextFloat() < 0.65F ? 2 + r.nextInt(3) : 1;
            int spawned = 0;
            for (int k = 0; k < count; k++) {
                double ox = x + 0.5D + (r.nextDouble() - 0.5D) * 6.0D;
                double oz = z + 0.5D + (r.nextDouble() - 0.5D) * 6.0D;
                int oy = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (int) ox, (int) oz);
                if (spawnDemon(level, type, ox, oy, oz)) spawned++;
            }
            if (spawned > 0) return;
        }
    }

    private boolean spawnDemon(ServerLevel level, EntityType<? extends AbstractDemonEntity> type,
                               double x, double y, double z) {
        AbstractDemonEntity demon = type.create(level);
        if (demon == null) return false;
        demon.moveTo(x, y, z, level.random.nextFloat() * 360.0F, 0.0F);
        if (!level.noCollision(demon)) return false;
        demon.finalizeSpawn(level, level.getCurrentDifficultyAt(demon.blockPosition()),
                MobSpawnType.EVENT, null, null);
        level.addFreshEntity(demon);
        return true;
    }

    // ------------------------------------------------------------ JUMPSCARE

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
                spawnDemon(level, pickType(day, level.random), player.getX() + back.x, player.getY(), player.getZ() + back.z);
            }
        }
    }
}
