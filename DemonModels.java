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
            case "executioner_demon": return executioner_demon();
            case "watcher_demon": return watcher_demon();
            default: throw new IllegalArgumentException("Bilinmeyen sey modeli: " + id);
        }
    }

    public static LayerDefinition imp_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -7.0F, -3.5000F, 8.0F, 7.0F, 7.0F).texOffs(30, 0).addBox(-4.0F, -6.0F, -4.5000F, 8.0F, 1.0F, 1.0F).texOffs(48, 0).addBox(-2.0F, -2.0F, -4.5000F, 1.0F, 1.0F, 1.0F).texOffs(52, 0).addBox(0.0F, -2.0F, -4.5000F, 1.0F, 1.0F, 1.0F), PartPose.offset(0.0F, 12.0F, 0.0F));
        PartDefinition p_ear_r = p_head.addOrReplaceChild("ear_r", CubeListBuilder.create().texOffs(56, 0).addBox(-5.0F, -1.5000F, -0.5000F, 5.0F, 3.0F, 1.0F), PartPose.offsetAndRotation(-4.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.5000F));
        PartDefinition p_ear_l = p_head.addOrReplaceChild("ear_l", CubeListBuilder.create().texOffs(68, 0).addBox(0.0F, -1.5000F, -0.5000F, 5.0F, 3.0F, 1.0F), PartPose.offsetAndRotation(4.0F, -4.0F, 0.0F, 0.0F, 0.0F, -0.5000F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(80, 0).addBox(-0.5000F, -3.0F, -0.5000F, 1.0F, 3.0F, 1.0F), PartPose.offset(-2.5000F, -7.0F, -1.0F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(84, 0).addBox(-0.5000F, -3.0F, -0.5000F, 1.0F, 3.0F, 1.0F), PartPose.offset(2.5000F, -7.0F, -1.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(88, 0).addBox(-3.0F, -7.0F, -2.0F, 6.0F, 7.0F, 4.0F).texOffs(108, 0).addBox(-2.0F, -6.0F, -2.5000F, 4.0F, 5.0F, 1.0F), PartPose.offset(0.0F, 19.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(118, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F).texOffs(0, 14).addBox(-1.0F, 6.0F, -1.0F, 2.0F, 1.0F, 2.0F), PartPose.offset(-4.0F, 13.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(8, 14).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F).texOffs(16, 14).addBox(-1.0F, 6.0F, -1.0F, 2.0F, 1.0F, 2.0F), PartPose.offset(4.0F, 13.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(24, 14).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F), PartPose.offset(-1.5000F, 19.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(32, 14).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F), PartPose.offset(1.5000F, 19.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(40, 14).addBox(-0.5000F, -0.5000F, 0.0F, 1.0F, 1.0F, 9.0F), PartPose.offsetAndRotation(0.0F, 18.0F, 2.0F, -0.2000F, 0.0F, 0.0F));
        PartDefinition p_tail_tip = p_tail.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(60, 14).addBox(-1.5000F, -1.5000F, 0.0F, 3.0F, 3.0F, 1.0F), PartPose.offset(0.0F, 0.0F, 9.0F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition glutton_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F).texOffs(24, 0).addBox(-2.5000F, -2.0F, -3.5000F, 1.0F, 2.0F, 1.0F).texOffs(28, 0).addBox(1.5000F, -2.0F, -3.5000F, 1.0F, 2.0F, 1.0F).texOffs(32, 0).addBox(-3.0F, -5.0F, -4.0F, 6.0F, 1.0F, 1.0F).texOffs(46, 0).addBox(-2.0F, -2.0F, -4.0F, 1.0F, 1.0F, 1.0F).texOffs(50, 0).addBox(0.0F, -2.0F, -4.0F, 1.0F, 1.0F, 1.0F), PartPose.offset(0.0F, 8.0F, -1.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(54, 0).addBox(-7.0F, -11.0F, -5.0F, 14.0F, 11.0F, 10.0F).texOffs(102, 0).addBox(-5.0F, -9.0F, -6.0F, 10.0F, 8.0F, 1.0F), PartPose.offset(0.0F, 19.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 21).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F).texOffs(16, 21).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 1.0F, 4.0F), PartPose.offset(-8.5000F, 10.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 21).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F).texOffs(48, 21).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 1.0F, 4.0F), PartPose.offset(8.5000F, 10.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(64, 21).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F), PartPose.offset(-3.0F, 19.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(80, 21).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F), PartPose.offset(3.0F, 19.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(96, 21).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 5.0F), PartPose.offset(0.0F, 17.0F, 5.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition lanky_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5000F, -7.0F, -2.5000F, 5.0F, 7.0F, 5.0F).texOffs(20, 0).addBox(-2.5000F, -6.0F, -3.5000F, 5.0F, 1.0F, 1.0F).texOffs(32, 0).addBox(-2.5000F, -2.0F, -3.5000F, 1.0F, 1.0F, 1.0F).texOffs(36, 0).addBox(-0.5000F, -2.0F, -3.5000F, 1.0F, 1.0F, 1.0F).texOffs(40, 0).addBox(1.5000F, -2.0F, -3.5000F, 1.0F, 1.0F, 1.0F), PartPose.offset(0.0F, -4.0F, 0.0F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(44, 0).addBox(-0.5000F, -6.0F, -0.5000F, 1.0F, 6.0F, 1.0F), PartPose.offsetAndRotation(-1.5000F, -7.0F, 0.0F, 0.0F, 0.0F, -0.3000F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(48, 0).addBox(-0.5000F, -6.0F, -0.5000F, 1.0F, 6.0F, 1.0F), PartPose.offsetAndRotation(1.5000F, -7.0F, 0.0F, 0.0F, 0.0F, 0.3000F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(52, 0).addBox(-2.5000F, -12.0F, -1.5000F, 5.0F, 12.0F, 3.0F).texOffs(68, 0).addBox(-2.5000F, -9.0F, -2.0F, 5.0F, 1.0F, 1.0F).texOffs(80, 0).addBox(-2.5000F, -6.0F, -2.0F, 5.0F, 1.0F, 1.0F).texOffs(92, 0).addBox(-2.5000F, -3.0F, -2.0F, 5.0F, 1.0F, 1.0F), PartPose.offset(0.0F, 8.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(104, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 16.0F, 2.0F).texOffs(112, 0).addBox(-1.5000F, 16.0F, -1.5000F, 3.0F, 3.0F, 3.0F), PartPose.offset(-3.5000F, -2.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 18).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 16.0F, 2.0F).texOffs(8, 18).addBox(-1.5000F, 16.0F, -1.5000F, 3.0F, 3.0F, 3.0F), PartPose.offset(3.5000F, -2.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(20, 18).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 16.0F, 2.0F), PartPose.offset(-1.5000F, 8.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(28, 18).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 16.0F, 2.0F), PartPose.offset(1.5000F, 8.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 2.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition brute_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F).texOffs(32, 0).addBox(-3.0F, -3.0F, -5.0F, 1.0F, 3.0F, 1.0F).texOffs(36, 0).addBox(2.0F, -3.0F, -5.0F, 1.0F, 3.0F, 1.0F).texOffs(40, 0).addBox(-4.0F, -6.0F, -5.0F, 8.0F, 1.0F, 1.0F).texOffs(58, 0).addBox(-2.0F, -2.0F, -5.0F, 1.0F, 1.0F, 1.0F).texOffs(62, 0).addBox(0.0F, -2.0F, -5.0F, 1.0F, 1.0F, 1.0F), PartPose.offset(0.0F, -2.0F, -0.5000F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(66, 0).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.offsetAndRotation(-3.5000F, -7.0F, -1.0F, 0.0F, 0.0F, -0.7000F));
        PartDefinition p_horn_r_tip = p_horn_r.addOrReplaceChild("horn_r_tip", CubeListBuilder.create().texOffs(74, 0).addBox(-0.5000F, -4.0F, -0.5000F, 1.0F, 4.0F, 1.0F), PartPose.offset(0.0F, -6.0F, 0.0F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(78, 0).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.offsetAndRotation(3.5000F, -7.0F, -1.0F, 0.0F, 0.0F, 0.7000F));
        PartDefinition p_horn_l_tip = p_horn_l.addOrReplaceChild("horn_l_tip", CubeListBuilder.create().texOffs(86, 0).addBox(-0.5000F, -4.0F, -0.5000F, 1.0F, 4.0F, 1.0F), PartPose.offset(0.0F, -6.0F, 0.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-7.0F, -14.0F, -4.0F, 14.0F, 14.0F, 8.0F).texOffs(44, 16).addBox(-4.0F, -12.0F, -4.5000F, 8.0F, 8.0F, 1.0F).texOffs(62, 16).addBox(-5.0F, -16.0F, 1.0F, 10.0F, 2.0F, 3.0F), PartPose.offset(0.0F, 12.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(88, 16).addBox(-2.5000F, -2.0F, -2.5000F, 5.0F, 16.0F, 5.0F).texOffs(0, 38).addBox(-3.0F, 14.0F, -3.0F, 6.0F, 3.0F, 6.0F), PartPose.offset(-9.5000F, -1.0F, 0.0F));
        PartDefinition p_arm_spike_r = p_right_arm.addOrReplaceChild("arm_spike_r", CubeListBuilder.create().texOffs(24, 38).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 3.0F, 2.0F), PartPose.offset(0.0F, -2.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 38).addBox(-2.5000F, -2.0F, -2.5000F, 5.0F, 16.0F, 5.0F).texOffs(52, 38).addBox(-3.0F, 14.0F, -3.0F, 6.0F, 3.0F, 6.0F), PartPose.offset(9.5000F, -1.0F, 0.0F));
        PartDefinition p_arm_spike_l = p_left_arm.addOrReplaceChild("arm_spike_l", CubeListBuilder.create().texOffs(76, 38).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 3.0F, 2.0F), PartPose.offset(0.0F, -2.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(84, 38).addBox(-2.5000F, 0.0F, -2.5000F, 5.0F, 12.0F, 5.0F), PartPose.offset(-3.5000F, 12.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(104, 38).addBox(-2.5000F, 0.0F, -2.5000F, 5.0F, 12.0F, 5.0F), PartPose.offset(3.5000F, 12.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 59).addBox(-1.5000F, -1.5000F, 0.0F, 3.0F, 3.0F, 10.0F), PartPose.offset(0.0F, 10.0F, 4.0F));
        PartDefinition p_tail_tip = p_tail.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(26, 59).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F), PartPose.offset(0.0F, 0.0F, 10.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    public static LayerDefinition crawler_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -4.0F, -6.0F, 6.0F, 6.0F, 6.0F).texOffs(24, 0).addBox(-2.5000F, 2.0F, -6.0F, 5.0F, 2.0F, 5.0F).texOffs(44, 0).addBox(-2.0F, 1.0F, -6.0F, 1.0F, 2.0F, 1.0F).texOffs(48, 0).addBox(1.0F, 1.0F, -6.0F, 1.0F, 2.0F, 1.0F).texOffs(52, 0).addBox(-3.0F, -4.0F, -7.0F, 6.0F, 1.0F, 1.0F).texOffs(66, 0).addBox(-2.0F, 0.0F, -7.0F, 1.0F, 1.0F, 1.0F).texOffs(70, 0).addBox(0.0F, 0.0F, -7.0F, 1.0F, 1.0F, 1.0F), PartPose.offset(0.0F, 13.0F, -7.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(74, 0).addBox(-4.0F, -6.0F, -7.0F, 8.0F, 6.0F, 14.0F).texOffs(118, 0).addBox(-0.5000F, -8.0F, -5.0F, 1.0F, 2.0F, 2.0F).texOffs(0, 20).addBox(-0.5000F, -8.0F, -1.0F, 1.0F, 2.0F, 2.0F).texOffs(6, 20).addBox(-0.5000F, -8.0F, 3.0F, 1.0F, 2.0F, 2.0F), PartPose.offset(0.0F, 16.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(12, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F), PartPose.offset(-4.0F, 16.0F, -5.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(20, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F), PartPose.offset(4.0F, 16.0F, -5.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(28, 20).addBox(-1.5000F, -1.0F, -1.5000F, 3.0F, 9.0F, 3.0F), PartPose.offset(-4.0F, 16.0F, 5.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(40, 20).addBox(-1.5000F, -1.0F, -1.5000F, 3.0F, 9.0F, 3.0F), PartPose.offset(4.0F, 16.0F, 5.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(52, 20).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 10.0F), PartPose.offsetAndRotation(0.0F, 12.0F, 7.0F, -0.2000F, 0.0F, 0.0F));
        PartDefinition p_tail_tip = p_tail.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(76, 20).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F), PartPose.offset(0.0F, 0.0F, 10.0F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition wretch_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5000F, -6.0F, -3.5000F, 7.0F, 6.0F, 7.0F).texOffs(28, 0).addBox(-3.5000F, -5.0F, -4.5000F, 7.0F, 1.0F, 1.0F).texOffs(44, 0).addBox(-2.5000F, -2.0F, -4.5000F, 1.0F, 1.0F, 1.0F).texOffs(48, 0).addBox(-0.5000F, -2.0F, -4.5000F, 1.0F, 1.0F, 1.0F).texOffs(52, 0).addBox(1.5000F, -2.0F, -4.5000F, 1.0F, 1.0F, 1.0F), PartPose.offset(0.0F, 8.0F, -8.0F));
        PartDefinition p_ear_r = p_head.addOrReplaceChild("ear_r", CubeListBuilder.create().texOffs(56, 0).addBox(-0.5000F, -3.0F, -0.5000F, 1.0F, 3.0F, 1.0F), PartPose.offset(-3.5000F, -5.0F, 0.0F));
        PartDefinition p_ear_l = p_head.addOrReplaceChild("ear_l", CubeListBuilder.create().texOffs(60, 0).addBox(-0.5000F, -3.0F, -0.5000F, 1.0F, 3.0F, 1.0F), PartPose.offset(3.5000F, -5.0F, 0.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(64, 0).addBox(-3.5000F, -12.0F, -2.5000F, 7.0F, 12.0F, 5.0F), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.7000F, 0.0F, 0.0F));
        PartDefinition p_hump = p_body.addOrReplaceChild("hump", CubeListBuilder.create().texOffs(88, 0).addBox(-3.0F, -3.0F, 0.0F, 6.0F, 6.0F, 4.0F), PartPose.offset(0.0F, -9.0F, 2.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(108, 0).addBox(-1.5000F, 0.0F, -1.5000F, 3.0F, 12.0F, 3.0F).texOffs(0, 17).addBox(-2.0F, 12.0F, -2.0F, 4.0F, 3.0F, 4.0F), PartPose.offset(-5.0F, 9.0F, -6.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(16, 17).addBox(-1.5000F, 0.0F, -1.5000F, 3.0F, 12.0F, 3.0F).texOffs(28, 17).addBox(-2.0F, 12.0F, -2.0F, 4.0F, 3.0F, 4.0F), PartPose.offset(5.0F, 9.0F, -6.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(44, 17).addBox(-1.5000F, 0.0F, -1.5000F, 3.0F, 7.0F, 3.0F), PartPose.offset(-2.5000F, 17.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(56, 17).addBox(-1.5000F, 0.0F, -1.5000F, 3.0F, 7.0F, 3.0F), PartPose.offset(2.5000F, 17.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, 17.0F, 2.0F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition flame_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5000F, -7.0F, -3.5000F, 7.0F, 7.0F, 7.0F).texOffs(28, 0).addBox(-4.5000F, -3.0F, -1.0F, 1.0F, 2.0F, 2.0F).texOffs(34, 0).addBox(3.5000F, -3.0F, -1.0F, 1.0F, 2.0F, 2.0F).texOffs(40, 0).addBox(-3.5000F, -1.0F, -4.0F, 7.0F, 1.0F, 1.0F).texOffs(56, 0).addBox(-3.5000F, -6.0F, -4.5000F, 7.0F, 1.0F, 1.0F).texOffs(72, 0).addBox(-2.5000F, -2.0F, -4.5000F, 1.0F, 1.0F, 1.0F).texOffs(76, 0).addBox(-0.5000F, -2.0F, -4.5000F, 1.0F, 1.0F, 1.0F).texOffs(80, 0).addBox(1.5000F, -2.0F, -4.5000F, 1.0F, 1.0F, 1.0F), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(84, 0).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.offsetAndRotation(-2.5000F, -6.0F, 0.0F, 0.3500F, 0.0F, -0.5500F));
        PartDefinition p_horn_r_tip = p_horn_r.addOrReplaceChild("horn_r_tip", CubeListBuilder.create().texOffs(92, 0).addBox(-0.5000F, -4.0F, -0.5000F, 1.0F, 4.0F, 1.0F), PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.5000F, 0.0F, 0.0F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(96, 0).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.offsetAndRotation(2.5000F, -6.0F, 0.0F, 0.3500F, 0.0F, 0.5500F));
        PartDefinition p_horn_l_tip = p_horn_l.addOrReplaceChild("horn_l_tip", CubeListBuilder.create().texOffs(104, 0).addBox(-0.5000F, -4.0F, -0.5000F, 1.0F, 4.0F, 1.0F), PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.5000F, 0.0F, 0.0F));
        PartDefinition p_horn_r2 = p_head.addOrReplaceChild("horn_r2", CubeListBuilder.create().texOffs(108, 0).addBox(-0.5000F, -4.0F, -0.5000F, 1.0F, 4.0F, 1.0F), PartPose.offsetAndRotation(-3.5000F, -5.0F, 0.0F, 0.0F, 0.0F, -1.1000F));
        PartDefinition p_horn_l2 = p_head.addOrReplaceChild("horn_l2", CubeListBuilder.create().texOffs(112, 0).addBox(-0.5000F, -4.0F, -0.5000F, 1.0F, 4.0F, 1.0F), PartPose.offsetAndRotation(3.5000F, -5.0F, 0.0F, 0.0F, 0.0F, 1.1000F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 14).addBox(-5.0F, -12.0F, -3.0F, 10.0F, 12.0F, 6.0F).texOffs(32, 14).addBox(-2.5000F, -10.0F, -3.5000F, 5.0F, 6.0F, 1.0F).texOffs(44, 14).addBox(-4.5000F, -11.0F, -4.0F, 9.0F, 1.0F, 1.0F).texOffs(64, 14).addBox(-4.5000F, -8.0F, -4.0F, 9.0F, 1.0F, 1.0F).texOffs(84, 14).addBox(-4.5000F, -5.0F, -4.0F, 9.0F, 1.0F, 1.0F).texOffs(0, 32).addBox(-5.5000F, -2.0F, -3.5000F, 11.0F, 2.0F, 7.0F).texOffs(36, 32).addBox(-3.0F, 0.0F, -3.5000F, 6.0F, 5.0F, 1.0F).texOffs(50, 32).addBox(-1.0F, -14.0F, 1.5000F, 2.0F, 3.0F, 2.0F).texOffs(58, 32).addBox(-1.0F, -10.0F, 2.5000F, 2.0F, 3.0F, 2.0F).texOffs(66, 32).addBox(-1.0F, -6.0F, 2.5000F, 2.0F, 3.0F, 2.0F), PartPose.offset(0.0F, 12.0F, 0.0F));
        PartDefinition p_wing_r = p_body.addOrReplaceChild("wing_r", CubeListBuilder.create().texOffs(74, 32).addBox(-14.0F, -1.0F, 0.0F, 14.0F, 1.0F, 1.0F).texOffs(0, 41).addBox(-13.0F, 0.0F, 0.0F, 13.0F, 9.0F, 1.0F).texOffs(28, 41).addBox(-13.0F, 9.0F, 0.0F, 13.0F, 1.0F, 1.0F).texOffs(56, 41).addBox(-9.0F, 0.0F, 0.0F, 1.0F, 9.0F, 1.0F).texOffs(60, 41).addBox(-5.0F, 0.0F, 0.0F, 1.0F, 9.0F, 1.0F), PartPose.offsetAndRotation(-3.0F, -10.0F, 3.0F, 0.1500F, 0.7000F, 0.2500F));
        PartDefinition p_wing_l = p_body.addOrReplaceChild("wing_l", CubeListBuilder.create().texOffs(64, 41).addBox(0.0F, -1.0F, 0.0F, 14.0F, 1.0F, 1.0F).texOffs(94, 41).addBox(0.0F, 0.0F, 0.0F, 13.0F, 9.0F, 1.0F).texOffs(0, 51).addBox(0.0F, 9.0F, 0.0F, 13.0F, 1.0F, 1.0F).texOffs(28, 51).addBox(8.0F, 0.0F, 0.0F, 1.0F, 9.0F, 1.0F).texOffs(32, 51).addBox(4.0F, 0.0F, 0.0F, 1.0F, 9.0F, 1.0F), PartPose.offsetAndRotation(3.0F, -10.0F, 3.0F, 0.1500F, -0.7000F, -0.2500F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(36, 51).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 13.0F, 4.0F).texOffs(52, 51).addBox(-3.0F, -2.0F, -3.0F, 6.0F, 3.0F, 6.0F).texOffs(76, 51).addBox(-2.0F, 12.0F, -2.0F, 4.0F, 3.0F, 4.0F).texOffs(92, 51).addBox(-2.0F, 15.0F, -2.0F, 1.0F, 3.0F, 1.0F).texOffs(96, 51).addBox(-0.5000F, 15.0F, -2.0F, 1.0F, 3.0F, 1.0F).texOffs(100, 51).addBox(1.0F, 15.0F, -2.0F, 1.0F, 3.0F, 1.0F).texOffs(104, 51).addBox(-3.0F, 3.0F, -0.5000F, 1.0F, 5.0F, 1.0F), PartPose.offset(-7.0F, 2.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(108, 51).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 13.0F, 4.0F).texOffs(0, 68).addBox(-3.0F, -2.0F, -3.0F, 6.0F, 3.0F, 6.0F).texOffs(24, 68).addBox(-2.0F, 12.0F, -2.0F, 4.0F, 3.0F, 4.0F).texOffs(40, 68).addBox(-2.0F, 15.0F, -2.0F, 1.0F, 3.0F, 1.0F).texOffs(44, 68).addBox(-0.5000F, 15.0F, -2.0F, 1.0F, 3.0F, 1.0F).texOffs(48, 68).addBox(1.0F, 15.0F, -2.0F, 1.0F, 3.0F, 1.0F).texOffs(52, 68).addBox(2.0F, 3.0F, -0.5000F, 1.0F, 5.0F, 1.0F), PartPose.offset(7.0F, 2.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(56, 68).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F).texOffs(72, 68).addBox(-2.5000F, 10.0F, -3.5000F, 5.0F, 2.0F, 6.0F), PartPose.offset(-3.0F, 12.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(94, 68).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F).texOffs(0, 84).addBox(-2.5000F, 10.0F, -3.5000F, 5.0F, 2.0F, 6.0F), PartPose.offset(3.0F, 12.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(22, 84).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 10.0F), PartPose.offset(0.0F, 10.0F, 3.0F));
        PartDefinition p_tail_tip = p_tail.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(46, 84).addBox(-1.5000F, -1.5000F, 0.0F, 3.0F, 3.0F, 3.0F).texOffs(58, 84).addBox(-0.5000F, -2.5000F, 1.0F, 1.0F, 1.0F, 3.0F), PartPose.offset(0.0F, 0.0F, 10.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    public static LayerDefinition shadow_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5000F, -8.0F, -3.5000F, 7.0F, 8.0F, 7.0F).texOffs(28, 0).addBox(-4.0F, -9.0F, -4.0F, 8.0F, 3.0F, 8.0F).texOffs(60, 0).addBox(-4.5000F, -8.0F, -3.5000F, 1.0F, 9.0F, 7.0F).texOffs(76, 0).addBox(3.5000F, -8.0F, -3.5000F, 1.0F, 9.0F, 7.0F).texOffs(92, 0).addBox(-3.5000F, -9.0F, 3.5000F, 7.0F, 10.0F, 1.0F).texOffs(108, 0).addBox(-3.5000F, -6.0F, -4.5000F, 7.0F, 1.0F, 1.0F).texOffs(124, 0).addBox(-3.5000F, -2.0F, -4.5000F, 1.0F, 1.0F, 1.0F).texOffs(0, 16).addBox(-1.5000F, -2.0F, -4.5000F, 1.0F, 1.0F, 1.0F).texOffs(4, 16).addBox(0.5000F, -2.0F, -4.5000F, 1.0F, 1.0F, 1.0F).texOffs(8, 16).addBox(2.5000F, -2.0F, -4.5000F, 1.0F, 1.0F, 1.0F), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(12, 16).addBox(-0.5000F, -7.0F, -0.5000F, 1.0F, 7.0F, 1.0F), PartPose.offsetAndRotation(-2.5000F, -9.0F, 0.0F, 0.0F, 0.0F, -0.4500F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(16, 16).addBox(-0.5000F, -7.0F, -0.5000F, 1.0F, 7.0F, 1.0F), PartPose.offsetAndRotation(2.5000F, -9.0F, 0.0F, 0.0F, 0.0F, 0.4500F));
        PartDefinition p_hood_spike = p_head.addOrReplaceChild("hood_spike", CubeListBuilder.create().texOffs(20, 16).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F), PartPose.offsetAndRotation(0.0F, -9.0F, 1.0F, 0.5000F, 0.0F, 0.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(28, 16).addBox(-4.0F, -18.0F, -2.5000F, 8.0F, 18.0F, 5.0F).texOffs(54, 16).addBox(-5.5000F, 0.0F, -3.5000F, 11.0F, 2.0F, 7.0F).texOffs(90, 16).addBox(-5.0F, 2.0F, -3.0F, 3.0F, 6.0F, 1.0F).texOffs(98, 16).addBox(-1.5000F, 2.0F, -3.0F, 3.0F, 4.0F, 1.0F).texOffs(106, 16).addBox(2.0F, 2.0F, -3.0F, 3.0F, 7.0F, 1.0F).texOffs(114, 16).addBox(-5.0F, 2.0F, 2.0F, 3.0F, 5.0F, 1.0F).texOffs(0, 39).addBox(-1.5000F, 2.0F, 2.0F, 3.0F, 7.0F, 1.0F).texOffs(8, 39).addBox(2.0F, 2.0F, 2.0F, 3.0F, 4.0F, 1.0F).texOffs(16, 39).addBox(-1.0F, -16.0F, -3.0F, 2.0F, 14.0F, 1.0F).texOffs(22, 39).addBox(-4.5000F, -17.0F, -3.0F, 9.0F, 2.0F, 6.0F), PartPose.offset(0.0F, 18.0F, 0.0F));
        PartDefinition p_arm2_r = p_body.addOrReplaceChild("arm2_r", CubeListBuilder.create().texOffs(52, 39).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F).texOffs(60, 39).addBox(-1.0F, 10.0F, -1.0F, 1.0F, 4.0F, 1.0F).texOffs(64, 39).addBox(0.0F, 10.0F, -1.0F, 1.0F, 4.0F, 1.0F), PartPose.offsetAndRotation(-4.0F, -12.0F, -1.0F, 1.0F, 0.0F, 0.1500F));
        PartDefinition p_arm2_l = p_body.addOrReplaceChild("arm2_l", CubeListBuilder.create().texOffs(68, 39).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F).texOffs(76, 39).addBox(-1.0F, 10.0F, -1.0F, 1.0F, 4.0F, 1.0F).texOffs(80, 39).addBox(0.0F, 10.0F, -1.0F, 1.0F, 4.0F, 1.0F), PartPose.offsetAndRotation(4.0F, -12.0F, -1.0F, 1.0F, 0.0F, -0.1500F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(84, 39).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 18.0F, 2.0F).texOffs(92, 39).addBox(-1.5000F, 18.0F, -1.5000F, 1.0F, 5.0F, 1.0F).texOffs(96, 39).addBox(-0.5000F, 18.0F, -1.5000F, 1.0F, 5.0F, 1.0F).texOffs(100, 39).addBox(0.5000F, 18.0F, -1.5000F, 1.0F, 5.0F, 1.0F), PartPose.offset(-5.0F, 1.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(104, 39).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 18.0F, 2.0F).texOffs(112, 39).addBox(-1.5000F, 18.0F, -1.5000F, 1.0F, 5.0F, 1.0F).texOffs(116, 39).addBox(-0.5000F, 18.0F, -1.5000F, 1.0F, 5.0F, 1.0F).texOffs(120, 39).addBox(0.5000F, 18.0F, -1.5000F, 1.0F, 5.0F, 1.0F), PartPose.offset(5.0F, 1.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 59).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.offset(-1.5000F, 18.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(8, 59).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.offset(1.5000F, 18.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(16, 59).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 8.0F, 3.0F), PartPose.offsetAndRotation(0.0F, 16.0F, 3.0F, 0.3000F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    public static LayerDefinition executioner_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F).texOffs(32, 0).addBox(-4.5000F, -3.0F, -4.5000F, 9.0F, 1.0F, 9.0F).texOffs(68, 0).addBox(-3.0F, -2.0F, -5.0F, 1.0F, 1.0F, 1.0F).texOffs(72, 0).addBox(-1.0F, -2.0F, -5.0F, 1.0F, 1.0F, 1.0F).texOffs(76, 0).addBox(1.0F, -2.0F, -5.0F, 1.0F, 1.0F, 1.0F), PartPose.offset(0.0F, -4.0F, -1.0F));
        PartDefinition p_sack_top = p_head.addOrReplaceChild("sack_top", CubeListBuilder.create().texOffs(80, 0).addBox(-1.5000F, -3.0F, -1.5000F, 3.0F, 3.0F, 3.0F), PartPose.offset(0.0F, -8.0F, 0.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-7.0F, -16.0F, -4.0F, 14.0F, 16.0F, 8.0F).texOffs(44, 16).addBox(-7.5000F, -3.0F, -4.5000F, 15.0F, 3.0F, 9.0F).texOffs(92, 16).addBox(-1.5000F, -3.0F, -5.0F, 3.0F, 3.0F, 1.0F).texOffs(100, 16).addBox(-9.5000F, -17.0F, -4.5000F, 5.0F, 3.0F, 9.0F).texOffs(0, 40).addBox(4.5000F, -17.0F, -4.5000F, 5.0F, 3.0F, 9.0F).texOffs(28, 40).addBox(-8.5000F, -21.0F, -1.0F, 2.0F, 4.0F, 2.0F).texOffs(36, 40).addBox(6.5000F, -21.0F, -1.0F, 2.0F, 4.0F, 2.0F).texOffs(44, 40).addBox(-6.5000F, -14.0F, 3.5000F, 13.0F, 12.0F, 1.0F), PartPose.offset(0.0F, 12.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(72, 40).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 16.0F, 6.0F).texOffs(96, 40).addBox(-3.0F, 15.0F, -3.0F, 6.0F, 3.0F, 6.0F).texOffs(120, 40).addBox(-1.0F, 17.0F, -1.0F, 2.0F, 4.0F, 2.0F).texOffs(0, 62).addBox(-1.0F, 19.0F, -4.0F, 2.0F, 8.0F, 8.0F).texOffs(20, 62).addBox(-0.5000F, 19.0F, -4.6000F, 1.0F, 8.0F, 1.0F).texOffs(24, 62).addBox(-1.0F, 19.0F, 3.3000F, 2.0F, 8.0F, 1.0F), PartPose.offset(-10.0F, -3.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(30, 62).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 16.0F, 6.0F).texOffs(54, 62).addBox(-3.0F, 15.0F, -3.0F, 6.0F, 3.0F, 6.0F).texOffs(78, 62).addBox(-3.5000F, 3.0F, -3.5000F, 7.0F, 1.0F, 7.0F).texOffs(0, 84).addBox(-3.5000F, 7.0F, -3.5000F, 7.0F, 1.0F, 7.0F).texOffs(28, 84).addBox(-3.5000F, 11.0F, -3.5000F, 7.0F, 1.0F, 7.0F), PartPose.offset(10.0F, -3.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(56, 84).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 12.0F, 6.0F).texOffs(80, 84).addBox(-3.5000F, 9.0F, -4.0F, 7.0F, 3.0F, 8.0F), PartPose.offset(-4.0F, 12.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 102).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 12.0F, 6.0F).texOffs(24, 102).addBox(-3.5000F, 9.0F, -4.0F, 7.0F, 3.0F, 8.0F), PartPose.offset(4.0F, 12.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, 10.0F, 4.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    public static LayerDefinition watcher_demon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -10.0F, -3.0F, 6.0F, 10.0F, 6.0F).texOffs(24, 0).addBox(-2.0F, -12.0F, -2.0F, 4.0F, 2.0F, 4.0F).texOffs(40, 0).addBox(-3.0F, -9.0F, -4.0F, 6.0F, 1.0F, 1.0F).texOffs(54, 0).addBox(-3.0F, -2.0F, -4.0F, 1.0F, 1.0F, 1.0F).texOffs(58, 0).addBox(-1.0F, -2.0F, -4.0F, 1.0F, 1.0F, 1.0F).texOffs(62, 0).addBox(1.0F, -2.0F, -4.0F, 1.0F, 1.0F, 1.0F), PartPose.offset(0.0F, -8.0F, 0.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(66, 0).addBox(-2.5000F, -14.0F, -1.5000F, 5.0F, 14.0F, 3.0F).texOffs(82, 0).addBox(-2.5000F, -12.0F, -2.0F, 5.0F, 1.0F, 1.0F).texOffs(94, 0).addBox(-2.5000F, -9.0F, -2.0F, 5.0F, 1.0F, 1.0F).texOffs(106, 0).addBox(-2.5000F, -6.0F, -2.0F, 5.0F, 1.0F, 1.0F).texOffs(0, 17).addBox(-2.5000F, -3.0F, -2.0F, 5.0F, 1.0F, 1.0F), PartPose.offset(0.0F, 6.0F, 0.0F));
        PartDefinition p_right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(12, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 22.0F, 2.0F).texOffs(20, 17).addBox(-1.5000F, 22.0F, -1.5000F, 1.0F, 7.0F, 1.0F).texOffs(24, 17).addBox(-0.5000F, 22.0F, -1.5000F, 1.0F, 8.0F, 1.0F).texOffs(28, 17).addBox(0.5000F, 22.0F, -1.5000F, 1.0F, 7.0F, 1.0F), PartPose.offset(-3.5000F, -6.0F, 0.0F));
        PartDefinition p_left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 22.0F, 2.0F).texOffs(40, 17).addBox(-1.5000F, 22.0F, -1.5000F, 1.0F, 7.0F, 1.0F).texOffs(44, 17).addBox(-0.5000F, 22.0F, -1.5000F, 1.0F, 8.0F, 1.0F).texOffs(48, 17).addBox(0.5000F, 22.0F, -1.5000F, 1.0F, 7.0F, 1.0F), PartPose.offset(3.5000F, -6.0F, 0.0F));
        PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(52, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 18.0F, 2.0F), PartPose.offset(-1.5000F, 6.0F, 0.0F));
        PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(60, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 18.0F, 2.0F), PartPose.offset(1.5000F, 6.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 2.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }
}
