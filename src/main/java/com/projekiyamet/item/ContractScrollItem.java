package com.projekiyamet.item;

import com.projekiyamet.registry.ModEffects;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Sözleşme Parşömeni: güç verir ama bedel ister. Üç sözleşmeden biri rastgele gelir. */
public class ContractScrollItem extends Item {

    public ContractScrollItem(Properties props) {
        super(props);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            int deal = level.random.nextInt(3);
            switch (deal) {
                case 0 -> {
                    player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 20 * 300, 1));
                    player.addEffect(new MobEffectInstance(ModEffects.DEMON_MARK.get(), 20 * 600));
                    player.addEffect(new MobEffectInstance(MobEffects.HUNGER, 20 * 30, 1));
                    player.sendSystemMessage(Component.literal(
                            "\u00a74Güç Sözleşmesi: \u00a77Gücün arttı, ama işaretlendin ve açlık seni sarıyor."));
                }
                case 1 -> {
                    player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 300, 2));
                    player.addEffect(new MobEffectInstance(MobEffects.JUMP, 20 * 300, 1));
                    player.addEffect(new MobEffectInstance(MobEffects.WITHER, 20 * 3, 1));
                    player.addEffect(new MobEffectInstance(ModEffects.DEMON_MARK.get(), 20 * 300));
                    player.sendSystemMessage(Component.literal(
                            "\u00a74Hız Sözleşmesi: \u00a77Rüzgar gibisin, ama bedeli canından ödedin."));
                }
                default -> {
                    player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 600, 0));
                    player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 20 * 180, 0));
                    player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 20 * 10, 0));
                    player.addEffect(new MobEffectInstance(ModEffects.DEMON_MARK.get(), 20 * 600));
                    player.sendSystemMessage(Component.literal(
                            "\u00a74Gölge Sözleşmesi: \u00a77Karanlığı görüyorsun, ama karanlık da seni görüyor."));
                }
            }
            level.playSound(null, player.blockPosition(), SoundEvents.ELDER_GUARDIAN_CURSE,
                    SoundSource.PLAYERS, 0.8F, 0.7F);
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
