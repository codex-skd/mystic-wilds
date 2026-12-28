package com.skd.mysticwilds.entity;

import com.skd.mysticwilds.api.Capabilities;
import com.skd.mysticwilds.api.IPlayerShoulderCapability;
import com.skd.mysticwilds.init.ModEntities;
import com.skd.mysticwilds.network.Networking;
import com.skd.mysticwilds.network.ShoulderRide;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.Nullable;

public class BeetleEntity extends TamableAnimal {

  public BeetleEntity(EntityType<? extends BeetleEntity> type, Level level) {
    super(type, level);
    this.xpReward = 3;
  }

  @Override
  protected void registerGoals() {
    goalSelector.addGoal(0, new FloatGoal(this));
    goalSelector.addGoal(1, new PanicGoal(this, 1.5D));
    goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
    goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
    goalSelector.addGoal(3, new TemptGoal(this, 1.25D, Ingredient.of(Items.MELON_SLICE), false));
    goalSelector.addGoal(4, new FollowParentGoal(this, 1.25D));
    goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0D));
    goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
    goalSelector.addGoal(7, new RandomLookAroundGoal(this));
  }

  @Override
  public boolean isFood(ItemStack stack) {
    return stack.is(Items.MELON_SLICE);
  }

  @Override
  public InteractionResult mobInteract(Player player, InteractionHand hand) {
    ItemStack stack = player.getItemInHand(hand);
    Item item = stack.getItem();
    if (this.level().isClientSide) {
      boolean flag = this.isOwnedBy(player) || this.isTame() || item == Items.MELON_SEEDS && !this.isTame();
      return flag ? InteractionResult.CONSUME : InteractionResult.PASS;
    } else {
      if (this.isTame()) {
        if (this.isOwnedBy(player) && stack.isEmpty() && player.isCrouching()) {
          LazyOptional<IPlayerShoulderCapability> lazyCap = player.getCapability(Capabilities.PLAYER_SHOULDER);
          if (lazyCap.isPresent()) {
            IPlayerShoulderCapability cap = lazyCap.orElseThrow(IllegalStateException::new);
            if (!cap.isShouldered()) {
              this.setOrderedToSit(false);
              this.setShiftKeyDown(false);
              cap.shoulder(this);
              player.swing(InteractionHand.MAIN_HAND);
              Networking.sendToAll(new ShoulderRide(player, cap));
              this.discard();
              return InteractionResult.SUCCESS;
            }
            player.displayClientMessage(Component.translatable("message.shoulder.occupied")
                .withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD), true);
          }
        } else if (this.isFood(stack) && this.getHealth() < this.getMaxHealth()) {
          if (!player.isCreative()) {
            stack.shrink(1);
          }

          FoodProperties food = stack.get(DataComponents.FOOD);
          if (food != null) {
            this.heal((float) food.nutrition());
            return InteractionResult.SUCCESS;
          }
        }

        InteractionResult result = super.mobInteract(player, hand);
        if ((!result.consumesAction() || this.isBaby()) && this.isOwnedBy(player)) {
          this.setOrderedToSit(!this.isOrderedToSit());
          this.jumping = false;
          this.getNavigation().stop();
          this.setTarget(null);
          return InteractionResult.SUCCESS;
        }

        return result;
      } else if (item == Items.MELON_SEEDS) {
        if (!player.isCreative()) {
          stack.shrink(1);
        }

        if (this.random.nextInt(3) == 0 && !ForgeEventFactory.onAnimalTame(this, player)) {
          this.tame(player);
          this.getNavigation().stop();
          this.setTarget(null);
          this.setOrderedToSit(true);
          this.level().broadcastEntityEvent(this, (byte) 7);
        } else {
          this.level().broadcastEntityEvent(this, (byte) 6);
        }

        return InteractionResult.SUCCESS;
      }

      return super.mobInteract(player, hand);
    }
  }

  public static AttributeSupplier.Builder attributes() {
    return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0D).add(Attributes.MOVEMENT_SPEED, 0.15D);
  }

  @Nullable
  @Override
  public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
    return ModEntities.BEETLE.get().create(level);
  }
}
