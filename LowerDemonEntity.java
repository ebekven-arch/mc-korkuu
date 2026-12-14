package com.projekiyamet.entity;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Alt Şeytan: 6 farklı türü var (bkz. LowerVariant). */
public class LowerDemonEntity extends AbstractDemonEntity {

    private final LowerVariant variant;
    private int leapCooldown = 40;

    public LowerDemonEntity(EntityType<? extends Monster> type, Level level, LowerVariant variant) {
        super(type, level);
        this.variant = variant;
        this.xpReward = variant.xp;
        initMana(variant.mana, 0);
    }

    public static AttributeSupplier.Builder createAttributes(LowerVariant v) {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, v.health)
                .add(Attributes.MOVEMENT_SPEED, v.speed)
                .add(Attributes.ATTACK_DAMAGE, v.damage)
                .add(Attributes.FOLLOW_RANGE, v.follow)
                .add(Attributes.KNOCKBACK_RESISTANCE, v.knockbackResist);
    }

    public LowerVariant getVariant() {
        return this.variant;
    }

    @Override
    public void scaleForDay(long day) {
        double d = Math.min(day, 60L);
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(variant.health * (1.0D + d * 0.04D));
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(variant.damage * (1.0D + d * 0.03D));
        initMana(variant.mana, day);
        this.setHealth(this.getMaxHealth());
    }

    @Override
    public int getRank() {
        return 1;
    }

    /** Sürüngen zıplayarak saldırır (20 mana harcar). */
    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (variant == LowerVariant.CRAWLER) {
            if (leapCooldown > 0) {
                leapCooldown--;
            }
            LivingEntity target = this.getTarget();
            if (target != null && leapCooldown <= 0 && this.onGround()) {
                double dist = this.distanceToSqr(target);
                if (dist > 9.0D && dist < 100.0D && this.spendMana(20)) {
                    Vec3 dir = target.position().subtract(this.position()).normalize();
                    this.setDeltaMovement(dir.x * 0.9D, 0.5D, dir.z * 0.9D);
                    leapCooldown = 60 + this.random.nextInt(40);
                }
            }
        }
    }

    public float getVoicePitch() {
        return super.getVoicePitch() * variant.pitch;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return switch (variant) {
            case IMP -> SoundEvents.VEX_AMBIENT;
            case WRETCH -> SoundEvents.EVOKER_AMBIENT;
            case CRAWLER -> SoundEvents.SPIDER_AMBIENT;
            case LANKY -> SoundEvents.PHANTOM_AMBIENT;
            case GLUTTON -> SoundEvents.RAVAGER_AMBIENT;
            case BRUTE -> SoundEvents.ZOGLIN_AMBIENT;
        };
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return switch (variant) {
            case IMP -> SoundEvents.VEX_HURT;
            case WRETCH -> SoundEvents.EVOKER_HURT;
            case CRAWLER -> SoundEvents.SPIDER_HURT;
            case LANKY -> SoundEvents.PHANTOM_HURT;
            case GLUTTON -> SoundEvents.RAVAGER_HURT;
            case BRUTE -> SoundEvents.ZOGLIN_HURT;
        };
    }

    @Override
    protected SoundEvent getDeathSound() {
        return switch (variant) {
            case IMP -> SoundEvents.VEX_DEATH;
            case WRETCH -> SoundEvents.EVOKER_DEATH;
            case CRAWLER -> SoundEvents.SPIDER_DEATH;
            case LANKY -> SoundEvents.PHANTOM_DEATH;
            case GLUTTON -> SoundEvents.RAVAGER_DEATH;
            case BRUTE -> SoundEvents.ZOGLIN_DEATH;
        };
    }
}
