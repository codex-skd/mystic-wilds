package com.skd.mysticwilds.config;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;
import java.util.Set;
import java.util.StringJoiner;
import java.util.stream.Collectors;

// F3 step d: dimensions were ResourceKey<Level> values in the 1.18.2 mod. They are kept as plain
// dimension id strings; tools/convert_worldgen.py generates the static 1.21.1 feature data from the
// defaults below (all features target the overworld, so the dimension list is advisory).
public class WildAubergineConfig extends FeatureConfig {
  private final int repeats;
  private final int tries;
  private final List<String> dimensions;
  private ForgeConfigSpec.IntValue configRepeats;
  private ForgeConfigSpec.IntValue configTries;
  private ForgeConfigSpec.ConfigValue<List<? extends String>> configDimensions;

  public WildAubergineConfig(int repeats, int tries, List<String> biomeTypes, List<String> biomeRestrictions, List<String> dimensions) {
    super(biomeTypes, biomeRestrictions);
    this.tries = tries;
    this.repeats = repeats;
    this.dimensions = dimensions;
  }

  public int getRepeats() {
    return configRepeats.get();
  }

  public int getTries() {
    return configTries.get();
  }

  @Override
  public boolean shouldSpawn() {
    return getTries() != 0;
  }

  @Override
  public void apply(ForgeConfigSpec.Builder builder) {
    builder.comment("Wild Aubergine Generation").push("wild_aubergine");
    configTries = builder.comment("Number of tries per chunk to try placing wild aubergine (set to 0 to disable).").defineInRange("tries", tries, 0, 256);
    configRepeats = builder.comment("Number of times per chunk to repeat trying to placing wild aubergine").defineInRange("repeats", repeats, 1, 256);
    StringJoiner sb = new StringJoiner(",");
    biomes.forEach(sb::add);
    configBiomes = builder.comment("List of biome types to spawn (default [" + sb + "], pass empty list for every biome").define("biomes", sb.toString());
    StringJoiner sb2 = new StringJoiner(",");
    biomeRestrictions.forEach(sb2::add);
    configBiomeRestrictions = builder.comment("Which biome types this feature shouldn't spawn in (default END, NETHER)").define("biomeRestrictions", sb2.toString());
    configDimensions = builder.comment("The dimensions that this feature should spawn in as a list (default [\"minecraft:overworld\"])").defineList("dimensions", dimensions, (o) -> o instanceof String);
    builder.pop();
  }

  @Override
  public void reset() {
    super.reset();
    this.storedDimension = null;
  }

  private Set<String> storedDimension = null;

  public Set<String> getDimensions() {
    if (storedDimension == null) {
      storedDimension = configDimensions.get().stream().filter(o -> o != null).map(String::valueOf).collect(Collectors.toSet());
    }

    return storedDimension;
  }
}
