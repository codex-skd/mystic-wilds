package com.skd.mysticwilds.client.model;

import com.google.common.collect.ImmutableList;
import com.skd.mysticwilds.entity.ClamEntity;
import net.minecraft.client.model.AgeableListModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

import java.util.Collections;

public class ClamModel extends AgeableListModel<ClamEntity> {
  public ModelPart bottom;
  public ModelPart top;
  public ModelPart part22;

  public ClamModel(ModelPart root) {
    this.bottom = root.getChild("bottom");
    this.top = bottom.getChild("top");
    this.part22 = bottom.getChild("part22");
  }

  public static LayerDefinition createBodyLayer() {
    MeshDefinition meshdefinition = new MeshDefinition();
    PartDefinition partdefinition = meshdefinition.getRoot();

    PartDefinition bottom = partdefinition.addOrReplaceChild("bottom", CubeListBuilder.create()
            .texOffs(25, 16).addBox(-5.5F, -3.0F, -4.0F, 11.0F, 2.0F, 8.0F),
        PartPose.offsetAndRotation(0.0F, 20.25F, 0.0F, 3.096F, 0.0F, 0.0F));

    PartDefinition bottomSide4 = bottom.addOrReplaceChild("bottom_side4", CubeListBuilder.create()
            .texOffs(14, 21).addBox(4.5F, -0.5F, -3.0F, 1.0F, 1.0F, 6.0F),
        PartPose.offset(0.0F, -0.5F, 0.0F));

    PartDefinition bottomSide3 = bottomSide4.addOrReplaceChild("bottom_side3", CubeListBuilder.create()
            .texOffs(14, 21).addBox(-5.5F, 0.0F, -3.0F, 1.0F, 1.0F, 6.0F),
        PartPose.offset(0.0F, -0.5F, 0.0F));

    PartDefinition shape1 = bottom.addOrReplaceChild("shape1", CubeListBuilder.create()
            .texOffs(2, 20).addBox(0.0F, 0.0F, -4.0F, 1.0F, 3.0F, 9.0F),
        PartPose.offsetAndRotation(-5.4F, -3.3F, -0.6F, 0.0559F, -0.0908F, 0.0017F));

    PartDefinition shape1_1 = bottom.addOrReplaceChild("shape1_1", CubeListBuilder.create()
            .texOffs(2, 20).addBox(-1.0F, 0.0F, -4.0F, 1.0F, 3.0F, 9.0F),
        PartPose.offsetAndRotation(5.4F, -3.3F, -0.6F, 0.0559F, 0.0908F, 0.0F));

    PartDefinition shape3_1 = bottom.addOrReplaceChild("shape3_1", CubeListBuilder.create()
            .texOffs(0, 18).addBox(-0.5F, 0.0F, -4.0F, 1.0F, 3.0F, 11.0F),
        PartPose.offsetAndRotation(1.0F, -3.3F, -0.6F, 0.0559F, 0.0436F, 0.0F));

    PartDefinition shape2 = bottom.addOrReplaceChild("shape2", CubeListBuilder.create()
            .texOffs(1, 19).addBox(-0.5F, 0.0F, -4.0F, 1.0F, 3.0F, 10.0F),
        PartPose.offsetAndRotation(-3.0F, -3.3F, -0.6F, 0.0559F, -0.0524F, 0.0F));

    PartDefinition bottomCenter = bottom.addOrReplaceChild("bottom_center", CubeListBuilder.create()
            .texOffs(0, 10).addBox(-4.5F, -0.9F, -3.0F, 9.0F, 1.0F, 6.0F),
        PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 0.0314F, 0.0F, 0.0F));

    PartDefinition bottomSide2 = bottom.addOrReplaceChild("bottom_side2", CubeListBuilder.create()
            .texOffs(0, 4).addBox(-5.5F, -0.5F, -4.0F, 11.0F, 1.0F, 1.0F),
        PartPose.offset(0.0F, -0.5F, 7.0F));

