package com.skd.mysticwilds.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Minimal local replacement for the upstream NoobUtil config interface.
 * Only the methods actually used by this mod are retained.
 */
public interface IBaseConfig {
  void apply(ModConfigSpec.Builder builder);

  void reset();
}
