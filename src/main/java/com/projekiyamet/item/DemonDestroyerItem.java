package com.projekiyamet.item;

import com.projekiyamet.entity.AbstractDemonEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/** Şeytan Yok Edici: ağır, yavaş pala. Mana biten şeytana ölümcül darbe vurur. */
public class DemonDestroyerItem extends SwordItem {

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

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Ağır ve yavaş. Mana çeker.").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.literal("Manası biten şeytana ekstra hasar.").withStyle(ChatFormatting.DARK_GRAY));
    }
}
