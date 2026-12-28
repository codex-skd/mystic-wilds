package com.skd.mysticwilds.init;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Food properties from the original {@code init/ModFoods} (F2 step 4), rebuilt with the 1.21.1
 * builder. The 1.18.2 {@code .meat()} flag no longer exists: in 1.21.1 meat/bowl behaviour is
 * data-driven (item tags, applied by the later data step), so it is intentionally omitted here.
 * Fast food uses {@link com.skd.mysticwilds.item.FastFoodItem} because 1.21.1 only exposes
 * {@code fast()} (0.8 s), while the original used a 6-tick eat duration.
 */
@SuppressWarnings("WeakerAccess")
public final class ModFoods {
    private static Holder<MobEffect> holder(DeferredHolder<MobEffect, MobEffect> effect) {
        // wrapAsHolder avoids RegistryObject#getHolder, which needs a writable registry lookup.
        return net.minecraft.core.registries.BuiltInRegistries.MOB_EFFECT.wrapAsHolder(effect.get());
    }

    public static final FoodProperties FISH_AND_CHIPS =
            new FoodProperties.Builder().nutrition(10).saturationModifier(0.8f).build();
    public static final FoodProperties VENISON =
            new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).build();
    public static final FoodProperties COOKED_VENISON =
            new FoodProperties.Builder().nutrition(7).saturationModifier(0.8f).build();
    public static final FoodProperties AUBERGINE =
            new FoodProperties.Builder().nutrition(4).saturationModifier(0.3f).build();
    public static final FoodProperties COOKED_BEETROOT =
            new FoodProperties.Builder().nutrition(4).saturationModifier(0.8f).build();
    public static final FoodProperties COOKED_CARROT =
            new FoodProperties.Builder().nutrition(4).saturationModifier(0.6f).build();
    public static final FoodProperties SLICED_CARROT =
            new FoodProperties.Builder().nutrition(1).saturationModifier(0.6f).build();
    public static final FoodProperties COOKED_AUBERGINE =
            new FoodProperties.Builder().nutrition(5).saturationModifier(0.8f).build();
    public static final FoodProperties STUFFED_AUBERGINE =
            new FoodProperties.Builder().nutrition(10).saturationModifier(0.8f).build();
    public static final FoodProperties RAW_SQUID =
            new FoodProperties.Builder().nutrition(1).saturationModifier(0.3f).build();
    public static final FoodProperties COOKED_SQUID =
            new FoodProperties.Builder().nutrition(3).saturationModifier(0.8f).build();
    public static final FoodProperties COOKED_SEEDS =
            new FoodProperties.Builder().nutrition(1).saturationModifier(0.4f).build();
    public static final FoodProperties EPIC_SQUID = new FoodProperties.Builder()
            .nutrition(20).saturationModifier(1.0f)
            .effect(new MobEffectInstance(MobEffects.REGENERATION, 600, 1), 1.0f)
            .effect(new MobEffectInstance(MobEffects.NIGHT_VISION, 3000), 1.0f)
            .effect(new MobEffectInstance(MobEffects.INVISIBILITY, 1200), 1.0f)
            .effect(new MobEffectInstance(MobEffects.DIG_SPEED, 1200, 1), 1.0f)
            .effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1200, 0), 1.0f)
            .effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0), 1.0f)
            .effect(new MobEffectInstance(MobEffects.ABSORPTION, 1200, 3), 1.0f)
            .effect(new MobEffectInstance(MobEffects.WATER_BREATHING, 1200), 1.0f)
            .alwaysEdible().build();

    // Drinks
    public static final java.util.function.Supplier<FoodProperties> APPLE_CORDIAL =
            com.google.common.base.Suppliers.memoize(() -> new FoodProperties.Builder()
            .nutrition(1).saturationModifier(7.5f)
            .effect(new MobEffectInstance(holder(ModEffects.SLOW_REGENERATION), 1200, 0, false, false), 1.0f)
            .build());
    public static final java.util.function.Supplier<FoodProperties> CACTUS_SYRUP =
            com.google.common.base.Suppliers.memoize(() -> new FoodProperties.Builder()
            .nutrition(1).saturationModifier(7.5f)
            .effect(new MobEffectInstance(holder(ModEffects.SLOW_REGENERATION), 1200, 0, false, false), 1.0f)
            .build());
    public static final java.util.function.Supplier<FoodProperties> DANDELION_CORDIAL =
            com.google.common.base.Suppliers.memoize(() -> new FoodProperties.Builder()
            .nutrition(1).saturationModifier(7.5f).alwaysEdible()
            // TODO(verify): the original used the default (0-tick) instance; 1.21.1 only ticks
            // instant effects with a positive duration, so one tick is used to apply it on eat.
            .effect(new MobEffectInstance(holder(ModEffects.WAKEFUL), 1), 1.0f)
            .build());
    public static final java.util.function.Supplier<FoodProperties> LILAC_CORDIAL =
            com.google.common.base.Suppliers.memoize(() -> new FoodProperties.Builder()
            .nutrition(1).saturationModifier(7.5f)
            .effect(new MobEffectInstance(holder(ModEffects.SLOW_REGENERATION), 1200, 0, false, false), 1.0f)
            .build());
    public static final java.util.function.Supplier<FoodProperties> PEONY_CORDIAL =
            com.google.common.base.Suppliers.memoize(() -> new FoodProperties.Builder()
            .nutrition(1).saturationModifier(7.5f)
            .effect(new MobEffectInstance(holder(ModEffects.SLOW_REGENERATION), 1200, 0, false, false), 1.0f)
            .build());
    public static final java.util.function.Supplier<FoodProperties> ROSE_CORDIAL =
            com.google.common.base.Suppliers.memoize(() -> new FoodProperties.Builder()
            .nutrition(1).saturationModifier(7.5f)
            .effect(new MobEffectInstance(holder(ModEffects.SLOW_REGENERATION), 1200, 0, false, false), 1.0f)
            .build());
    public static final FoodProperties VINEGAR = new FoodProperties.Builder()
            .nutrition(1).saturationModifier(7.5f)
            .effect(new MobEffectInstance(MobEffects.HUNGER, 300, 0, false, false), 1.0f)
            .build();
    public static final java.util.function.Supplier<FoodProperties> VEGETABLE_JUICE =
            com.google.common.base.Suppliers.memoize(() -> new FoodProperties.Builder()
            .nutrition(1).saturationModifier(7.5f)
            .effect(new MobEffectInstance(holder(ModEffects.SLOW_REGENERATION), 1200, 0, false, false), 1.0f)
            .build());

    // Salads
    public static final FoodProperties AUBERGINE_SALAD =
            new FoodProperties.Builder().nutrition(5).saturationModifier(0.4f).build();
    public static final FoodProperties BEETROOT_SALAD =
            new FoodProperties.Builder().nutrition(2).saturationModifier(0.6f).build();
    public static final FoodProperties CACTUS_DANDELION_SALAD =
            new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).build();
    public static final FoodProperties DANDELION_CORNFLOWER_SALAD =
            new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).build();
    public static final FoodProperties STEWED_EGGPLANT =
            new FoodProperties.Builder().nutrition(6).saturationModifier(0.8f).build();

    private ModFoods() {
    }
}
