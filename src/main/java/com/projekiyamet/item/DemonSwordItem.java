package com.projekiyamet.item;

import com.projekiyamet.registry.ModEffects;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.phys.Vec3;

/** Şeytan Kılıcı: vurduğunu yakar, bazen sahibini işaretler. Yetenek: Cehennem Dalgası (bedeli işaret). */
public class DemonSwordItem extends SkillSwordItem {

    public DemonSwordItem(Tier tier, int damage, float speed, Properties props) {
        super(tier, damage, speed, props);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!attacker.level().isClientSide) {
            target.setSecondsOnFire(4);
            if (attacker.getRandom().nextFloat() < 0.08F) {
                attacker.addEffect(new MobEffectInstance(ModEffects.DEMON_MARK.get(), 600));
            }
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }

    @Override protected int skillCooldown() { return 15 * 20; }
    @Override protected String skillName() { return "Cehennem Dalgası"; }
    @Override protected String skillDescription() { return "Önündeki koniyi yakar. Bedeli: Şeytan İşareti."; }

    @Override
    protected void activate(ServerLevel level, Player player, ItemStack stack) {
        Vec3 look = player.getLookAngle();
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(7.0D), x -> x != player && x.isAlive())) {
            Vec3 to = e.position().subtract(player.position()).normalize();
            if (to.dot(look) > 0.55D) {
                e.setSecondsOnFire(6);
                e.hurt(level.damageSources().playerAttack(player), 7.0F);
            }
        }
        for (int i = 1; i <= 6; i++) {
            Vec3 p = player.getEyePosition().add(look.scale(i));
            level.sendParticles(ParticleTypes.FLAME, p.x, p.y - 0.3D, p.z, 12, 0.3D * i / 3.0D, 0.3D, 0.3D * i / 3.0D, 0.02D);
        }
        player.addEffect(new MobEffectInstance(ModEffects.DEMON_MARK.get(), 20 * 10));
        level.playSound(null, player.blockPosition(), SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 1.4F, 0.6F);
    }
}
