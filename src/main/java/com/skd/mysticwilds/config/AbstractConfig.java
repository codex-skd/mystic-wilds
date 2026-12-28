package com.skd.mysticwilds.config;

import net.minecraftforge.common.ForgeConfigSpec;

public abstract class AbstractConfig implements IBaseConfig {
  public AbstractConfig() {
    ConfigManager.CONFIGS.add(this);
  }

  public abstract void apply(ForgeConfigSpec.Builder builder);

  public abstract void reset();
}
