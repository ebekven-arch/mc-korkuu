package com.projekiyamet.item;

import com.projekiyamet.entity.AbstractDemonEntity;
import com.projekiyamet.registry.ModEffects;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Anti-Büyü Kılıcı: büyüyü kesen kara kılıç.
 * - Vurduğu şeytandan mana çeker, mana ne kadar yüksekse o kadar fazla hasar verir.
 * - Elde tutulurken Şeytan İşareti taşıyıcısını korur.
 */
public class AntiMagicSwordItem extends SwordItem {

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

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Şeytanların manasını keser.").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.literal("Elindeyken şeytan işareti tutmaz.").withStyle(ChatFormatting.DARK_GRAY));
    }
}
