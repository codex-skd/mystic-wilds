package com.skd.mysticwilds.config;

import net.minecraftforge.common.ForgeConfigSpec;

/**
 * Minimal local replacement for the upstream NoobUtil config interface.
 * Only the methods actually used by this mod are retained.
 */
public interface IBaseConfig {
  void apply(ForgeConfigSpec.Builder builder);

  void reset();
}
