package com.skd.mysticwilds.config;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// F3 step d: in the 1.18.2 mod the biome selectors were BiomeDictionary.Type values and the stage
// was a GenerationStep.Decoration. Forge removed BiomeDictionary in 1.20, so the selectors are kept
// here as plain name strings and tools/convert_worldgen.py maps them to static 1.21.1 biome tags.
public abstract class FeatureConfig extends AbstractConfig {
  protected List<String> biomes;
  protected List<String> biomeRestrictions;

  protected ForgeConfigSpec.ConfigValue<String> configBiomes;
  protected ForgeConfigSpec.ConfigValue<String> configBiomeRestrictions;

  public FeatureConfig(List<String> biomeTypes, List<String> biomeRestrictions) {
    super();
    this.biomes = biomeTypes;
    this.biomeRestrictions = biomeRestrictions;
  }

  public boolean isFeature() {
    return true;
  }

  public abstract boolean shouldSpawn();

  private Set<String> storedBiomes = null;
  private Set<String> storedRestrictions = null;

  public Set<String> getBiomes() {
    if (storedBiomes == null) {
      storedBiomes = Stream.of(configBiomes.get().split(",")).map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toSet());
    }

    return storedBiomes;
  }

  public Set<String> getBiomeRestrictions() {
    if (storedRestrictions == null) {
      storedRestrictions = Stream.of(configBiomeRestrictions.get().split(",")).map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toSet());
    }

    return storedRestrictions;
  }

  @Override
  public abstract void apply(ForgeConfigSpec.Builder builder);

  @Override
  public void reset() {
    storedBiomes = null;
    storedRestrictions = null;
  }
}
