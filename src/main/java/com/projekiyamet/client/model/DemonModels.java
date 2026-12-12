package com.projekiyamet.client.model;

import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.PartPose;

/** OTOMATİK ÜRETİLDİ: şeytan gövde modelleri (dokularla birebir uyumlu). */
public class DemonModels {

    public static LayerDefinition create(String id) {
        switch (id) {
            case "imp_demon": return imp_demon();
            case "glutton_demon": return glutton_demon();
            case "lanky_demon": return lanky_demon();
            case "brute_demon": return brute_demon();
            case "crawler_demon": return crawler_demon();
            case "wretch_demon": return wretch_demon();
            case "flame_demon": return flame_demon();
            case "shadow_demon": return shadow_demon();
            default: throw new IllegalArgumentException("Bilinmeyen sey modeli: " + id);
        }
    }

    public static LayerDefinition imp_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -7.0F, -3.5000F, 8.0F, 7.0F, 7.0F), PartPose.offset(0.0F, 12.0F, 0.0F));
        PartDefinition p_ear_r = p_head.addOrReplaceChild("ear_r", CubeListBuilder.create().texOffs(30, 0).addBox(-5.0F, -1.5000F, -0.5000F, 5.0F, 3.0F, 1.0F), PartPose.offsetAndRotation(-4.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.5000F));
        PartDefinition p_ear_l = p_head.addOrReplaceChild("ear_l", CubeListBuilder.create().texOffs(42, 0).addBox(0.0F, -1.5000F, -0.5000F, 5.0F, 3.0F, 1.0F), PartPose.offsetAndRotation(4.0F, -4.0F, 0.0F, 0.0F, 0.0F, -0.5000F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(54, 0).addBox(-0.5000F, -3.0F, -0.5000F, 1.0F, 3.0F, 1.0F), PartPose.offset(-2.5000F, -7.0F, -1.0F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(58, 0).addBox(-0.5000F, -3.0F, -0.5000F, 1.0F, 3.0F, 1.0F), PartPose.offset(2.5000F, -7.0F, -1.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(62, 0).addBox(-3.0F, -7.0F, -2.0F, 6.0F, 7.0F, 4.0F).texOffs(82, 0).addBox(-2.0F, -6.0F, -2.5000F, 4.0F, 5.0F, 1.0F), PartPose.offset(0.0F, 19.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(92, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F).texOffs(100, 0).addBox(-1.0F, 6.0F, -1.0F, 2.0F, 1.0F, 2.0F), PartPose.offset(-4.0F, 13.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(108, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F).texOffs(116, 0).addBox(-1.0F, 6.0F, -1.0F, 2.0F, 1.0F, 2.0F), PartPose.offset(4.0F, 13.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 14).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F), PartPose.offset(-1.5000F, 19.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(8, 14).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F), PartPose.offset(1.5000F, 19.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(16, 14).addBox(-0.5000F, -0.5000F, 0.0F, 1.0F, 1.0F, 9.0F), PartPose.offsetAndRotation(0.0F, 18.0F, 2.0F, -0.2000F, 0.0F, 0.0F));
        PartDefinition p_tail_tip = p_tail.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(36, 14).addBox(-1.5000F, -1.5000F, 0.0F, 3.0F, 3.0F, 1.0F), PartPose.offset(0.0F, 0.0F, 9.0F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition glutton_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F).texOffs(24, 0).addBox(-2.5000F, -2.0F, -3.5000F, 1.0F, 2.0F, 1.0F).texOffs(28, 0).addBox(1.5000F, -2.0F, -3.5000F, 1.0F, 2.0F, 1.0F), PartPose.offset(0.0F, 8.0F, -1.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(32, 0).addBox(-7.0F, -11.0F, -5.0F, 14.0F, 11.0F, 10.0F).texOffs(80, 0).addBox(-5.0F, -9.0F, -6.0F, 10.0F, 8.0F, 1.0F), PartPose.offset(0.0F, 19.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(102, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F).texOffs(0, 21).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 1.0F, 4.0F), PartPose.offset(-8.5000F, 10.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(16, 21).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F).texOffs(32, 21).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 1.0F, 4.0F), PartPose.offset(8.5000F, 10.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(48, 21).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F), PartPose.offset(-3.0F, 19.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(64, 21).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F), PartPose.offset(3.0F, 19.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(80, 21).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 5.0F), PartPose.offset(0.0F, 17.0F, 5.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition lanky_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5000F, -7.0F, -2.5000F, 5.0F, 7.0F, 5.0F), PartPose.offset(0.0F, -4.0F, 0.0F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(20, 0).addBox(-0.5000F, -6.0F, -0.5000F, 1.0F, 6.0F, 1.0F), PartPose.offsetAndRotation(-1.5000F, -7.0F, 0.0F, 0.0F, 0.0F, -0.3000F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(24, 0).addBox(-0.5000F, -6.0F, -0.5000F, 1.0F, 6.0F, 1.0F), PartPose.offsetAndRotation(1.5000F, -7.0F, 0.0F, 0.0F, 0.0F, 0.3000F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(28, 0).addBox(-2.5000F, -12.0F, -1.5000F, 5.0F, 12.0F, 3.0F).texOffs(44, 0).addBox(-2.5000F, -9.0F, -2.0F, 5.0F, 1.0F, 1.0F).texOffs(56, 0).addBox(-2.5000F, -6.0F, -2.0F, 5.0F, 1.0F, 1.0F).texOffs(68, 0).addBox(-2.5000F, -3.0F, -2.0F, 5.0F, 1.0F, 1.0F), PartPose.offset(0.0F, 8.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(80, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 16.0F, 2.0F).texOffs(88, 0).addBox(-1.5000F, 16.0F, -1.5000F, 3.0F, 3.0F, 3.0F), PartPose.offset(-3.5000F, -2.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(100, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 16.0F, 2.0F).texOffs(108, 0).addBox(-1.5000F, 16.0F, -1.5000F, 3.0F, 3.0F, 3.0F), PartPose.offset(3.5000F, -2.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(120, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 16.0F, 2.0F), PartPose.offset(-1.5000F, 8.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 18).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 16.0F, 2.0F), PartPose.offset(1.5000F, 8.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 2.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition brute_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F).texOffs(32, 0).addBox(-3.0F, -3.0F, -5.0F, 1.0F, 3.0F, 1.0F).texOffs(36, 0).addBox(2.0F, -3.0F, -5.0F, 1.0F, 3.0F, 1.0F), PartPose.offset(0.0F, -2.0F, -0.5000F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(40, 0).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.offsetAndRotation(-3.5000F, -7.0F, -1.0F, 0.0F, 0.0F, -0.7000F));
        PartDefinition p_horn_r_tip = p_horn_r.addOrReplaceChild("horn_r_tip", CubeListBuilder.create().texOffs(48, 0).addBox(-0.5000F, -4.0F, -0.5000F, 1.0F, 4.0F, 1.0F), PartPose.offset(0.0F, -6.0F, 0.0F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(52, 0).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.offsetAndRotation(3.5000F, -7.0F, -1.0F, 0.0F, 0.0F, 0.7000F));
        PartDefinition p_horn_l_tip = p_horn_l.addOrReplaceChild("horn_l_tip", CubeListBuilder.create().texOffs(60, 0).addBox(-0.5000F, -4.0F, -0.5000F, 1.0F, 4.0F, 1.0F), PartPose.offset(0.0F, -6.0F, 0.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(64, 0).addBox(-7.0F, -14.0F, -4.0F, 14.0F, 14.0F, 8.0F).texOffs(108, 0).addBox(-4.0F, -12.0F, -4.5000F, 8.0F, 8.0F, 1.0F).texOffs(0, 22).addBox(-5.0F, -16.0F, 1.0F, 10.0F, 2.0F, 3.0F), PartPose.offset(0.0F, 12.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(26, 22).addBox(-2.5000F, -2.0F, -2.5000F, 5.0F, 16.0F, 5.0F).texOffs(46, 22).addBox(-3.0F, 14.0F, -3.0F, 6.0F, 3.0F, 6.0F), PartPose.offset(-9.5000F, -1.0F, 0.0F));
        PartDefinition p_arm_spike_r = p_right_arm.addOrReplaceChild("arm_spike_r", CubeListBuilder.create().texOffs(70, 22).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 3.0F, 2.0F), PartPose.offset(0.0F, -2.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(78, 22).addBox(-2.5000F, -2.0F, -2.5000F, 5.0F, 16.0F, 5.0F).texOffs(98, 22).addBox(-3.0F, 14.0F, -3.0F, 6.0F, 3.0F, 6.0F), PartPose.offset(9.5000F, -1.0F, 0.0F));
        PartDefinition p_arm_spike_l = p_left_arm.addOrReplaceChild("arm_spike_l", CubeListBuilder.create().texOffs(0, 43).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 3.0F, 2.0F), PartPose.offset(0.0F, -2.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(8, 43).addBox(-2.5000F, 0.0F, -2.5000F, 5.0F, 12.0F, 5.0F), PartPose.offset(-3.5000F, 12.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(28, 43).addBox(-2.5000F, 0.0F, -2.5000F, 5.0F, 12.0F, 5.0F), PartPose.offset(3.5000F, 12.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(48, 43).addBox(-1.5000F, -1.5000F, 0.0F, 3.0F, 3.0F, 10.0F), PartPose.offset(0.0F, 10.0F, 4.0F));
        PartDefinition p_tail_tip = p_tail.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(74, 43).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F), PartPose.offset(0.0F, 0.0F, 10.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition crawler_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -4.0F, -6.0F, 6.0F, 6.0F, 6.0F).texOffs(24, 0).addBox(-2.5000F, 2.0F, -6.0F, 5.0F, 2.0F, 5.0F).texOffs(44, 0).addBox(-2.0F, 1.0F, -6.0F, 1.0F, 2.0F, 1.0F).texOffs(48, 0).addBox(1.0F, 1.0F, -6.0F, 1.0F, 2.0F, 1.0F), PartPose.offset(0.0F, 13.0F, -7.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(52, 0).addBox(-4.0F, -6.0F, -7.0F, 8.0F, 6.0F, 14.0F).texOffs(96, 0).addBox(-0.5000F, -8.0F, -5.0F, 1.0F, 2.0F, 2.0F).texOffs(102, 0).addBox(-0.5000F, -8.0F, -1.0F, 1.0F, 2.0F, 2.0F).texOffs(108, 0).addBox(-0.5000F, -8.0F, 3.0F, 1.0F, 2.0F, 2.0F), PartPose.offset(0.0F, 16.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(114, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F), PartPose.offset(-4.0F, 16.0F, -5.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F), PartPose.offset(4.0F, 16.0F, -5.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(8, 20).addBox(-1.5000F, -1.0F, -1.5000F, 3.0F, 9.0F, 3.0F), PartPose.offset(-4.0F, 16.0F, 5.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(20, 20).addBox(-1.5000F, -1.0F, -1.5000F, 3.0F, 9.0F, 3.0F), PartPose.offset(4.0F, 16.0F, 5.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(32, 20).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 10.0F), PartPose.offsetAndRotation(0.0F, 12.0F, 7.0F, -0.2000F, 0.0F, 0.0F));
        PartDefinition p_tail_tip = p_tail.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(56, 20).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F), PartPose.offset(0.0F, 0.0F, 10.0F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition wretch_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5000F, -6.0F, -3.5000F, 7.0F, 6.0F, 7.0F), PartPose.offset(0.0F, 8.0F, -8.0F));
        PartDefinition p_ear_r = p_head.addOrReplaceChild("ear_r", CubeListBuilder.create().texOffs(28, 0).addBox(-0.5000F, -3.0F, -0.5000F, 1.0F, 3.0F, 1.0F), PartPose.offset(-3.5000F, -5.0F, 0.0F));
        PartDefinition p_ear_l = p_head.addOrReplaceChild("ear_l", CubeListBuilder.create().texOffs(32, 0).addBox(-0.5000F, -3.0F, -0.5000F, 1.0F, 3.0F, 1.0F), PartPose.offset(3.5000F, -5.0F, 0.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(36, 0).addBox(-3.5000F, -12.0F, -2.5000F, 7.0F, 12.0F, 5.0F), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.7000F, 0.0F, 0.0F));
        PartDefinition p_hump = p_body.addOrReplaceChild("hump", CubeListBuilder.create().texOffs(60, 0).addBox(-3.0F, -3.0F, 0.0F, 6.0F, 6.0F, 4.0F), PartPose.offset(0.0F, -9.0F, 2.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(80, 0).addBox(-1.5000F, 0.0F, -1.5000F, 3.0F, 12.0F, 3.0F).texOffs(92, 0).addBox(-2.0F, 12.0F, -2.0F, 4.0F, 3.0F, 4.0F), PartPose.offset(-5.0F, 9.0F, -6.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(108, 0).addBox(-1.5000F, 0.0F, -1.5000F, 3.0F, 12.0F, 3.0F).texOffs(0, 17).addBox(-2.0F, 12.0F, -2.0F, 4.0F, 3.0F, 4.0F), PartPose.offset(5.0F, 9.0F, -6.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(16, 17).addBox(-1.5000F, 0.0F, -1.5000F, 3.0F, 7.0F, 3.0F), PartPose.offset(-2.5000F, 17.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(28, 17).addBox(-1.5000F, 0.0F, -1.5000F, 3.0F, 7.0F, 3.0F), PartPose.offset(2.5000F, 17.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, 17.0F, 2.0F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition flame_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5000F, -7.0F, -3.5000F, 7.0F, 7.0F, 7.0F), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(28, 0).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F), PartPose.offsetAndRotation(-2.5000F, -6.0F, 0.0F, 0.0F, 0.0F, -0.5000F));
        PartDefinition p_horn_r_tip = p_horn_r.addOrReplaceChild("horn_r_tip", CubeListBuilder.create().texOffs(36, 0).addBox(-0.5000F, -3.0F, -0.5000F, 1.0F, 3.0F, 1.0F), PartPose.offset(0.0F, -7.0F, 0.0F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(40, 0).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F), PartPose.offsetAndRotation(2.5000F, -6.0F, 0.0F, 0.0F, 0.0F, 0.5000F));
        PartDefinition p_horn_l_tip = p_horn_l.addOrReplaceChild("horn_l_tip", CubeListBuilder.create().texOffs(48, 0).addBox(-0.5000F, -3.0F, -0.5000F, 1.0F, 3.0F, 1.0F), PartPose.offset(0.0F, -7.0F, 0.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(52, 0).addBox(-5.0F, -12.0F, -3.0F, 10.0F, 12.0F, 6.0F).texOffs(84, 0).addBox(-3.0F, -10.0F, -3.5000F, 6.0F, 4.0F, 1.0F), PartPose.offset(0.0F, 12.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(98, 0).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 13.0F, 4.0F).texOffs(0, 18).addBox(-2.0F, 12.0F, -2.0F, 4.0F, 3.0F, 4.0F), PartPose.offset(-7.0F, 2.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(16, 18).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 13.0F, 4.0F).texOffs(32, 18).addBox(-2.0F, 12.0F, -2.0F, 4.0F, 3.0F, 4.0F), PartPose.offset(7.0F, 2.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(48, 18).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F), PartPose.offset(-3.0F, 12.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(64, 18).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F), PartPose.offset(3.0F, 12.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(80, 18).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 10.0F), PartPose.offset(0.0F, 10.0F, 3.0F));
        PartDefinition p_tail_tip = p_tail.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(104, 18).addBox(-1.5000F, -1.5000F, 0.0F, 3.0F, 3.0F, 3.0F), PartPose.offset(0.0F, 0.0F, 10.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition shadow_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5000F, -8.0F, -3.5000F, 7.0F, 8.0F, 7.0F).texOffs(28, 0).addBox(-4.0F, -9.0F, -4.0F, 8.0F, 3.0F, 8.0F), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition p_hood_spike = p_head.addOrReplaceChild("hood_spike", CubeListBuilder.create().texOffs(60, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.3000F, 0.0F, 0.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(68, 0).addBox(-4.0F, -18.0F, -2.5000F, 8.0F, 18.0F, 5.0F).texOffs(0, 23).addBox(-5.5000F, 0.0F, -3.5000F, 11.0F, 4.0F, 7.0F).texOffs(36, 23).addBox(-1.0F, -16.0F, -3.0F, 2.0F, 14.0F, 1.0F), PartPose.offset(0.0F, 18.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(42, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 18.0F, 2.0F).texOffs(50, 23).addBox(-1.5000F, 18.0F, -1.5000F, 3.0F, 4.0F, 3.0F), PartPose.offset(-5.0F, 1.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(62, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 18.0F, 2.0F).texOffs(70, 23).addBox(-1.5000F, 18.0F, -1.5000F, 3.0F, 4.0F, 3.0F), PartPose.offset(5.0F, 1.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(82, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.offset(-1.5000F, 18.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(90, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.offset(1.5000F, 18.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(98, 23).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 6.0F, 3.0F), PartPose.offsetAndRotation(0.0F, 16.0F, 3.0F, 0.3000F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }
}