    PartDefinition shape2_1 = bottom.addOrReplaceChild("shape2_1", CubeListBuilder.create()
            .texOffs(1, 19).addBox(-0.5F, 0.0F, -4.0F, 1.0F, 3.0F, 10.0F),
        PartPose.offsetAndRotation(3.0F, -3.3F, -0.6F, 0.0559F, 0.0349F, 0.0F));

    PartDefinition shape3 = bottom.addOrReplaceChild("shape3", CubeListBuilder.create()
            .texOffs(0, 18).addBox(-0.5F, 0.0F, -4.0F, 1.0F, 3.0F, 11.0F),
        PartPose.offsetAndRotation(-1.0F, -3.3F, -0.6F, 0.0559F, -0.0175F, 0.0F));

    PartDefinition part22 = bottom.addOrReplaceChild("part22", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F),
        PartPose.offset(0.0F, 0.0F, 0.0F));

    PartDefinition bottomSide1 = bottom.addOrReplaceChild("bottom_side1", CubeListBuilder.create()
            .texOffs(0, 7).addBox(-5.5F, -0.5F, -4.0F, 11.0F, 1.0F, 1.0F),
        PartPose.offset(0.0F, -0.5F, 0.0F));

    PartDefinition top = bottom.addOrReplaceChild("top", CubeListBuilder.create()
            .texOffs(25, 15).addBox(-5.5F, -2.45F, 0.0F, 11.0F, 3.0F, 8.0F),
        PartPose.offsetAndRotation(0.0F, 0.25F, -4.0F, 0.0F, 0.0F, 3.1416F));

    PartDefinition shape2_2 = top.addOrReplaceChild("shape2_2", CubeListBuilder.create()
            .texOffs(1, 19).addBox(-0.4954F, 19.9985F, -5.0299F, 1.0F, 3.0F, 10.0F),
        PartPose.offsetAndRotation(-3.0F, -23.0F, 3.4F, 0.0559F, -0.0524F, 0.0F));

    PartDefinition shape1_3 = top.addOrReplaceChild("shape1_3", CubeListBuilder.create()
            .texOffs(2, 20).addBox(-1.008F, 19.9985F, -5.0301F, 1.0F, 3.0F, 9.0F),
        PartPose.offsetAndRotation(5.4F, -23.0F, 3.4F, 0.0559F, 0.0908F, 0.0F));

    PartDefinition shape1_2 = top.addOrReplaceChild("shape1_2", CubeListBuilder.create()
            .texOffs(2, 20).addBox(0.0F, 0.0F, -4.0F, 1.0F, 3.0F, 9.0F),
        PartPose.offsetAndRotation(-5.4F, -2.75F, 3.4F, 0.0559F, -0.0908F, 0.0017F));

    PartDefinition shape2_3 = top.addOrReplaceChild("shape2_3", CubeListBuilder.create()
            .texOffs(1, 19).addBox(-0.5F, 0.0F, -4.0F, 1.0F, 3.0F, 10.0F),
        PartPose.offsetAndRotation(3.0F, -2.75F, 3.4F, 0.0559F, 0.0349F, 0.0F));

    PartDefinition shape3_2 = top.addOrReplaceChild("shape3_2", CubeListBuilder.create()
            .texOffs(0, 18).addBox(-0.5F, 0.0F, -4.0F, 1.0F, 3.0F, 11.0F),
        PartPose.offsetAndRotation(-1.0F, -2.75F, 3.4F, 0.0559F, -0.0175F, 0.0F));

    PartDefinition shape3_3 = top.addOrReplaceChild("shape3_3", CubeListBuilder.create()
            .texOffs(0, 18).addBox(-0.5F, 0.0F, -4.0F, 1.0F, 3.0F, 11.0F),
        PartPose.offsetAndRotation(1.0F, -2.75F, 3.4F, 0.0559F, 0.0436F, 0.0F));

    return LayerDefinition.create(meshdefinition, 64, 32);
  }

  @Override
  protected Iterable<ModelPart> headParts() {
    return Collections.emptyList();
  }

  @Override
  protected Iterable<ModelPart> bodyParts() {
    return ImmutableList.of(bottom);
  }

  @Override
  public void setupAnim(ClamEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                        float netHeadYaw, float headPitch) {
    this.bottom.yRot = entity.getYRot();
  }
}
