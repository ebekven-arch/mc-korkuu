package com.projekiyamet.item;

import com.projekiyamet.entity.IDemon;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

/** Gümüş Kılıç: şeytanlara ekstra hasar verir. */
public class SilverSwordItem extends SwordItem {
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
}
