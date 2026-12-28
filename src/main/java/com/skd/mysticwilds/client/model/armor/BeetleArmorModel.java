package com.skd.mysticwilds.client.model.armor;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;

public class BeetleArmorModel extends HumanoidModel<LivingEntity> {
    private final ModelPart headAnchor;
    private final ModelPart bodyAnchor;
    public final ModelPart armR;
    public final ModelPart armL;
    private final ModelPart legR;
    private final ModelPart bootR;
    private final ModelPart legL;
    private final ModelPart bootL;
    private final EquipmentSlot slot;

    public BeetleArmorModel(ModelPart root, EquipmentSlot slot) {
        super(root);
        this.slot = slot;
        this.headAnchor = this.head.getChild("head_anchor");
        this.bodyAnchor = this.body.getChild("body_anchor");
        this.armL = this.leftArm.getChild("left_arm_anchor");
        this.armR = this.rightArm.getChild("right_arm_anchor");
        this.legR = this.rightLeg.getChild("right_leg_anchor");
        this.legL = this.leftLeg.getChild("left_leg_anchor");
        this.bootR = this.rightLeg.getChild("right_boot");
        this.bootL = this.leftLeg.getChild("left_boot");

        setAllVisible(true);
        this.headAnchor.visible = slot == EquipmentSlot.HEAD;
        this.bodyAnchor.visible = slot == EquipmentSlot.CHEST;
        this.armL.visible = slot == EquipmentSlot.CHEST;
        this.armR.visible = slot == EquipmentSlot.CHEST;
        this.legR.visible = slot == EquipmentSlot.LEGS;
        this.legL.visible = slot == EquipmentSlot.LEGS;
        this.bootL.visible = slot == EquipmentSlot.FEET;
        this.bootR.visible = slot == EquipmentSlot.FEET;
        this.hat.visible = false;
    }

