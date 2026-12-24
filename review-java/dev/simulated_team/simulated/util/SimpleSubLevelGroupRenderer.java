package dev.simulated_team.simulated.util;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.BoundingBox3d;
import dev.ryanhcode.sable.mixinhelpers.sublevel_render.vanilla.VanillaSubLevelBlockEntityRenderer;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.render.dispatcher.SubLevelRenderDispatcher;
import dev.ryanhcode.sable.sublevel.render.vanilla.VanillaSingleSubLevelRenderData;
import dev.simulated_team.simulated.mixin_interface.diagram.LightTextureExtension;
import foundry.veil.api.client.render.CameraMatrices;
import foundry.veil.api.client.render.VeilRenderSystem;
import foundry.veil.api.client.render.framebuffer.AdvancedFbo;
import foundry.veil.impl.client.render.perspective.LevelPerspectiveCamera;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Collection;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1921;
import net.minecraft.class_308;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5944;
import net.minecraft.class_638;
import net.minecraft.class_757;
import net.minecraft.class_765;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Quaternionf;
import org.joml.Vector3d;

public class SimpleSubLevelGroupRenderer {
   private static final LevelPerspectiveCamera CAMERA = new LevelPerspectiveCamera();
   private static final Matrix4f TRANSFORM = new Matrix4f();
   private static final Matrix4f BACKUP_PROJECTION = new Matrix4f();
   private static final CameraMatrices BACKUP_CAMERA_MATRICES = new CameraMatrices();
   public static boolean RENDERING_SIMPLE = false;

   public static Collection<ClientSubLevel> getRenderedChain(ClientSubLevel subLevel) {
      ObjectOpenHashSet<ClientSubLevel> visited = new ObjectOpenHashSet();
      ObjectOpenHashSet<ClientSubLevel> frontier = new ObjectOpenHashSet();
      frontier.add(subLevel);

      while (!frontier.isEmpty()) {
         ClientSubLevel current = (ClientSubLevel)frontier.iterator().next();
         frontier.remove(current);
         visited.add(current);

         for (SubLevel neighbor : Sable.HELPER.getAllIntersecting(current.getLevel(), new BoundingBox3d(current.boundingBox()))) {
            ClientSubLevel serverNeighbor = (ClientSubLevel)neighbor;
            if (!visited.contains(serverNeighbor)) {
               frontier.add(serverNeighbor);
            }
         }
      }

      return visited;
   }

   public static void renderChain(
      SubLevel subLevel, AdvancedFbo fbo, Matrix4f modelView, Matrix4f projectionMat, Vector3d cameraPosition, Quaternionf orientation, float partialTicks
   ) {
      ClientSubLevel clientSubLevel = (ClientSubLevel)subLevel;
      class_638 level = clientSubLevel.getLevel();
      Collection<ClientSubLevel> subLevels = getRenderedChain(clientSubLevel);
      renderGroup(level, subLevels, fbo, modelView, projectionMat, cameraPosition, orientation, partialTicks, true);
   }

