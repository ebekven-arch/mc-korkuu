package com.projekiyamet.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

/** Alt Şeytan: laboratuvardan sızan, hızlı ve ısrarcı küçük şeytan. */
public class LowerDemonEntity extends AbstractDemonEntity {

    public LowerDemonEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 8;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 24.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.31D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D)
                .add(Attributes.FOLLOW_RANGE, 40.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.2D);
    }

    @Override
    public void scaleForDay(long day) {
        double d = Math.min(day, 60L);
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(24.0D + d * 1.0D);
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(4.0D + d * 0.12D);
        this.setHealth(this.getMaxHealth());
    }

    @Override
    public int getRank() {
        return 1;
    }
}
