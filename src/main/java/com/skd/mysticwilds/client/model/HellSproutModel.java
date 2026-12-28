package com.skd.mysticwilds.client.model;

import com.google.common.collect.ImmutableList;
import com.skd.mysticwilds.entity.HellSproutEntity;
import net.minecraft.client.model.AgeableListModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.phys.Vec3;

public class HellSproutModel extends AgeableListModel<HellSproutEntity> {
  private final ModelPart head;
  private final ModelPart legL;
  private final ModelPart legR;
  private final ModelPart leafTop;
  private final ModelPart leafBottom;

  public HellSproutModel(ModelPart root) {
    super(true, 5.0F, 2.0F);
    this.head = root.getChild("head");
    this.legL = root.getChild("left_leg");
    this.legR = root.getChild("right_leg");
    this.leafTop = root.getChild("leaf_top");
    this.leafBottom = root.getChild("leaf_bottom");
  }

  public static LayerDefinition createBodyLayer() {
    MeshDefinition meshdefinition = new MeshDefinition();
    PartDefinition partdefinition = meshdefinition.getRoot();

    partdefinition.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-2.5F, 0F, -2.5F, 5, 5, 5).mirror(),
        PartPose.offset(0F, 11F, 0F));

    partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1F, 0F, -1F, 2, 8, 2).mirror(),
        PartPose.offset(1.5F, 16F, 0F));

    partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1F, 0F, -1F, 2, 8, 2).mirror(),
        PartPose.offset(-1.5F, 16F, 0F));

    partdefinition.addOrReplaceChild("leaf_top", CubeListBuilder.create()
            .texOffs(8, 0).addBox(-0.5F, 0F, -0.5F, 1, 2, 1).mirror(),
        PartPose.offset(0F, 9F, -1F));

    partdefinition.addOrReplaceChild("leaf_bottom", CubeListBuilder.create()
            .texOffs(0, 10).addBox(-1.5F, -0.5F, -0.5F, 3, 4, 1).mirror(),
        PartPose.offsetAndRotation(0F, 9F, -1F, 1.963495F, 0.5235988F, 0F));

    return LayerDefinition.create(meshdefinition, 32, 32);
  }

  @Override
  protected Iterable<ModelPart> headParts() {
    return ImmutableList.of();
  }

  @Override
  protected Iterable<ModelPart> bodyParts() {
    return ImmutableList.of(head, leafTop, leafBottom, legL, legR);
  }

  @Override
  public void setupAnim(HellSproutEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                        float netHeadYaw, float headPitch) {
    float speed = (float) Math.min(0.25F,
        new Vec3(entity.getDeltaMovement().x, 0, entity.getDeltaMovement().z).length() * 4.0F);
    legL.xRot = -(float) Math.toRadians(speed * 240F * (float) Math.sin(Math.toRadians(ageInTicks % 360) * 24F));
    legR.xRot = (float) Math.toRadians(speed * 240F * (float) Math.sin(Math.toRadians(ageInTicks % 360) * 24F));
  }
}
