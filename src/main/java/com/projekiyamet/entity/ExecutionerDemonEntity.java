package com.projekiyamet.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Cellat (Orta Şeytan): çuval başlı dev. Devasa palasıyla yere vurur, çevresini savurur (60 mana). */
public class ExecutionerDemonEntity extends AbstractDemonEntity {

    private int slamCooldown = 80;

    public ExecutionerDemonEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 30;
        initMana(260, 0);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 110.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 12.0D)
                .add(Attributes.FOLLOW_RANGE, 40.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.9D);
    }

    @Override
    public void scaleForDay(long day) {
        double d = Math.min(day, 60L);
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(110.0D + d * 1.8D);
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(12.0D + d * 0.18D);
        initMana(260, day);
        this.setHealth(this.getMaxHealth());
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (slamCooldown > 0) {
            slamCooldown--;
        }
        LivingEntity target = this.getTarget();
        if (target != null && slamCooldown <= 0 && this.distanceToSqr(target) < 16.0D
                && this.level() instanceof ServerLevel sl && this.spendMana(60)) {
            slamCooldown = 140 + this.random.nextInt(60);
            sl.playSound(null, this.blockPosition(), SoundEvents.ANVIL_LAND, SoundSource.HOSTILE, 1.6F, 0.5F);
            sl.sendParticles(ParticleTypes.EXPLOSION, this.getX(), this.getY() + 0.2D, this.getZ(), 6, 1.5D, 0.1D, 1.5D, 0.0D);
            sl.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, this.getX(), this.getY() + 0.3D, this.getZ(), 20, 2.0D, 0.1D, 2.0D, 0.02D);
            for (Player p : sl.getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(5.0D, 1.5D, 5.0D))) {
                Vec3 away = p.position().subtract(this.position()).multiply(1.0D, 0.0D, 1.0D).normalize();
                p.hurt(this.damageSources().mobAttack(this), (float) (this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.6D));
                p.push(away.x * 1.4D, 0.6D, away.z * 1.4D);
                p.hurtMarked = true;
                p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1));
            }
        }
    }

    @Override
    public int getRank() {
        return 2;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.RAVAGER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.IRON_GOLEM_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.RAVAGER_DEATH;
    }

    public float getVoicePitch() {
        return super.getVoicePitch() * 0.55F;
    }
}
