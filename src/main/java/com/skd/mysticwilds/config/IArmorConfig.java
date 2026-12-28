package com.skd.mysticwilds.config;

/**
 * Minimal local replacement for the upstream NoobUtil config interface.
 * Only the methods actually used by this mod are retained.
 */
public interface IArmorConfig {
  int getFeet();

  int getLegs();

  int getChest();

  int getHead();

  float getToughness();
}
