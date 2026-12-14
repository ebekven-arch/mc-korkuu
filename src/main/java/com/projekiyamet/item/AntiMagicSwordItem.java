package com.projekiyamet.item;

import com.projekiyamet.entity.AbstractDemonEntity;
import com.projekiyamet.registry.ModEffects;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.Level;

import java.util.ArrayList;

/**
 * Anti-Büyü Kılıcı: büyüyü kesen kara kılıç.
 * Vurduğu şeytandan mana çeker; mana yüksekse fazla hasar verir. Elde tutarken işaret tutmaz.
 * Yetenek: Büyü Kesme (zararlı etkileri siler, çevredeki şeytanların manasını sökmeye başlar).
 */
public class AntiMagicSwordItem extends SkillSwordItem {

    public AntiMagicSwordItem(Tier tier, int damage, float speed, Properties props) {
        super(tier, damage, speed, props);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!attacker.level().isClientSide && target instanceof AbstractDemonEntity demon) {
            float extra = Math.min(12.0F, demon.getMana() / 15.0F);
            demon.drainMana(25);
            if (extra > 0.0F) {
                target.invulnerableTime = 0;
                target.hurt(attacker.level().damageSources().magic(), extra);
            }
            if (attacker instanceof Player player) {
                player.displayClientMessage(Component.literal("Şeytan manası: " + demon.getMana() + " / "
                        + demon.getMaxMana() + " (" + demon.getManaTierName() + ")"), true);
            }
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        if (selected && !level.isClientSide && entity instanceof LivingEntity living
                && living.hasEffect(ModEffects.DEMON_MARK.get())) {
            living.removeEffect(ModEffects.DEMON_MARK.get());
        }
        super.inventoryTick(stack, level, entity, slot, selected);
    }

    @Override protected int skillCooldown() { return 15 * 20; }
    @Override protected String skillName() { return "Büyü Kesme"; }
    @Override protected String skillDescription() { return "Zararlı etkilerini siler, yakındaki şeytanların manasını söker."; }

    @Override
    protected void activate(ServerLevel level, Player player, ItemStack stack) {
        for (MobEffectInstance inst : new ArrayList<>(player.getActiveEffects())) {
            if (inst.getEffect().getCategory() == MobEffectCategory.HARMFUL) {
                player.removeEffect(inst.getEffect());
            }
        }
        for (AbstractDemonEntity d : level.getEntitiesOfClass(AbstractDemonEntity.class,
                player.getBoundingBox().inflate(9.0D))) {
            d.drainMana(90);
            d.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 1));
            level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, d.getX(), d.getY() + 1.0D, d.getZ(), 12, 0.3D, 0.6D, 0.3D, 0.03D);
        }
        for (int i = 0; i < 24; i++) {
            double ang = i * Math.PI / 12.0D;
            level.sendParticles(ParticleTypes.END_ROD, player.getX() + Math.cos(ang) * 3.0D, player.getY() + 0.3D,
                    player.getZ() + Math.sin(ang) * 3.0D, 1, 0.0D, 0.1D, 0.0D, 0.02D);
        }
        level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_THUNDER, SoundSource.PLAYERS, 0.8F, 1.6F);
    }
}
