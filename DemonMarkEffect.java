package com.projekiyamet.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/** Şeytan İşareti: işaretlenen oyuncu yavaşlar, şeytanlar onu daha kolay bulur. */
public class DemonMarkEffect extends MobEffect {
    public DemonMarkEffect() {
        super(MobEffectCategory.HARMFUL, 0x8B0000);
        this.addAttributeModifier(Attributes.MOVEMENT_SPEED,
                "5B7D3C1E-2A44-4F0B-9C11-6E2D8A9F0B13",
                -0.08D, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }
}
