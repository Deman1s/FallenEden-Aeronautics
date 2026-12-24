package dev.eriksonn.aeronautics.index;

import java.util.function.BiFunction;
import net.createmod.catnip.math.VoxelShaper;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_247;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2350.class_2351;

public class AeroBlockShapes {
   public static final VoxelShaper STEAM_VENT = shape(1.0, 0.0, 1.0, 15.0, 3.0, 15.0).add(3.0, 2.0, 3.0, 13.0, 16.0, 13.0).forAxis();
   public static final VoxelShaper PROPELLER_BEARING = shape(0.0, 0.0, 0.0, 16.0, 16.0, 16.0)
      .erase(0.0, 0.0, 0.0, 5.0, 12.0, 5.0)
      .erase(11.0, 0.0, 0.0, 16.0, 12.0, 5.0)
      .erase(0.0, 0.0, 11.0, 5.0, 12.0, 16.0)
      .erase(11.0, 0.0, 11.0, 16.0, 12.0, 16.0)
      .forDirectional();
   public static final VoxelShaper PROPELLER = shape(0.0, 0.0, 0.0, 16.0, 6.0, 16.0).add(4.0, 5.0, 4.0, 12.0, 12.0, 12.0).forDirectional();
   public static final VoxelShaper SMART_PROPELLER = shape(0.0, 0.0, 0.0, 16.0, 4.0, 16.0)
      .add(2.0, 4.0, 2.0, 14.0, 10.0, 14.0)
      .forHorizontal(class_2350.field_11043);
   public static final VoxelShaper SMART_PROPELLER_CEILING = shape(0.0, 12.0, 0.0, 16.0, 16.0, 16.0)
      .add(2.0, 6.0, 2.0, 14.0, 12.0, 14.0)
      .forHorizontal(class_2350.field_11043);
   public static final class_265 HOT_AIR_BURNER = shape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0).add(3.0, 8.0, 3.0, 13.0, 16.0, 13.0).build();
   public static final class_265 HOT_AIR_BURNER_PLAYER_COLLISION = shape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0).add(3.0, 8.0, 3.0, 13.0, 15.99, 13.0).build();
   public static final class_265 HOT_AIR_BURNER_SMOKE_CLIP = shape(0.0, 0.0, 0.0, 16.0, 7.0, 16.0).build();
   public static final class_265 MOUNTED_POTATO_CANNON = shape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0)
      .add(1.0, 8.0, 1.0, 15.0, 12.0, 15.0)
      .add(4.0, 12.0, 4.0, 12.0, 28.0, 12.0)
      .erase(5.0, 18.0, 5.0, 11.0, 28.0, 11.0)
      .build();
   public static final class_265 MOUNTED_POTATO_CANNON_BLOCKED = shape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0).add(1.0, 8.0, 1.0, 15.0, 12.0, 15.0).build();

   private static AeroBlockShapes.Builder shape(class_265 shape) {
      return new AeroBlockShapes.Builder(shape);
   }

   private static AeroBlockShapes.Builder shape(double x1, double y1, double z1, double x2, double y2, double z2) {
      return shape(cuboid(x1, y1, z1, x2, y2, z2));
   }

   private static class_265 cuboid(double x1, double y1, double z1, double x2, double y2, double z2) {
      return class_2248.method_9541(x1, y1, z1, x2, y2, z2);
   }

   public static class Builder {
      private class_265 shape;

      public Builder(class_265 shape) {
         this.shape = shape;
      }

      public AeroBlockShapes.Builder add(class_265 shape) {
         this.shape = class_259.method_1084(this.shape, shape);
         return this;
      }

      public AeroBlockShapes.Builder add(double x1, double y1, double z1, double x2, double y2, double z2) {
         return this.add(AeroBlockShapes.cuboid(x1, y1, z1, x2, y2, z2));
      }

      public AeroBlockShapes.Builder erase(double x1, double y1, double z1, double x2, double y2, double z2) {
         this.shape = class_259.method_1072(this.shape, AeroBlockShapes.cuboid(x1, y1, z1, x2, y2, z2), class_247.field_16886);
         return this;
      }

      public class_265 build() {
         return this.shape;
      }

      public VoxelShaper build(BiFunction<class_265, class_2350, VoxelShaper> factory, class_2350 direction) {
         return factory.apply(this.shape, direction);
      }

      public VoxelShaper build(BiFunction<class_265, class_2351, VoxelShaper> factory, class_2351 axis) {
         return factory.apply(this.shape, axis);
      }

      public VoxelShaper forAxis() {
         return this.build(VoxelShaper::forAxis, class_2351.field_11052);
      }

      public VoxelShaper forHorizontalAxis() {
         return this.build(VoxelShaper::forHorizontalAxis, class_2351.field_11051);
      }

      public VoxelShaper forHorizontal(class_2350 direction) {
         return this.build(VoxelShaper::forHorizontal, direction);
      }

      public VoxelShaper forDirectional(class_2350 direction) {
         return this.build(VoxelShaper::forDirectional, direction);
      }

      public VoxelShaper forDirectional() {
         return this.forDirectional(class_2350.field_11036);
      }
   }
}
