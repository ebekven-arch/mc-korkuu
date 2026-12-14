package com.projekiyamet.item;

import com.projekiyamet.entity.AbstractDemonEntity;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.EvokerFangs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.phys.Vec3;

/** Barınak Kılıcı: içinde bir şeyin yaşadığı ince kara kılıç. Yetenek: Diş Dizisi (ileriye hayalet dişler). */
public class DwellerSwordItem extends SkillSwordItem {

    public DwellerSwordItem(Tier tier, int damage, float speed, Properties props) {
        super(tier, damage, speed, props);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!attacker.level().isClientSide) {
            if (target instanceof AbstractDemonEntity d) {
                d.drainMana(15);
            }
            if (attacker.getRandom().nextFloat() < 0.15F) {
                target.invulnerableTime = 0;
                target.hurt(attacker.level().damageSources().magic(), 5.0F);
                if (attacker.level() instanceof ServerLevel sl) {
                    sl.sendParticles(ParticleTypes.SOUL, target.getX(), target.getY() + 1.0D, target.getZ(), 8, 0.3D, 0.5D, 0.3D, 0.03D);
                }
            }
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override protected int skillCooldown() { return 9 * 20; }
    @Override protected String skillName() { return "Diş Dizisi"; }
    @Override protected String skillDescription() { return "Önündeki yere ardı ardına hayalet dişler çıkarır."; }

    @Override
    protected void activate(ServerLevel level, Player player, ItemStack stack) {
        Vec3 dir = player.getLookAngle().multiply(1.0D, 0.0D, 1.0D).normalize();
        float yaw = (float) Math.atan2(dir.z, dir.x);
        for (int i = 1; i <= 9; i++) {
            double x = player.getX() + dir.x * i * 1.6D;
            double z = player.getZ() + dir.z * i * 1.6D;
            level.addFreshEntity(new EvokerFangs(level, x, player.getY(), z, yaw, i * 2, player));
        }
        level.playSound(null, player.blockPosition(), SoundEvents.EVOKER_PREPARE_ATTACK, SoundSource.PLAYERS, 1.2F, 0.8F);
    }
}
