package com.projekiyamet.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/** Sağ tık ile yetenek kullanılan kılıçların ortak tabanı. */
public abstract class SkillSwordItem extends SwordItem {

    protected SkillSwordItem(Tier tier, int damage, float speed, Properties props) {
        super(tier, damage, speed, props);
    }

    /** Yetenek bekleme süresi (tick). */
    protected abstract int skillCooldown();

    protected abstract String skillName();

    protected abstract String skillDescription();

    /** Sunucu tarafında çalışır. */
    protected abstract void activate(ServerLevel level, Player player, ItemStack stack);

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && level instanceof ServerLevel sl) {
            activate(sl, player, stack);
            player.getCooldowns().addCooldown(this, skillCooldown());
            stack.hurtAndBreak(2, player, p -> p.broadcastBreakEvent(hand));
            player.displayClientMessage(Component.literal("\u00a7c" + skillName()), true);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Yetenek (sağ tık): " + skillName()).withStyle(ChatFormatting.RED));
        tooltip.add(Component.literal(skillDescription()).withStyle(ChatFormatting.GRAY));
    }

    // ------------------------------------------------------------ yardımcılar

    /** Oyuncuyu baktığı yöne fırlatır. */
    protected static void dash(Player player, double speed) {
        Vec3 look = player.getLookAngle();
        player.setDeltaMovement(look.x * speed, Math.max(0.15D, look.y * speed * 0.4D), look.z * speed);
        player.hurtMarked = true;
        player.fallDistance = 0.0F;
    }

    /** Oyuncunun önündeki koridordaki canlılar (oyuncu hariç). */
    protected static List<LivingEntity> inFront(ServerLevel level, Player player, double length, double width) {
        Vec3 look = player.getLookAngle();
        AABB box = player.getBoundingBox().expandTowards(look.scale(length)).inflate(width);
        return level.getEntitiesOfClass(LivingEntity.class, box, e -> e != player && e.isAlive());
    }
}
