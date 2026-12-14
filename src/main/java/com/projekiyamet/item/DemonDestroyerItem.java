package com.projekiyamet.item;

import com.projekiyamet.entity.AbstractDemonEntity;
import com.projekiyamet.entity.IDemon;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.phys.Vec3;

/** Şeytan Yok Edici: ağır pala. Yetenek: Yıkıcı Darbe (çevreye yer sarsıntısı). */
public class DemonDestroyerItem extends SkillSwordItem {

    public DemonDestroyerItem(Tier tier, int damage, float speed, Properties props) {
        super(tier, damage, speed, props);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!attacker.level().isClientSide && target instanceof AbstractDemonEntity demon) {
            boolean drained = demon.getMana() <= 0;
            demon.drainMana(60);
            target.knockback(0.9D, attacker.getX() - target.getX(), attacker.getZ() - target.getZ());
            if (drained) {
                target.invulnerableTime = 0;
                target.hurt(attacker.level().damageSources().magic(), 10.0F);
            }
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override protected int skillCooldown() { return 14 * 20; }
    @Override protected String skillName() { return "Yıkıcı Darbe"; }
    @Override protected String skillDescription() { return "Yere vurup çevreyi savurur. Şeytanlara çok daha sert çarpar."; }

    @Override
    protected void activate(ServerLevel level, Player player, ItemStack stack) {
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(6.0D, 2.0D, 6.0D), x -> x != player && x.isAlive())) {
            float dmg = e instanceof IDemon ? 20.0F : 10.0F;
            e.hurt(level.damageSources().playerAttack(player), dmg);
            Vec3 away = e.position().subtract(player.position()).multiply(1.0D, 0.0D, 1.0D).normalize();
            e.push(away.x * 1.5D, 0.6D, away.z * 1.5D);
            e.hurtMarked = true;
            if (e instanceof AbstractDemonEntity d) {
                d.drainMana(100);
            }
        }
        level.sendParticles(ParticleTypes.EXPLOSION, player.getX(), player.getY() + 0.2D, player.getZ(), 8, 2.5D, 0.1D, 2.5D, 0.0D);
        level.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, player.getX(), player.getY() + 0.3D, player.getZ(), 30, 3.0D, 0.1D, 3.0D, 0.02D);
        level.playSound(null, player.blockPosition(), SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 1.2F, 0.7F);
    }
}