    @Override
    public void setupAnim(LivingEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(entity instanceof ArmorStand stand)) {
            super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            return;
        }
        this.head.xRot = ((float) Math.PI / 180F) * stand.getHeadPose().getX();
        this.head.yRot = ((float) Math.PI / 180F) * stand.getHeadPose().getY();
        this.head.zRot = ((float) Math.PI / 180F) * stand.getHeadPose().getZ();
        this.head.setPos(0.0F, 1.0F, 0.0F);
        this.body.xRot = ((float) Math.PI / 180F) * stand.getBodyPose().getX();
        this.body.yRot = ((float) Math.PI / 180F) * stand.getBodyPose().getY();
        this.body.zRot = ((float) Math.PI / 180F) * stand.getBodyPose().getZ();
        this.leftArm.xRot = ((float) Math.PI / 180F) * stand.getLeftArmPose().getX();
        this.leftArm.yRot = ((float) Math.PI / 180F) * stand.getLeftArmPose().getY();
        this.leftArm.zRot = ((float) Math.PI / 180F) * stand.getLeftArmPose().getZ();
        this.rightArm.xRot = ((float) Math.PI / 180F) * stand.getRightArmPose().getX();
        this.rightArm.yRot = ((float) Math.PI / 180F) * stand.getRightArmPose().getY();
        this.rightArm.zRot = ((float) Math.PI / 180F) * stand.getRightArmPose().getZ();
        this.leftLeg.xRot = ((float) Math.PI / 180F) * stand.getLeftLegPose().getX();
        this.leftLeg.yRot = ((float) Math.PI / 180F) * stand.getLeftLegPose().getY();
        this.leftLeg.zRot = ((float) Math.PI / 180F) * stand.getLeftLegPose().getZ();
        this.leftLeg.setPos(1.9F, 11.0F, 0.0F);
        this.rightLeg.xRot = ((float) Math.PI / 180F) * stand.getRightLegPose().getX();
        this.rightLeg.yRot = ((float) Math.PI / 180F) * stand.getRightLegPose().getY();
        this.rightLeg.zRot = ((float) Math.PI / 180F) * stand.getRightLegPose().getZ();
        this.rightLeg.setPos(-1.9F, 11.0F, 0.0F);
        this.hat.copyFrom(this.head);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        super.renderToBuffer(poseStack, buffer, packedLight, packedOverlay, color);
    }


    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        PartDefinition partdefinition = meshdefinition.getRoot();

        partdefinition.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-1.9F, 12.0F, 0.0F));
        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(1.9F, 12.0F, 0.0F));

        PartDefinition head_anchor = head.addOrReplaceChild("head_anchor", CubeListBuilder.create(), PartPose.offset(-1.5F, -6.5F, -5.0F));
        head_anchor.addOrReplaceChild("head1", CubeListBuilder.create().texOffs(0, 11).addBox(-1.0F, 7.0F, 0.0F, 5.0F, 4.0F, 1.0F), PartPose.ZERO);
        head_anchor.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(6, 11).addBox(-2.75F, 2.0F, 2.0F, 1.0F, 2.0F, 7.0F), PartPose.ZERO);
        head_anchor.addOrReplaceChild("head3", CubeListBuilder.create().texOffs(0, 30).addBox(-2.75F, 2.0F, 8.25F, 8.0F, 2.0F, 1.0F), PartPose.ZERO);
        head_anchor.addOrReplaceChild("head4", CubeListBuilder.create().texOffs(6, 11).addBox(4.75F, 2.0F, 2.0F, 1.0F, 2.0F, 7.0F), PartPose.ZERO);
        head_anchor.addOrReplaceChild("head5", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -2.0F, 0.0F, 9.0F, 9.0F, 2.0F), PartPose.ZERO);
        PartDefinition bottom_horn_piece_r1 = head_anchor.addOrReplaceChild("bottom_horn_piece_r1", CubeListBuilder.create(), PartPose.offsetAndRotation(1.5F, -5.25F, 3.25F, -0.3927F, 0.0F, 0.0F));
        bottom_horn_piece_r1.addOrReplaceChild("bottom_horn_piece_r1_1", CubeListBuilder.create().texOffs(0, 16).addBox(-1.0F, -2.75F, -1.75F, 2.0F, 7.0F, 2.0F), PartPose.ZERO);
        bottom_horn_piece_r1.addOrReplaceChild("bottom_horn_piece_r1_2", CubeListBuilder.create().texOffs(0, 25).addBox(-1.0F, -2.75F, 0.25F, 2.0F, 2.0F, 3.0F), PartPose.ZERO);

        PartDefinition body_anchor = body.addOrReplaceChild("body_anchor", CubeListBuilder.create(), PartPose.offset(-4.0F, 1.5F, -3.0F));
        body_anchor.addOrReplaceChild("body_anchor1", CubeListBuilder.create().texOffs(0, 46).addBox(-0.25F, 0.0F, 0.75F, 8.0F, 2.0F, 4.0F), PartPose.ZERO);
        body_anchor.addOrReplaceChild("body_anchor2", CubeListBuilder.create().texOffs(0, 46).addBox(0.0F, 6.0F, 0.75F, 8.0F, 2.0F, 4.0F), PartPose.ZERO);
        body_anchor.addOrReplaceChild("body_anchor3", CubeListBuilder.create().texOffs(8, 20).addBox(0.25F, -1.75F, 0.75F, 2.0F, 1.0F, 4.0F), PartPose.ZERO);
        body_anchor.addOrReplaceChild("body_anchor4", CubeListBuilder.create().texOffs(8, 20).addBox(5.75F, -1.75F, 0.75F, 2.0F, 1.0F, 4.0F), PartPose.ZERO);
        body_anchor.addOrReplaceChild("body_anchor5", CubeListBuilder.create().texOffs(0, 53).addBox(-0.5F, -1.0F, 5.0F, 9.0F, 10.0F, 1.0F), PartPose.ZERO);
        body_anchor.addOrReplaceChild("body_anchor6", CubeListBuilder.create().texOffs(0, 40).addBox(1.0F, 5.0F, 0.0F, 6.0F, 5.0F, 1.0F), PartPose.ZERO);
        body_anchor.addOrReplaceChild("body_anchor7", CubeListBuilder.create().texOffs(0, 33).addBox(-0.5F, -1.0F, -0.5F, 9.0F, 6.0F, 1.0F), PartPose.ZERO);

        PartDefinition right_arm_anchor = right_arm.addOrReplaceChild("right_arm_anchor", CubeListBuilder.create(), PartPose.offset(7.75F, -5.5F, -2.0F));
        right_arm_anchor.addOrReplaceChild("right_arm_anchor1", CubeListBuilder.create().texOffs(18, 18).addBox(-10.25F, 13.5F, -0.25F, 3.0F, 1.0F, 4.0F), PartPose.ZERO);
        right_arm_anchor.addOrReplaceChild("right_arm_anchor2", CubeListBuilder.create().texOffs(18, 18).addBox(-10.25F, 12.0F, -0.25F, 3.0F, 1.0F, 4.0F), PartPose.ZERO);
        right_arm_anchor.addOrReplaceChild("right_arm_anchor3", CubeListBuilder.create().texOffs(14, 40).addBox(-11.25F, 15.0F, -0.5F, 3.0F, 1.0F, 5.0F), PartPose.ZERO);
        right_arm_anchor.addOrReplaceChild("right_arm_anchor4", CubeListBuilder.create().texOffs(38, 0).addBox(-11.25F, 11.0F, -0.5F, 2.0F, 4.0F, 5.0F), PartPose.ZERO);
        right_arm_anchor.addOrReplaceChild("right_arm_anchor5", CubeListBuilder.create().texOffs(12, 22).addBox(-11.0F, 9.25F, 1.0F, 1.0F, 1.0F, 2.0F), PartPose.ZERO);
        right_arm_anchor.addOrReplaceChild("right_arm_anchor6", CubeListBuilder.create().texOffs(22, 0).addBox(-11.25F, 3.25F, -0.5F, 3.0F, 6.0F, 5.0F), PartPose.ZERO);
        right_arm_anchor.addOrReplaceChild("right_arm_anchor7", CubeListBuilder.create().texOffs(15, 11).addBox(-7.75F, 3.25F, 0.75F, 1.0F, 1.0F, 2.0F), PartPose.ZERO);

        PartDefinition right_bottom_horn_r1 = right_arm_anchor.addOrReplaceChild("right_bottom_horn_r1", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.25F, 3.0F, 3.5F, 0.0F, 0.0F, -0.3927F));
        right_bottom_horn_r1.addOrReplaceChild("right_bottom_horn_r1_1", CubeListBuilder.create().texOffs(22, 11).addBox(-1.0F, -2.0F, -2.0F, 1.0F, 5.0F, 2.0F), PartPose.ZERO);
        right_bottom_horn_r1.addOrReplaceChild("right_bottom_horn_r1_2", CubeListBuilder.create().texOffs(10, 27).addBox(0.0F, -2.0F, -2.0F, 2.0F, 1.0F, 2.0F), PartPose.ZERO);

        PartDefinition left_arm_anchor = left_arm.addOrReplaceChild("left_arm_anchor", CubeListBuilder.create(), PartPose.offset(-7.75F, -5.5F, -2.0F));
        left_arm_anchor.addOrReplaceChild("left_arm_anchor1", CubeListBuilder.create().texOffs(18, 18).addBox(6.5F, 13.5F, -0.25F, 3.0F, 1.0F, 4.0F), PartPose.ZERO);
        left_arm_anchor.addOrReplaceChild("left_arm_anchor2", CubeListBuilder.create().texOffs(18, 18).addBox(6.5F, 12.0F, -0.25F, 3.0F, 1.0F, 4.0F), PartPose.ZERO);
        left_arm_anchor.addOrReplaceChild("left_arm_anchor3", CubeListBuilder.create().texOffs(14, 40).addBox(8.25F, 15.0F, -0.5F, 3.0F, 1.0F, 5.0F), PartPose.ZERO);
        left_arm_anchor.addOrReplaceChild("left_arm_anchor4", CubeListBuilder.create().texOffs(38, 0).addBox(9.25F, 11.0F, -0.5F, 2.0F, 4.0F, 5.0F), PartPose.ZERO);
        left_arm_anchor.addOrReplaceChild("left_arm_anchor5", CubeListBuilder.create().texOffs(12, 22).addBox(10.0F, 9.25F, 1.0F, 1.0F, 1.0F, 2.0F), PartPose.ZERO);
        left_arm_anchor.addOrReplaceChild("left_arm_anchor6", CubeListBuilder.create().texOffs(22, 0).addBox(7.75F, 3.25F, -0.5F, 3.0F, 6.0F, 5.0F), PartPose.ZERO);
        left_arm_anchor.addOrReplaceChild("left_arm_anchor7", CubeListBuilder.create().texOffs(15, 11).addBox(6.5F, 3.25F, 0.75F, 1.0F, 1.0F, 2.0F), PartPose.ZERO);

        PartDefinition left_bottom_horn_r1 = left_arm_anchor.addOrReplaceChild("left_bottom_horn_r1", CubeListBuilder.create(), PartPose.offsetAndRotation(11.25F, 3.0F, 3.5F, 0.0F, 0.0F, 0.3927F));
        left_bottom_horn_r1.addOrReplaceChild("left_bottom_horn_r1_1", CubeListBuilder.create().texOffs(22, 11).addBox(0.0F, -2.0F, -2.0F, 1.0F, 5.0F, 2.0F), PartPose.ZERO);
        left_bottom_horn_r1.addOrReplaceChild("left_bottom_horn_r1_2", CubeListBuilder.create().texOffs(10, 27).addBox(-2.0F, -2.0F, -2.0F, 2.0F, 1.0F, 2.0F), PartPose.ZERO);

        PartDefinition right_leg_anchor = right_leg.addOrReplaceChild("right_leg_anchor", CubeListBuilder.create(), PartPose.offset(1.6284F, 6.652F, 0.0F));
        right_leg_anchor.addOrReplaceChild("right_leg_anchor1", CubeListBuilder.create().texOffs(28, 11).addBox(-4.0F, -6.402F, -2.5F, 3.0F, 4.0F, 5.0F), PartPose.ZERO);
        right_leg_anchor.addOrReplaceChild("right_leg_anchor2", CubeListBuilder.create().texOffs(19, 29).addBox(-3.9784F, 1.098F, -2.25F, 4.0F, 1.0F, 4.0F), PartPose.ZERO);
        right_leg_anchor.addOrReplaceChild("right_leg_anchor3", CubeListBuilder.create().texOffs(19, 29).addBox(-3.9784F, -0.402F, -2.25F, 4.0F, 1.0F, 4.0F), PartPose.ZERO);
        right_leg_anchor.addOrReplaceChild("right_leg_anchor4", CubeListBuilder.create().texOffs(16, 23).addBox(-1.0F, -5.152F, -2.25F, 1.0F, 2.0F, 4.0F), PartPose.ZERO);
        right_leg_anchor.addOrReplaceChild("right_leg_anchor5", CubeListBuilder.create().texOffs(39, 11).addBox(-3.4784F, -0.902F, -2.5F, 3.0F, 4.0F, 1.0F), PartPose.ZERO);

        PartDefinition right_boot = right_leg.addOrReplaceChild("right_boot", CubeListBuilder.create(), PartPose.offset(0.025F, 11.5F, -2.75F));
        right_boot.addOrReplaceChild("right_boot1", CubeListBuilder.create().texOffs(20, 57).addBox(-2.125F, -0.9F, 0.0F, 4.0F, 2.0F, 5.0F), PartPose.ZERO);
        right_boot.addOrReplaceChild("right_boot2", CubeListBuilder.create().texOffs(20, 46).addBox(-2.125F, -1.9F, 3.0F, 4.0F, 1.0F, 2.0F), PartPose.ZERO);
        PartDefinition right_boot_plate_r1 = right_boot.addOrReplaceChild("right_boot_plate_r1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.9635F, 0.0F, 0.0F));
        right_boot_plate_r1.addOrReplaceChild("right_boot_plate_r1_1", CubeListBuilder.create().texOffs(20, 34).addBox(-1.875F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F), PartPose.ZERO);

        PartDefinition left_leg_anchor = left_leg.addOrReplaceChild("left_leg_anchor", CubeListBuilder.create(), PartPose.offset(-1.6284F, 0.152F, 0.0F));
        left_leg_anchor.addOrReplaceChild("left_leg_anchor1", CubeListBuilder.create().texOffs(19, 29).addBox(0.0F, 7.598F, -2.25F, 4.0F, 1.0F, 4.0F), PartPose.ZERO);
        left_leg_anchor.addOrReplaceChild("left_leg_anchor2", CubeListBuilder.create().texOffs(19, 29).addBox(0.0F, 6.098F, -2.25F, 4.0F, 1.0F, 4.0F), PartPose.ZERO);
        left_leg_anchor.addOrReplaceChild("left_leg_anchor3", CubeListBuilder.create().texOffs(16, 23).addBox(-0.0216F, 1.348F, -2.25F, 1.0F, 2.0F, 4.0F), PartPose.ZERO);
        left_leg_anchor.addOrReplaceChild("left_leg_anchor4", CubeListBuilder.create().texOffs(39, 11).addBox(0.5F, 5.598F, -2.5F, 3.0F, 4.0F, 1.0F), PartPose.ZERO);
        left_leg_anchor.addOrReplaceChild("left_leg_anchor5", CubeListBuilder.create().texOffs(28, 11).addBox(0.9784F, 0.098F, -2.5F, 3.0F, 4.0F, 5.0F), PartPose.ZERO);

        PartDefinition left_boot = left_leg.addOrReplaceChild("left_boot", CubeListBuilder.create(), PartPose.offset(-0.025F, 11.5F, -2.75F));
        left_boot.addOrReplaceChild("left_boot1", CubeListBuilder.create().texOffs(20, 57).addBox(-1.75F, -0.9F, 0.0F, 4.0F, 2.0F, 5.0F), PartPose.ZERO);
        left_boot.addOrReplaceChild("left_boot2", CubeListBuilder.create().texOffs(20, 46).addBox(-1.75F, -1.9F, 3.0F, 4.0F, 1.0F, 2.0F), PartPose.ZERO);
        PartDefinition left_boot_plate_r1 = left_boot.addOrReplaceChild("left_boot_plate_r1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.9635F, 0.0F, 0.0F));
        left_boot_plate_r1.addOrReplaceChild("left_boot_plate_r1_1", CubeListBuilder.create().texOffs(20, 34).addBox(-1.125F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F), PartPose.ZERO);

        return LayerDefinition.create(meshdefinition, 64, 64);
    }
}
