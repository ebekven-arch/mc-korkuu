package com.projekiyamet.item;

import com.projekiyamet.registry.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

/** Şeytan Kılıcı: vurduğunu yakar, ama bazen sahibini de işaretler. */
public class DemonSwordItem extends SwordItem {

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
}
