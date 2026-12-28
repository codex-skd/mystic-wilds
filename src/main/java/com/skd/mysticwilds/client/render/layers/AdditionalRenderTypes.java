package com.skd.mysticwilds.client.render.layers;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

/**
 * Replacement for the original custom render types. In 1.21.1 the shader/state shards used by the
 * original are no longer reachable from a public helper, so the closest vanilla emissive render
 * types are used instead. The texture offset used by the original magma scroll is not reproduced.
 */
public final class AdditionalRenderTypes {
  private AdditionalRenderTypes() {
  }

  public static RenderType getFullbrightLayer(ResourceLocation location, float u, float v) {
    // TODO(verify): the original applied a scrolling UV offset here; entityTranslucentEmissive has no offset.
    return RenderType.entityTranslucentEmissive(location);
  }

  public static RenderType getFullbrightEyes(ResourceLocation location) {
    return RenderType.eyes(location);
  }
}
