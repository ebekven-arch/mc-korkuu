package com.projekiyamet.item;

import com.projekiyamet.entity.AbstractDemonEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/** Mana Merceği: baktığın şeytanın manasını, canını ve seviyesini gösterir. */
public class ManaLensItem extends Item {

    public ManaLensItem(Properties props) {
        super(props);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            Vec3 look = player.getLookAngle();
            Vec3 eye = player.getEyePosition();
            AbstractDemonEntity best = null;
            double bestDot = 0.96D;
            AABB box = player.getBoundingBox().expandTowards(look.scale(32.0D)).inflate(2.0D);
            for (AbstractDemonEntity d : level.getEntitiesOfClass(AbstractDemonEntity.class, box)) {
                Vec3 to = d.getEyePosition().subtract(eye).normalize();
                double dot = look.dot(to);
                if (dot > bestDot && player.hasLineOfSight(d)) {
                    bestDot = dot;
                    best = d;
                }
            }
            if (best == null) {
                player.displayClientMessage(Component.literal("Merceğin içinden hiçbir şey görünmüyor..."), true);
            } else {
                best.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 0, false, false));
                player.displayClientMessage(Component.literal(best.getDisplayName().getString()
                        + "  |  Mana: " + best.getMana() + "/" + best.getMaxMana() + " (" + best.getManaTierName() + ")"
                        + "  |  Can: " + (int) best.getHealth() + "/" + (int) best.getMaxHealth()), true);
            }
            player.getCooldowns().addCooldown(this, 20);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Sağ tık: baktığın şeytanın manasını gösterir.").withStyle(ChatFormatting.GRAY));
    }
}