   public static void renderGroup(
      class_638 level,
      Collection<ClientSubLevel> subLevels,
      AdvancedFbo fbo,
      Matrix4f modelView,
      Matrix4f projectionMat,
      Vector3d cameraPosition,
      Quaternionf orientation,
      float partialTicks,
      boolean renderPlayers
   ) {
      class_4598 bufferSource = class_310.method_1551().method_22940().method_23000();
      bufferSource.method_22993();
      if (subLevels.isEmpty()) {
         AdvancedFbo.unbind();
      } else {
         class_310 minecraft = class_310.method_1551();
         class_757 gameRenderer = minecraft.field_1773;
         class_765 lightTexture = gameRenderer.method_22974();
         VanillaSubLevelBlockEntityRenderer beRenderer = new VanillaSubLevelBlockEntityRenderer(
            minecraft.method_31975(), minecraft.method_22940(), new Long2ObjectOpenHashMap()
         );
         CAMERA.setup(cameraPosition, null, minecraft.field_1687, orientation, 0.0F);
         class_4587 poseStack = new class_4587();
         poseStack.method_34425(TRANSFORM.set(modelView));
         poseStack.method_22907(CAMERA.method_23767());
         BACKUP_PROJECTION.set(RenderSystem.getProjectionMatrix());
         gameRenderer.method_22709(TRANSFORM.set(projectionMat));
         CameraMatrices matrices = VeilRenderSystem.renderer().getCameraMatrices();
         matrices.backup(BACKUP_CAMERA_MATRICES);
         Matrix4fStack matrix4fstack = RenderSystem.getModelViewStack();
         matrix4fstack.pushMatrix();
         matrix4fstack.identity();
         matrix4fstack.mul(poseStack.method_23760().method_23761());
         RenderSystem.applyModelViewMatrix();
         AdvancedFbo drawFbo = VeilRenderSystem.renderer().getDynamicBufferManger().getDynamicFbo(fbo);
         drawFbo.bind(true);

         try {
            class_308.method_1452();
            ((LightTextureExtension)lightTexture).simulated$makeDiagramLightTexture(0.65F);
            RENDERING_SIMPLE = true;

            for (class_1921 layer : class_1921.method_22720()) {
               layer.method_23516();
               class_5944 shader = RenderSystem.getShader();
               shader.method_60897(class_5596.field_27382, RenderSystem.getModelViewMatrix(), projectionMat, minecraft.method_22683());
               shader.method_34586();
               SubLevelRenderDispatcher.get()
                  .renderSectionLayer(
                     subLevels,
                     layer,
                     shader,
                     cameraPosition.x,
                     cameraPosition.y,
                     cameraPosition.z,
                     RenderSystem.getModelViewMatrix(),
                     projectionMat,
                     partialTicks
                  );
               class_4588 consumer = bufferSource.getBuffer(layer);

               for (ClientSubLevel sublevel : subLevels) {
                  if (sublevel.getRenderData() instanceof VanillaSingleSubLevelRenderData singleRenderData) {
                     singleRenderData.renderSingleBlock(layer, consumer, modelView, cameraPosition.x, cameraPosition.y, cameraPosition.z);
                  }
               }

               bufferSource.method_22994(layer);
               shader.method_34585();
               layer.method_23518();
            }

            ((LightTextureExtension)lightTexture).simulated$makeDiagramLightTexture(1.0F);
            RENDERING_SIMPLE = false;
            SubLevelRenderDispatcher.get().renderBlockEntities(subLevels, beRenderer, cameraPosition.x, cameraPosition.y, cameraPosition.z, partialTicks);

            for (ClientSubLevel entitySubLevel : subLevels) {
               List<class_1297> entities = level.method_18467(class_1297.class, entitySubLevel.getPlot().getBoundingBox().toAABB().method_1014(16.0));
               class_4587 entityPoseStack = new class_4587();
               entityPoseStack.method_22903();
               entityPoseStack.method_34425(TRANSFORM.set(modelView));

               for (class_1297 entity : entities) {
                  if ((Sable.HELPER.getContaining(entity) == entitySubLevel || Sable.HELPER.getTrackingOrVehicleSubLevel(entity) == entitySubLevel)
                     && (renderPlayers || !(entity instanceof class_1657))) {
                     float partialTick = minecraft.method_60646().method_60637(!level.method_54719().method_54746(entity));
                     minecraft.field_1769
                        .method_22977(entity, cameraPosition.x, cameraPosition.y, cameraPosition.z, partialTick, entityPoseStack, bufferSource);
                  }
               }

               entityPoseStack.method_22909();
            }

            bufferSource.method_22993();
         } finally {
            if (level.method_28103().method_29993()) {
               class_308.method_1452();
            } else {
               class_308.method_27869();
            }

            matrices.restore(BACKUP_CAMERA_MATRICES);
            matrix4fstack.popMatrix();
            RenderSystem.applyModelViewMatrix();
            gameRenderer.method_22709(BACKUP_PROJECTION);
            AdvancedFbo.unbind();
            lightTexture.method_3313(partialTicks);
         }
      }
   }
}
