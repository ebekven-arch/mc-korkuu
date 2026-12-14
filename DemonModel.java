package com.projekiyamet.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;

/** Şeytanların ortak iskeleti: kafa, gövde, 2 kol, 2 bacak, kuyruk. Şekli DemonModels belirler. */
public class DemonModel<T extends Mob> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private final ModelPart tail;
    private final boolean quadruped;

    public DemonModel(ModelPart root, boolean quadruped) {
        this.root = root;
        this.head = root.getChild("head");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
        this.tail = root.getChild("tail");
        this.quadruped = quadruped;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                          float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = headPitch * ((float) Math.PI / 180F);

        float swing = limbSwing * 0.6662F;
        this.rightLeg.xRot = Mth.cos(swing) * 1.3F * limbSwingAmount;
        this.leftLeg.xRot = Mth.cos(swing + (float) Math.PI) * 1.3F * limbSwingAmount;

        if (this.quadruped) {
            this.rightArm.xRot = Mth.cos(swing + (float) Math.PI) * 1.3F * limbSwingAmount;
            this.leftArm.xRot = Mth.cos(swing) * 1.3F * limbSwingAmount;
        } else if (entity.isAggressive()) {
            float sway = Mth.cos(ageInTicks * 0.25F) * 0.12F;
            this.rightArm.xRot = -1.35F + sway;
            this.leftArm.xRot = -1.35F - sway;
            this.rightArm.zRot = 0.1F;
            this.leftArm.zRot = -0.1F;
        } else {
            this.rightArm.xRot = Mth.cos(swing + (float) Math.PI) * 1.0F * limbSwingAmount;
            this.leftArm.xRot = Mth.cos(swing) * 1.0F * limbSwingAmount;
            this.rightArm.zRot = 0.05F + Mth.cos(ageInTicks * 0.09F) * 0.05F;
            this.leftArm.zRot = -0.05F - Mth.cos(ageInTicks * 0.09F) * 0.05F;
        }

        this.tail.yRot = Mth.sin(ageInTicks * 0.1F) * 0.25F + Mth.cos(swing) * 0.2F * limbSwingAmount;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
