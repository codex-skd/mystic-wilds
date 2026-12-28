package com.skd.mysticwilds.util;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class VoxelUtil {
  private static final double ORIGIN = 0.5D;

  public static VoxelShape rotateHorizontal(VoxelShape shape, Direction side) {
    List<VoxelShape> rotatedPieces = new ArrayList<>();
    for (AABB box : shape.toAabbs()) {
      AABB rotated = rotateHorizontal(box.move(-ORIGIN, -ORIGIN, -ORIGIN), side).move(ORIGIN, ORIGIN, ORIGIN);
      rotatedPieces.add(Shapes.create(rotated));
    }
    return combine(rotatedPieces);
  }

  public static AABB rotateHorizontal(AABB box, Direction side) {
    return switch (side) {
      case NORTH -> rotate(box, Rotation.NONE);
      case SOUTH -> rotate(box, Rotation.CLOCKWISE_180);
      case WEST -> rotate(box, Rotation.COUNTERCLOCKWISE_90);
      case EAST -> rotate(box, Rotation.CLOCKWISE_90);
      default -> box;
    };
  }

  public static AABB rotate(AABB box, Rotation rotation) {
    return switch (rotation) {
      case NONE -> box;
      case CLOCKWISE_90 -> new AABB(-box.minZ, box.minY, box.minX, -box.maxZ, box.maxY, box.maxX);
      case CLOCKWISE_180 -> new AABB(-box.minX, box.minY, -box.minZ, -box.maxX, box.maxY, -box.maxZ);
      case COUNTERCLOCKWISE_90 -> new AABB(box.minZ, box.minY, -box.minX, box.maxZ, box.maxY, -box.maxX);
    };
  }

  private static VoxelShape combine(Collection<VoxelShape> shapes) {
    VoxelShape combined = Shapes.empty();
    for (VoxelShape shape : shapes) {
      combined = Shapes.joinUnoptimized(combined, shape, BooleanOp.OR);
    }
    return combined.optimize();
  }

  private VoxelUtil() {
  }
}
