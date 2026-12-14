package com.projekiyamet.item;

import com.projekiyamet.entity.IDemon;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;

/** Katana: çok hızlı ve keskin. Yetenek: Iaido (ileri atılıp yoldaki herkesi keser). */
public class KatanaItem extends SkillSwordItem {

    public KatanaItem(Tier tier, int damage, float speed, Properties props) {
        super(tier, damage, speed, props);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!attacker.level().isClientSide && target instanceof IDemon) {
            target.invulnerableTime = 0;
            target.hurt(attacker.level().damageSources().magic(), 2.0F);
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override protected int skillCooldown() { return 6 * 20; }
    @Override protected String skillName() { return "Iaido"; }
    @Override protected String skillDescription() { return "İleri atılır, yoldaki herkesi tek hamlede keser."; }

    @Override
    protected void activate(ServerLevel level, Player player, ItemStack stack) {
        for (LivingEntity e : inFront(level, player, 6.0D, 1.0D)) {
            e.invulnerableTime = 0;
            e.hurt(level.damageSources().playerAttack(player), e instanceof IDemon ? 12.0F : 8.0F);
            level.sendParticles(ParticleTypes.SWEEP_ATTACK, e.getX(), e.getY() + 1.0D, e.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
        }
        dash(player, 1.9D);
        level.sendParticles(ParticleTypes.CLOUD, player.getX(), player.getY() + 0.5D, player.getZ(), 12, 0.3D, 0.3D, 0.3D, 0.05D);
        level.playSound(null, player.blockPosition(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 1.2F, 1.4F);
    }
}
