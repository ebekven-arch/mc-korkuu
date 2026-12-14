package com.projekiyamet.block;

import com.projekiyamet.item.CrossItem;
import com.projekiyamet.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** Mühür Sunağı: dolu bir Hapis Haçı ile sağ tıklanınca şeytanı kalıcı yok eder, Şeytan Özü verir. */
public class SealAltarBlock extends Block {

    public SealAltarBlock(Properties props) {
        super(props);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        ItemStack stack = player.getItemInHand(hand);
        boolean full = stack.getItem() instanceof CrossItem
                && stack.hasTag() && stack.getTag().contains("Imprisoned");

        if (!level.isClientSide && level instanceof ServerLevel sl) {
            if (!full) {
                player.displayClientMessage(
                        Component.literal("Mühür Sunağı: içinde şeytan olan bir Hapis Haçı gerekiyor."), true);
            } else {
                int storedMana = stack.getTag().contains(CrossItem.IMPRISONED_MANA)
                        ? stack.getTag().getInt(CrossItem.IMPRISONED_MANA) : 40;
                stack.getTag().remove("Imprisoned");
                stack.getTag().remove(CrossItem.IMPRISONED_MANA);
                if (stack.getTag().isEmpty()) {
                    stack.setTag(null);
                }
                int amount = Math.max(1, Math.min(8, storedMana / 60));
                Block.popResource(level, pos.above(), new ItemStack(ModItems.DEMON_ESSENCE.get(), amount));
                sl.sendParticles(ParticleTypes.SOUL_FIRE_FLAME,
                        pos.getX() + 0.5D, pos.getY() + 1.2D, pos.getZ() + 0.5D, 40, 0.3D, 0.5D, 0.3D, 0.05D);
                sl.playSound(null, pos, SoundEvents.WITHER_DEATH, SoundSource.BLOCKS, 0.7F, 0.6F);
                player.displayClientMessage(
                        Component.literal("Şeytan mühürlendi ve yok oldu. Geriye sadece özü kaldı."), true);
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
