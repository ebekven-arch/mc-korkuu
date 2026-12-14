package com.projekiyamet.item;

import com.projekiyamet.entity.AbstractDemonEntity;
import com.projekiyamet.entity.IDemon;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;

/** Gümüş Kılıç: şeytanlara ekstra hasar. Yetenek: Kutsal Parıltı (yakındaki şeytanları ifşa eder). */
public class SilverSwordItem extends SkillSwordItem {

    public SilverSwordItem(Tier tier, int damage, float speed, Properties props) {
        super(tier, damage, speed, props);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (target instanceof IDemon && !attacker.level().isClientSide) {
            target.invulnerableTime = 0;
            target.hurt(attacker.level().damageSources().magic(), 4.0F);
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override protected int skillCooldown() { return 20 * 20; }
    @Override protected String skillName() { return "Kutsal Parıltı"; }
    @Override protected String skillDescription() { return "24 blok içindeki şeytanlar parlar ve mana kaybeder."; }

    @Override
    protected void activate(ServerLevel level, Player player, ItemStack stack) {
        for (AbstractDemonEntity d : level.getEntitiesOfClass(AbstractDemonEntity.class,
                player.getBoundingBox().inflate(24.0D))) {
            d.addEffect(new MobEffectInstance(MobEffects.GLOWING, 20 * 15, 0));
            d.drainMana(30);
            level.sendParticles(ParticleTypes.END_ROD, d.getX(), d.getY() + 1.0D, d.getZ(), 10, 0.3D, 0.6D, 0.3D, 0.02D);
        }
        level.sendParticles(ParticleTypes.END_ROD, player.getX(), player.getY() + 1.0D, player.getZ(), 40, 1.2D, 1.0D, 1.2D, 0.05D);
        level.playSound(null, player.blockPosition(), SoundEvents.BEACON_POWER_SELECT, SoundSource.PLAYERS, 1.2F, 1.4F);
    }
}
