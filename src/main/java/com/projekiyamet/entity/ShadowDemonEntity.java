package com.projekiyamet.entity;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Gölge Şeytanı (Orta Şeytan): hedefin arkasına ışınlanır, vurunca karanlık bırakır. */
public class ShadowDemonEntity extends AbstractDemonEntity {

    private int teleportCooldown = 60;

    public ShadowDemonEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 20;
        initMana(220, 0);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 36.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.33D)
                .add(Attributes.ATTACK_DAMAGE, 5.0D)
                .add(Attributes.FOLLOW_RANGE, 48.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.3D);
    }

    @Override
    public void scaleForDay(long day) {
        double d = Math.min(day, 60L);
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(36.0D + d * 0.9D);
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(5.0D + d * 0.12D);
        initMana(220, day);
        this.setHealth(this.getMaxHealth());
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (this.teleportCooldown > 0) {
            this.teleportCooldown--;
        }
        LivingEntity target = this.getTarget();
        if (target != null && this.teleportCooldown <= 0 && this.distanceToSqr(target) > 36.0D && this.spendMana(30)) {
            this.teleportCooldown = 100 + this.random.nextInt(80);
            Vec3 back = target.getLookAngle().multiply(1.0D, 0.0D, 1.0D).normalize().scale(-2.5D);
            if (this.randomTeleport(target.getX() + back.x, target.getY(), target.getZ() + back.z, true)) {
                this.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 0.5F);
            }
        }
    }

    @Override
    protected ParticleOptions ambientParticle() {
        return ParticleTypes.SQUID_INK;
    }

    @Override
    protected float markChance() {
        return 0.4F;
    }

    @Override
    protected void onHitTarget(LivingEntity target) {
        target.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0));
    }

    @Override
    public int getRank() {
        return 2;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENDERMAN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENDERMAN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENDERMAN_DEATH;
    }
}
