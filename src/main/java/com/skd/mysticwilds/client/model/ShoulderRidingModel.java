package com.skd.mysticwilds.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.AgeableListModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.TamableAnimal;

/**
 * Local replacement for the model helper used by the original. It rebuilds the state selection,
 * the animated {@code setupAnim}/{@code prepare} split and the shoulder-rendering entry point.
 *
 * <p>1.21.1 made the baby-scaling fields of {@link AgeableListModel} private, so the values passed
 * to the constructor are mirrored in local fields for {@link #renderOnShoulder}.</p>
 */
public abstract class ShoulderRidingModel<T extends Entity> extends AgeableListModel<T> {
  private final boolean shoulderScaleHead;
  private final float shoulderBabyHeadScale;
  private final float shoulderBabyBodyScale;
  private final float shoulderBodyYOffset;

  public ShoulderRidingModel(boolean scaleHead, float yHeadOffset, float zHeadOffset) {
    super(scaleHead, yHeadOffset, zHeadOffset);
    this.shoulderScaleHead = scaleHead;
    this.shoulderBabyHeadScale = 2.0F;
    this.shoulderBabyBodyScale = 2.0F;
    this.shoulderBodyYOffset = 24.0F;
  }

  public ShoulderRidingModel(boolean scaleHead, float yHeadOffset, float zHeadOffset, float babyHeadScale,
                             float babyBodyScale, float bodyYOffset) {
    super(scaleHead, yHeadOffset, zHeadOffset, babyHeadScale, babyBodyScale, bodyYOffset);
    this.shoulderScaleHead = scaleHead;
    this.shoulderBabyHeadScale = babyHeadScale;
    this.shoulderBabyBodyScale = babyBodyScale;
    this.shoulderBodyYOffset = bodyYOffset;
  }

  @Override
  public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                        float netHeadYaw, float headPitch) {
    this.setupAnim(getStateFor(entity), entity.tickCount, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
  }

  @Override
  public void prepareMobModel(T entity, float limbSwing, float limbSwingAmount, float partialTick) {
    this.prepare(getStateFor(entity));
  }

  public void renderOnShoulder(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay,
                               float limbSwing, float limbSwingAmount, float netHeadYaw, float headPitch, int ticks) {
    this.prepare(ModelState.SHOULDER);
    this.setupAnim(ModelState.SHOULDER, ticks, limbSwing, limbSwingAmount, 0.0F, netHeadYaw, headPitch);
    if (this.young) {
      poseStack.pushPose();
      if (this.shoulderScaleHead) {
        float headScale = 1.5F / this.shoulderBabyHeadScale;
        poseStack.scale(headScale, headScale, headScale);
      }
      this.headParts().forEach(part -> part.render(poseStack, buffer, packedLight, packedOverlay));
      poseStack.popPose();

      poseStack.pushPose();
      float bodyScale = 1.0F / this.shoulderBabyBodyScale;
      poseStack.scale(bodyScale, bodyScale, bodyScale);
      poseStack.translate(0.0D, this.shoulderBodyYOffset / 16.0F, 0.0D);
      this.bodyParts().forEach(part -> part.render(poseStack, buffer, packedLight, packedOverlay));
      poseStack.popPose();
    } else {
      this.headParts().forEach(part -> part.render(poseStack, buffer, packedLight, packedOverlay));
      this.bodyParts().forEach(part -> part.render(poseStack, buffer, packedLight, packedOverlay));
    }
  }

  protected ModelState getStateFor(T entity) {
    if (entity instanceof TamableAnimal tameable && tameable.isInSittingPose()) {
      return ModelState.SITTING;
    }
    return ModelState.NORMAL;
  }

  protected abstract void setupAnim(ModelState state, int ticks, float limbSwing, float limbSwingAmount,
                                    float ageInTicks, float netHeadYaw, float headPitch);

  protected abstract void prepare(ModelState state);

  public abstract ResourceLocation getTexture(ModelState state);
}
