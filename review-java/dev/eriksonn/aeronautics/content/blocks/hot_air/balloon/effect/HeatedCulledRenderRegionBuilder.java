package dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.effect;

import dev.eriksonn.aeronautics.index.AeroTags;
import dev.ryanhcode.sable.render.region.SimpleCulledRenderRegionBuilder;
import dev.ryanhcode.sable.render.region.SimpleCulledRenderRegionBuilder.Cube;
import dev.ryanhcode.sable.util.LevelAccelerator;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_4588;
import net.minecraft.class_2338.class_2339;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

public class HeatedCulledRenderRegionBuilder extends SimpleCulledRenderRegionBuilder {
   private final class_2338 worldOrigin;
   private final LevelAccelerator accelerator;

   public HeatedCulledRenderRegionBuilder(class_2338 worldOrigin, LevelAccelerator accelerator, int gridSize) {
      super(gridSize);
      this.worldOrigin = worldOrigin;
      this.accelerator = accelerator;
   }

   public void render(@NotNull Matrix4f matrix4f, @NotNull class_4588 consumer) {
      class_2339 pos = new class_2339();

      for (Cube cube : this.getCubes()) {
         int x0 = cube.x();
         int y0 = cube.y();
         int z0 = cube.z();
         int x1 = cube.x() + cube.sizeX();
         int y1 = cube.y() + cube.sizeY();
         int z1 = cube.z() + cube.sizeZ();
         if (this.shouldFaceRender(cube, class_2350.field_11043)) {
            class_2350 dir = class_2350.field_11043;
            consumer.method_22918(matrix4f, x0, y0, z0)
               .method_39415(this.getColor(x0, y0, z0))
               .method_22913(0.0F, 0.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x0, y1, z0)
               .method_39415(this.getColor(x0, y1, z0))
               .method_22913(0.0F, 1.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x1, y1, z0)
               .method_39415(this.getColor(x1, y1, z0))
               .method_22913(1.0F, 1.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x1, y0, z0)
               .method_39415(this.getColor(x1, y0, z0))
               .method_22913(1.0F, 0.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
         }

         if (this.shouldFaceRender(cube, class_2350.field_11034)) {
            class_2350 dir = class_2350.field_11043;
            consumer.method_22918(matrix4f, x1, y0, z0)
               .method_39415(this.getColor(x1, y0, z0))
               .method_22913(0.0F, 0.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x1, y1, z0)
               .method_39415(this.getColor(x1, y1, z0))
               .method_22913(0.0F, 1.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x1, y1, z1)
               .method_39415(this.getColor(x1, y1, z1))
               .method_22913(1.0F, 1.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x1, y0, z1)
               .method_39415(this.getColor(x1, y0, z1))
               .method_22913(1.0F, 0.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
         }

         if (this.shouldFaceRender(cube, class_2350.field_11035)) {
            class_2350 dir = class_2350.field_11043;
            consumer.method_22918(matrix4f, x1, y0, z1)
               .method_39415(this.getColor(x1, y0, z1))
               .method_22913(1.0F, 0.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x1, y1, z1)
               .method_39415(this.getColor(x1, y1, z1))
               .method_22913(1.0F, 1.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x0, y1, z1)
               .method_39415(this.getColor(x0, y1, z1))
               .method_22913(0.0F, 1.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x0, y0, z1)
               .method_39415(this.getColor(x0, y0, z1))
               .method_22913(0.0F, 0.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
         }

         if (this.shouldFaceRender(cube, class_2350.field_11039)) {
            class_2350 dir = class_2350.field_11043;
            consumer.method_22918(matrix4f, x0, y0, z1)
               .method_39415(this.getColor(x0, y0, z1))
               .method_22913(1.0F, 0.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x0, y1, z1)
               .method_39415(this.getColor(x0, y1, z1))
               .method_22913(1.0F, 1.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x0, y1, z0)
               .method_39415(this.getColor(x0, y1, z0))
               .method_22913(0.0F, 1.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x0, y0, z0)
               .method_39415(this.getColor(x0, y0, z0))
               .method_22913(0.0F, 0.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
         }

         if (this.shouldFaceRender(cube, class_2350.field_11033)) {
            class_2350 dir = class_2350.field_11033;
            if (this.accelerator
               .method_8320(pos.method_10103(cube.x(), cube.y() - 1, cube.z()).method_10081(this.worldOrigin))
               .method_26164(AeroTags.BlockTags.AIRTIGHT)) {
               consumer.method_22918(matrix4f, x0, y0, z0)
                  .method_39415(this.getColor(x0, y0, z0))
                  .method_22913(0.0F, 1.0F)
                  .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
               consumer.method_22918(matrix4f, x1, y0, z0)
                  .method_39415(this.getColor(x1, y0, z0))
                  .method_22913(1.0F, 1.0F)
                  .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
               consumer.method_22918(matrix4f, x1, y0, z1)
                  .method_39415(this.getColor(x1, y0, z1))
                  .method_22913(1.0F, 0.0F)
                  .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
               consumer.method_22918(matrix4f, x0, y0, z1)
                  .method_39415(this.getColor(x0, y0, z1))
                  .method_22913(0.0F, 0.0F)
                  .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            }
         }

         if (this.shouldFaceRender(cube, class_2350.field_11036)) {
            class_2350 dir = class_2350.field_11036;
            consumer.method_22918(matrix4f, x0, y1, z1)
               .method_39415(this.getColor(x0, y1, z1))
               .method_22913(0.0F, 1.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x1, y1, z1)
               .method_39415(this.getColor(x1, y1, z1))
               .method_22913(1.0F, 1.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x1, y1, z0)
               .method_39415(this.getColor(x1, y1, z0))
               .method_22913(1.0F, 0.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
            consumer.method_22918(matrix4f, x0, y1, z0)
               .method_39415(this.getColor(x0, y1, z0))
               .method_22913(0.0F, 0.0F)
               .method_22914(dir.method_10148(), dir.method_10164(), dir.method_10165());
         }
      }
   }

   private int getColor(int x, int y, int z) {
      return -1;
   }
}
