package com.projekiyamet.item;

import com.projekiyamet.entity.IDemon;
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

/** Katana: çok hızlı, keskin. Şeytanlara ekstra kesik atar. */
public class KatanaItem extends SwordItem {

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

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Hızlı ve keskin.").withStyle(ChatFormatting.GRAY));
    }
}
