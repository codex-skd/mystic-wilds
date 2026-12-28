package com.skd.mysticwilds.client.model;

import com.google.common.collect.ImmutableList;
import com.skd.mysticwilds.entity.DuckEntity;
import net.minecraft.client.model.AgeableListModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

import java.util.Collections;

public class DuckModel extends AgeableListModel<DuckEntity> {
  private final ModelPart main;
  private final ModelPart neck;
  private final ModelPart head;
  private final ModelPart tail;
  private final ModelPart legL;
  private final ModelPart legR;
  private final ModelPart wingL;
  private final ModelPart wingR;

  public DuckModel(ModelPart root) {
    this.main = root.getChild("main");
    this.neck = main.getChild("neck");
    this.head = neck.getChild("head");
    this.tail = main.getChild("tail");
    this.legL = main.getChild("leg_left");
    this.legR = main.getChild("leg_right");
    this.wingL = main.getChild("wing_left");
    this.wingR = main.getChild("wing_right");
  }

  public static LayerDefinition createBodyLayer() {
    MeshDefinition meshdefinition = new MeshDefinition();
    PartDefinition partdefinition = meshdefinition.getRoot();

    PartDefinition main = partdefinition.addOrReplaceChild("main", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0F, -2.0F, -4.0F, 6.0F, 6.0F, 6.0F)
            .texOffs(0, 12).addBox(-3.0F, -2.0F, 2.0F, 6.0F, 5.0F, 3.0F),
        PartPose.offset(0.0F, 17.0F, 0.0F));

    PartDefinition neck = main.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(23, 23).addBox(-1.5F, -5.0F, -1.5F, 3.0F, 5.0F, 3.0F),
        PartPose.offset(0.0F, 1.0F, -3.5F));

    PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(20, 8).addBox(-2.0F, -4.0F, -2.5F, 4.0F, 4.0F, 4.0F)
            .texOffs(20, 16).addBox(-1.5F, -2.0F, -4.5F, 3.0F, 2.0F, 2.0F),
        PartPose.offset(0.0F, -5.0F, 0.0F));

    PartDefinition tail = main.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(18, 0).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 2.0F, 2.0F),
        PartPose.offsetAndRotation(0.0F, -2.0F, 5.0F, 0.4363F, 0.0F, 0.0F));

    PartDefinition legL = main.addOrReplaceChild("leg_left", CubeListBuilder.create()
            .texOffs(30, 0).addBox(-3.25F, 0.0F, -3.0F, 3.0F, 3.0F, 3.0F),
        PartPose.offset(0.25F, 4.0F, 1.0F));

    PartDefinition legR = main.addOrReplaceChild("leg_right", CubeListBuilder.create()
            .texOffs(30, 0).addBox(-3.0F, 0.0F, -3.0F, 3.0F, 3.0F, 3.0F),
        PartPose.offset(3.0F, 4.0F, 1.0F));

    PartDefinition wingL = main.addOrReplaceChild("wing_left", CubeListBuilder.create()
            .texOffs(12, 14).addBox(-1.0F, 0.0F, -3.0F, 1.0F, 4.0F, 6.0F),
        PartPose.offset(-3.0F, -2.0F, 0.0F));

    PartDefinition wingR = main.addOrReplaceChild("wing_right", CubeListBuilder.create()
            .texOffs(0, 20).addBox(0.0F, 0.0F, -3.0F, 1.0F, 4.0F, 6.0F),
        PartPose.offset(3.0F, -2.0F, 0.0F));

    return LayerDefinition.create(meshdefinition, 64, 64);
  }

  @Override
  protected Iterable<ModelPart> headParts() {
    return Collections.emptyList();
  }

  @Override
  protected Iterable<ModelPart> bodyParts() {
    return ImmutableList.of(main);
  }

  @Override
  public void setupAnim(DuckEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                        float netHeadYaw, float headPitch) {
    boolean vallen = entity.hasCustomName() && entity.getCustomName() != null
        && (entity.getCustomName().getString().equals("Vallen")
        || entity.getCustomName().getString().equals("VallenFrostweavr"));

    if (entity.isInWater()) {
      this.legL.visible = false;
      this.legR.visible = false;
    } else {
      this.legL.visible = true;
      this.legR.visible = true;
    }
    this.head.xRot = headPitch * ((float) Math.PI / 180F);
    this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
    this.legL.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
    this.legR.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount;
    this.wingL.zRot = ageInTicks;
    this.wingR.zRot = -ageInTicks;

    if (vallen) {
      this.main.xRot = ((float) Math.PI / 2F);
    } else {
      this.main.xRot = 0;
    }
  }

  public void setRotationAngle(ModelPart modelRenderer, float x, float y, float z) {
    modelRenderer.xRot = x;
    modelRenderer.yRot = y;
    modelRenderer.zRot = z;
  }
}
