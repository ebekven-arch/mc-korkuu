package com.projekiyamet.entity;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Gözlemci (Orta Şeytan): biri ona BAKARKEN donar, bakmayı bıraktığın an çok hızlı koşar.
 * Gözünü ondan ayırma.
 */
public class WatcherDemonEntity extends AbstractDemonEntity {

    public WatcherDemonEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 30;
        initMana(240, 0);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 70.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.5D)
                .add(Attributes.ATTACK_DAMAGE, 9.0D)
                .add(Attributes.FOLLOW_RANGE, 48.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.4D);
    }

    @Override
    public void scaleForDay(long day) {
        double d = Math.min(day, 60L);
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(70.0D + d * 1.2D);
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(9.0D + d * 0.15D);
        initMana(240, day);
        this.setHealth(this.getMaxHealth());
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && this.tickCount % 2 == 0) {
            boolean watched = isWatched();
            if (watched != this.isNoAi()) {
                this.setNoAi(watched);
            }
        }
    }

    private boolean isWatched() {
        for (Player p : this.level().getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(48.0D),
                pl -> pl.isAlive() && !pl.isSpectator())) {
            Vec3 toMe = this.getEyePosition().subtract(p.getEyePosition());
            if (toMe.length() < 1.2D) {
                continue;
            }
            if (p.getLookAngle().dot(toMe.normalize()) > 0.72D && p.hasLineOfSight(this)) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected ParticleOptions ambientParticle() {
        return ParticleTypes.ASH;
    }

    @Override
    public int getRank() {
        return 2;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.WARDEN_NEARBY_CLOSE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.PHANTOM_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.WARDEN_DEATH;
    }
}
