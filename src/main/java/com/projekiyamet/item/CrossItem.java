package com.projekiyamet.item;

import com.projekiyamet.entity.IDemon;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Haç. Seviye 1: Basit Haç (püskürtür), Seviye 2: Kutsal Haç (yok eder / hasar verir),
 * Seviye 3: Hapis Haçı (zayıflamış şeytanı içine hapseder).
 */
public class CrossItem extends Item {
    private static final String IMPRISONED = "Imprisoned";
    private final int crossLevel;

    public CrossItem(int crossLevel, Properties props) {
        super(props);
        this.crossLevel = crossLevel;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide && level instanceof ServerLevel sl) {
            Vec3 look = player.getLookAngle();
            List<LivingEntity> targets = sl.getEntitiesOfClass(LivingEntity.class,
                    player.getBoundingBox().inflate(10.0D),
                    e -> e instanceof IDemon && e.isAlive() && player.hasLineOfSight(e)
                            && e.position().subtract(player.position()).normalize().dot(look) > 0.5D);

            if (targets.isEmpty()) {
                player.displayClientMessage(Component.literal("Haç hiçbir şeye tepki vermedi..."), true);
                player.getCooldowns().addCooldown(this, 20);
                return InteractionResultHolder.sidedSuccess(stack, false);
            }

            boolean used = false;
            for (LivingEntity target : targets) {
                if (applyEffect(sl, player, stack, target)) {
                    used = true;
                }
                if (crossLevel == 3 && stack.getOrCreateTag().contains(IMPRISONED)) {
                    break; // tek şeytan hapsedilir
                }
            }

            sl.playSound(null, player.blockPosition(), SoundEvents.BEACON_ACTIVATE,
                    SoundSource.PLAYERS, 1.0F, 0.8F + crossLevel * 0.2F);

            if (used) {
                stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
            }
            player.getCooldowns().addCooldown(this, crossLevel == 2 ? 200 : crossLevel == 3 ? 100 : 60);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    private boolean applyEffect(ServerLevel sl, Player player, ItemStack stack, LivingEntity target) {
        IDemon demon = (IDemon) target;
        int rank = demon.getRank();
        sl.sendParticles(ParticleTypes.END_ROD, target.getX(), target.getY() + 1.0D, target.getZ(),
                15, 0.3D, 0.5D, 0.3D, 0.05D);

        switch (crossLevel) {
            case 1 -> {
                if (rank >= 2) {
                    player.displayClientMessage(Component.literal("Bu şeytan için Basit Haç yetmiyor!"), true);
                    return false;
                }
                Vec3 push = target.position().subtract(player.position()).normalize().scale(1.4D);
                target.push(push.x, 0.4D, push.z);
                target.hurtMarked = true;
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 2));
                return true;
            }
            case 2 -> {
                float dmg = rank == 1 ? 1000.0F : rank == 2 ? 12.0F : 6.0F;
                target.invulnerableTime = 0;
                target.hurt(sl.damageSources().magic(), dmg);
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 1));
                return true;
            }
            default -> {
                CompoundTag tag = stack.getOrCreateTag();
                if (tag.contains(IMPRISONED)) {
                    player.displayClientMessage(Component.literal("Haç zaten dolu!"), true);
                    return false;
                }
                float limit = rank >= 3 ? 0.25F : 0.30F;
                if (target.getHealth() > target.getMaxHealth() * limit) {
                    player.displayClientMessage(
                            Component.literal("Şeytan hâlâ çok güçlü, önce onu zayıflat!"), true);
                    target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1));
                    return false;
                }
                tag.putString(IMPRISONED, ForgeRegistries.ENTITY_TYPES.getKey(target.getType()).toString());
                sl.sendParticles(ParticleTypes.SOUL, target.getX(), target.getY() + 1.0D, target.getZ(),
                        30, 0.3D, 0.6D, 0.3D, 0.08D);
                target.discard();
                player.displayClientMessage(Component.literal("Şeytan haça hapsedildi!"), true);
                return true;
            }
        }
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return stack.hasTag() && stack.getTag().contains(IMPRISONED);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        switch (crossLevel) {
            case 1 -> tooltip.add(Component.literal("Alt şeytanları geri püskürtür.").withStyle(ChatFormatting.GRAY));
            case 2 -> tooltip.add(Component.literal("Alt şeytanları yok eder, güçlülere hasar verir.").withStyle(ChatFormatting.GRAY));
            default -> {
                tooltip.add(Component.literal("Zayıflamış bir şeytanı içine hapseder.").withStyle(ChatFormatting.GRAY));
                if (stack.hasTag() && stack.getTag().contains(IMPRISONED)) {
                    String id = stack.getTag().getString(IMPRISONED);
                    Component name = EntityType.byString(id)
                            .map(t -> (Component) Component.translatable(t.getDescriptionId()))
                            .orElse(Component.literal(id));
                    tooltip.add(Component.literal("İçinde: ").withStyle(ChatFormatting.DARK_PURPLE).append(name));
                } else {
                    tooltip.add(Component.literal("Boş").withStyle(ChatFormatting.DARK_GRAY));
                }
            }
        }
    }
}
