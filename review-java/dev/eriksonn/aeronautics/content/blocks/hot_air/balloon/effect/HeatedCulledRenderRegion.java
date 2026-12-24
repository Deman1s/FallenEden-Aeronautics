package dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.effect;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.Balloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.graph.BalloonLayerData;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.graph.BalloonLayerGraph;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.render.region.SimpleCulledRenderRegionBuilder;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.util.LevelAccelerator;
import java.util.Iterator;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_291;
import net.minecraft.class_293;
import net.minecraft.class_310;
import net.minecraft.class_5944;
import net.minecraft.class_9801;
import net.minecraft.class_291.class_8555;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3i;
import org.lwjgl.system.NativeResource;

public class HeatedCulledRenderRegion implements NativeResource {
   private Balloon balloon;
   private boolean built = false;
   private class_291 buffer;
   private class_243 origin;
   private final LevelAccelerator accelerator;

   public HeatedCulledRenderRegion(LevelAccelerator accelerator, Balloon balloon) {
      this.accelerator = accelerator;
      this.balloon = balloon;
   }

   public void render(Matrix4f modelView, Matrix4f projectionMatrix) {
      if (!this.built) {
         this.build();
      }

      if (this.buffer != null) {
         class_5944 shader = RenderSystem.getShader();

         assert shader != null;

         class_310 client = class_310.method_1551();
         ClientSubLevel subLevel = Sable.HELPER.getContainingClient(this.origin);
         class_243 globalOrigin = this.origin;
         Quaternionf globalOrientation = new Quaternionf();
         if (subLevel != null) {
            Pose3dc renderPose = subLevel.renderPose();
            globalOrigin = renderPose.transformPosition(globalOrigin);
            globalOrientation.set(renderPose.orientation());
         }

         class_243 relativePos = globalOrigin.method_1020(client.field_1773.method_19418().method_19326());
         Matrix4f modelViewMatrix = new Matrix4f(modelView)
            .setTranslation(0.0F, 0.0F, 0.0F)
            .translate((float)relativePos.field_1352, (float)relativePos.field_1351, (float)relativePos.field_1350)
            .rotate(globalOrientation);
         shader.method_60897(class_5596.field_27382, modelViewMatrix, projectionMatrix, client.method_22683());
         shader.method_34586();
         this.buffer.method_1353();
         this.buffer.method_35665();
         class_291.method_1354();
      }
   }

   public void build() {
      BoundingBox3ic bounds = this.balloon.getBounds();
      Vector3i minBlock = new Vector3i(bounds.minX(), bounds.minY(), bounds.minZ());
      Vector3i maxBlock = new Vector3i(bounds.maxX(), bounds.maxY(), bounds.maxZ());
      int gridSize = maxBlock.x() - minBlock.x() + 1;
      gridSize = Math.max(gridSize, maxBlock.y() - minBlock.y() + 1);
      gridSize = Math.max(gridSize, maxBlock.z() - minBlock.z() + 1);
      class_2338 originBlock = new class_2338(minBlock.x(), minBlock.y(), minBlock.z());
      this.origin = class_243.method_24954(originBlock);
      SimpleCulledRenderRegionBuilder builder = this.createMeshBuilder(gridSize);
      BalloonLayerGraph graph = this.balloon.getGraph();

      for (int y = graph.getMinY(); y <= graph.getMaxY(); y++) {
         for (BalloonLayerData layer : graph.getLayersAtY(y)) {
            Iterator<class_2338> layerBlocks = layer.blockIterator();

            while (layerBlocks.hasNext()) {
               class_2338 blockPos = layerBlocks.next();
               builder.add(
                  blockPos.method_10263() - originBlock.method_10263(),
                  blockPos.method_10264() - originBlock.method_10264(),
                  blockPos.method_10260() - originBlock.method_10260()
               );
            }
         }
      }

      builder.buildNoGreedy();
      class_287 bufferBuilder = class_289.method_1348().method_60827(class_5596.field_27382, this.getVertexFormat());
      builder.render(new Matrix4f(), bufferBuilder);
      this.balloon = null;
      class_9801 builtData = bufferBuilder.method_60794();
      if (builtData != null) {
         this.buffer = new class_291(class_8555.field_44793);
         this.buffer.method_1353();
         this.buffer.method_1352(builtData);
      } else {
         this.buffer = null;
      }

      this.built = true;
   }

   public class_243 getOrigin() {
      return this.origin;
   }

   public SimpleCulledRenderRegionBuilder createMeshBuilder(int gridSize) {
      return new HeatedCulledRenderRegionBuilder(class_2338.method_49638(this.getOrigin()), this.accelerator, gridSize);
   }

   public class_293 getVertexFormat() {
      return class_290.field_1577;
   }

   public void free() {
      if (this.built && this.buffer != null) {
         this.buffer.close();
      }
   }
}
