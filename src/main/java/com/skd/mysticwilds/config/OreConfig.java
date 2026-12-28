package com.skd.mysticwilds.config;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

// F3 step d: dimensions were ResourceKey<Level> values in the 1.18.2 mod. They are kept as plain
// dimension id strings; tools/convert_worldgen.py generates the static 1.21.1 ore features from the
// defaults below (all of them target the overworld, so the dimension list is advisory).
public class OreConfig extends AbstractConfig {

  private final String name;
  private final int chance;
  private final int minY;
  private final int maxY;
  private final int size;
  private final List<String> dimensions;

  private ForgeConfigSpec.IntValue configChance;
  private ForgeConfigSpec.IntValue configMinY;
  private ForgeConfigSpec.IntValue configMaxY;
  private ForgeConfigSpec.IntValue configSize;
  private ForgeConfigSpec.ConfigValue<List<? extends String>> configDimensions;

  public OreConfig(String name, int chance, int minY, int maxY, int size, List<String> dimensions) {
    super();
    this.name = name;
    this.chance = chance;
    this.minY = minY;
    this.maxY = maxY;
    this.size = size;
    this.dimensions = dimensions;
  }

  public String getName() {
    return name;
  }

  public int getChance() {
    return configChance.get();
  }

  public int getMinY() {
    return configMinY.get();
  }

  public int getMaxY() {
    return configMaxY.get();
  }

  public int getSize() {
    return configSize.get();
  }

  public boolean shouldGenerate() {
    return getChance() > 0;
  }

  private Set<String> storedDimension = null;

  public Set<String> getDimensions() {
    if (storedDimension == null) {
      storedDimension = configDimensions.get().stream().filter(o -> o != null).map(String::valueOf).collect(Collectors.toSet());
    }

    return storedDimension;
  }

  @Override
  public void apply(ForgeConfigSpec.Builder builder) {
    builder.comment(name + " ore generation.").push(name + "_oregen");
    configChance = builder.comment("Number of veins per chunk (set to 0 to disable).").defineInRange("oreChances", chance, 0, 256);
    configSize = builder.comment("Max size of the vein.").defineInRange("veinSize", size, 1, 256);
    configMinY = builder.comment("Minimum Y spawn").defineInRange("minY", minY, -64, 256);
    configMaxY = builder.comment("Maximum Y spawn").defineInRange("maxY", maxY, -64, 256);
    configDimensions = builder.comment("The dimensions that this ore should spawn in as a list (default [\"minecraft:overworld\"])").defineList("dimensions", dimensions, (o) -> o instanceof String);
    builder.pop();
  }

  @Override
  public void reset() {
    storedDimension = null;
  }
}
