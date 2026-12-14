package com.projekiyamet.entity;

import com.projekiyamet.item.AntiMagicSwordItem;
import com.projekiyamet.registry.ModEffects;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;

/** Tüm şeytanların ortak davranışı: kovalar, işaret bırakır ve MANA taşır. */
public abstract class AbstractDemonEntity extends Monster implements IDemon {

    private int mana = 50;
    private int maxMana = 50;
    private int manaRegenDelay = 0;

    protected AbstractDemonEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    // ------------------------------------------------------------- MANA

    /** Taban mana + gün başına %5 artış (60. güne kadar). */
    protected void initMana(int base, long day) {
        double mult = 1.0D + Math.min(day, 60L) * 0.05D;
        this.maxMana = (int) Math.round(base * mult);
        this.mana = this.maxMana;
    }

    public int getMana() {
        return this.mana;
    }

    public int getMaxMana() {
        return this.maxMana;
    }

    /** Yetenek için mana harcar. Yetmiyorsa false döner. */
    public boolean spendMana(int cost) {
        if (this.mana >= cost) {
            this.mana -= cost;
            this.manaRegenDelay = 40;
            return true;
        }
        return false;
    }

    /** Dışarıdan (anti-büyü silahlar) mana çeker. Mana biterse şeytan sersemler. */
    public void drainMana(int amount) {
        boolean hadMana = this.mana > 0;
        this.mana = Math.max(0, this.mana - amount);
        this.manaRegenDelay = 200;
        if (hadMana && this.mana == 0) {
            onManaDepleted();
        }
    }

    protected void onManaDepleted() {
        this.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 120, 1));
        this.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 120, 1));
    }

    public String getManaTierName() {
        if (this.maxMana < 80) return "Düşük";
        if (this.maxMana < 160) return "Orta";
        if (this.maxMana < 300) return "Yüksek";
        return "Çok Yüksek";
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (this.manaRegenDelay > 0) {
            this.manaRegenDelay--;
        } else if (this.mana < this.maxMana && this.tickCount % 20 == 0) {
            this.mana = Math.min(this.maxMana, this.mana + Math.max(1, this.maxMana / 50));
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("DemonMana", this.mana);
        tag.putInt("DemonMaxMana", this.maxMana);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("DemonMaxMana")) {
            this.maxMana = tag.getInt("DemonMaxMana");
            this.mana = Math.min(tag.getInt("DemonMana"), this.maxMana);
        }
    }

    /** Nasıl doğarsa doğsun (yumurta, yapı, doğal), içinde bulunduğu güne göre güçlenir. */
    @Override
    @Nullable
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
                                        MobSpawnType reason, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, data, tag);
        scaleForDay(level.getLevel().getDayTime() / 24000L);
        return result;
    }

    // ------------------------------------------------------------- KORKU

    /** Etrafında yükselen duman/ruh parçacıkları. */
    protected ParticleOptions ambientParticle() {
        return ParticleTypes.LARGE_SMOKE;
    }

    @Override
    public void aiStep() {
        if (this.level().isClientSide && this.random.nextInt(8) == 0) {
            this.level().addParticle(ambientParticle(),
                    this.getRandomX(0.6D), this.getRandomY(), this.getRandomZ(0.6D), 0.0D, 0.01D, 0.0D);
        }
        super.aiStep();
    }

    /** Oyuncuyu ilk fark ettiğinde kükrer. */
    @Override
    public void setTarget(@Nullable LivingEntity target) {
        boolean spotted = this.getTarget() == null && target != null;
        super.setTarget(target);
        if (spotted && !this.level().isClientSide) {
            this.playSound(SoundEvents.WARDEN_ANGRY, 1.2F, 0.7F + this.random.nextFloat() * 0.2F);
        }
    }

    // ------------------------------------------------------------- DAVRANIŞ

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2D, false));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    protected float markChance() {
        return 0.25F;
    }

    protected void onHitTarget(LivingEntity target) {
    }

    /** Elinde Anti-Büyü Kılıcı tutan hedef şeytan büyülerinden korunur. */
    protected boolean isAntiMagicProtected(LivingEntity target) {
        return target.getMainHandItem().getItem() instanceof AntiMagicSwordItem;
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living) {
            if (isAntiMagicProtected(living)) {
                this.drainMana(10);
            } else {
                if (this.random.nextFloat() < markChance()) {
                    living.addEffect(new MobEffectInstance(ModEffects.DEMON_MARK.get(), 20 * 120));
                }
                onHitTarget(living);
            }
        }
        return hit;
    }
}
