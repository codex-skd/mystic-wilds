package com.skd.mysticwilds.config;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;
import java.util.Set;
import java.util.StringJoiner;
import java.util.stream.Collectors;

// F3 step d: dimensions were ResourceKey<Level> values in the 1.18.2 mod. They are kept as plain
// dimension id strings; tools/convert_worldgen.py generates the static 1.21.1 feature data from the
// defaults below (all features target the overworld, so the dimension list is advisory).
public class TreeConfig extends FeatureConfig {
  private final double chance;
  private final List<String> dimensions;
  private ForgeConfigSpec.DoubleValue configChance;
  private ForgeConfigSpec.ConfigValue<List<? extends String>> configDimensions;

  public TreeConfig(double chance, List<String> biomeTypes, List<String> biomeRestrictions, List<String> dimensions) {
    super(biomeTypes, biomeRestrictions);
    this.chance = chance;
    this.dimensions = dimensions;
  }

  public double getChance() {
    return configChance.get();
  }

  private Set<String> storedDimension = null;

  public Set<String> getDimensions() {
    if (storedDimension == null) {
      storedDimension = configDimensions.get().stream().filter(o -> o != null).map(String::valueOf).collect(Collectors.toSet());
    }

    return storedDimension;
  }

  @Override
  public boolean shouldSpawn() {
    return getChance() != 0;
  }

  @Override
  public void apply(ForgeConfigSpec.Builder builder) {
    builder.comment("Charred Tree Generation").push("charred_tree");
    configChance = builder.comment("Number of charred trees per chunk (set to 0 to disable).").defineInRange("chance", chance, 0, 256);
    StringJoiner sb = new StringJoiner(",");
    biomes.forEach(sb::add);
    configBiomes = builder.comment("List of biome types to spawn (default [" + sb + "], pass empty list for every biome").define("biomes", sb.toString());
    StringJoiner sb2 = new StringJoiner(",");
    biomeRestrictions.forEach(sb2::add);
    configBiomeRestrictions = builder.comment("Which biome types this tree shouldn't spawn in (default END, NETHER)").define("biomeRestrictions", sb2.toString());
    configDimensions = builder.comment("The dimensions that this feature should spawn in as a list (default [\"minecraft:overworld\"])").defineList("dimensions", dimensions, (o) -> o instanceof String);
    builder.pop();
  }

  @Override
  public void reset() {
    super.reset();
    storedDimension = null;
  }
}
