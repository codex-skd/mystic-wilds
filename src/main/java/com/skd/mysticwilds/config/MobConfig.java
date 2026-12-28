package com.skd.mysticwilds.config;

import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// F3 step d: the spawn restriction was a BiomeDictionary.Type in the 1.18.2 mod. It is kept here as
// a plain biome-type/dimension name string; tools/convert_worldgen.py turns the config defaults into
// static forge:add_spawns biome modifiers (runtime config edits no longer change spawning).
public class MobConfig extends AbstractConfig {

  protected String name;
  protected int chance;
  protected int min;
  protected int max;
  protected List<String> biomes;
  protected String restriction;

  protected ForgeConfigSpec.IntValue configChance;
  protected ForgeConfigSpec.IntValue configMin;
  protected ForgeConfigSpec.IntValue configMax;
  protected ForgeConfigSpec.ConfigValue<String> configBiomes;

  public MobConfig(String name, int chance, int min, int max, List<String> biomes) {
    this(name, chance, min, max, biomes, "overworld");
  }

  public MobConfig(String name, int chance, int min, int max, List<String> biomes, String restriction) {
    super();
    this.name = name;
    this.chance = chance;
    this.min = min;
    this.max = max;
    this.biomes = biomes;
    this.restriction = restriction;
  }

  public MobCategory getClassification() {
    return MobCategory.CREATURE;
  }

  public String getRestriction() {
    return restriction;
  }

  public int getChance() {
    return configChance.get();
  }

  public int getMin() {
    return configMin.get();
  }

  public int getMax() {
    return configMax.get();
  }

  private List<String> cachedBiomes = null;

  public List<String> getBiomes() {
    if (cachedBiomes == null) {
      cachedBiomes = Stream.of(configBiomes.get().split(",")).map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toList());
    }
    return cachedBiomes;
  }

  public boolean shouldRegister() {
    return getChance() > 0;
  }

  protected void preApply(ForgeConfigSpec.Builder builder) {
  }

  protected void doApply(ForgeConfigSpec.Builder builder) {
    builder.comment(name + " spawn config.").push(name + "_spawn");
    configChance = builder.comment("Chance to spawn (set to 0 to disable).").defineInRange("spawnChance", chance, 0, 256);
    configMin = builder.comment("Min to spawn in a group.").defineInRange("min", min, 0, 256);
    configMax = builder.comment("Max to spawn in a group.").defineInRange("max", max, 0, 256);

    StringBuilder sb = new StringBuilder();
    biomes.forEach(biome -> {
      sb.append(biome);
      sb.append(",");
    });

    configBiomes = builder.comment("List of biome types to spawn.").define("biomes", sb.toString());
  }

  protected void postApply(ForgeConfigSpec.Builder builder) {
    builder.pop();
  }

  @Override
  public void apply(ForgeConfigSpec.Builder builder) {
    preApply(builder);
    doApply(builder);
    postApply(builder);
  }

  @Override
  public void reset() {
    cachedBiomes = null;
  }
}
