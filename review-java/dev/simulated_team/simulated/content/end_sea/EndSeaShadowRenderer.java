package dev.simulated_team.simulated.content.end_sea;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.BoundingBox3d;
import dev.ryanhcode.sable.companion.math.BoundingBox3dc;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.void_anchor.VoidAnchorBlockEntity;
import dev.simulated_team.simulated.util.SimpleSubLevelGroupRenderer;
import foundry.veil.api.client.render.MatrixStack;
import foundry.veil.api.client.render.VeilRenderSystem;
import foundry.veil.api.client.render.framebuffer.AdvancedFbo;
import foundry.veil.api.client.render.post.PostPipeline;
import foundry.veil.api.client.render.post.PostProcessingManager;
import foundry.veil.api.event.VeilRenderLevelStageEvent.Stage;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.List;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4604;
import net.minecraft.class_5944;
import net.minecraft.class_638;
import net.minecraft.class_757;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4597.class_4598;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class EndSeaShadowRenderer {
   public static final float SHADOW_VOLUME_RADIUS = 128.0F;
   private static final Matrix4f PROJECTION_MAT = new Matrix4f();
   private static final Vector3d SHADOW_CAMERA_POSITION = new Vector3d();
   private static boolean isRenderingShadowMap = false;
   private static final ObjectArrayList<Vector3dc> voidAnchors = new ObjectArrayList();

   public static boolean isEnabled() {
      return true;
   }

   public static void renderShadowMap(
      Stage stage,
      class_761 levelRenderer,
      class_4598 bufferSource,
      MatrixStack matrixStack,
      Matrix4fc frustumMatrix,
      Matrix4fc projectionMatrix,
      int renderTick,
      class_9779 deltaTracker,
      class_4184 camera,
      class_4604 frustum
   ) {
      if (isEnabled() && stage == Stage.AFTER_LEVEL) {
         class_310 minecraft = class_310.method_1551();
         class_638 level = minecraft.field_1687;
         EndSeaPhysics physics = EndSeaPhysicsData.of(level);
         if (physics != null) {
            AdvancedFbo fbo = getShadowsFramebuffer();
            if (fbo != null) {
               float zNear = 0.5F;
               Matrix4f modelView = new Matrix4f();
               PROJECTION_MAT.identity().ortho(-128.0F, 128.0F, -128.0F, 128.0F, 0.5F, 128.0F);
               class_243 cameraPosition = camera.method_19326();
               class_243 shadowCameraPosition = new class_243(cameraPosition.field_1352, physics.startY() - 128.0, cameraPosition.field_1350);
               SHADOW_CAMERA_POSITION.set(JOMLConversion.toJOML(shadowCameraPosition));
               SHADOW_CAMERA_POSITION.set(Math.floor(SHADOW_CAMERA_POSITION.x), SHADOW_CAMERA_POSITION.y, Math.floor(SHADOW_CAMERA_POSITION.z));
               isRenderingShadowMap = true;
               Quaternionf orientation = new Quaternionf().rotateX((float) (-Math.PI / 2));
               BoundingBox3dc bounds = new BoundingBox3d(-3.0E7, -10000.0, -3.0E7, 3.0E7, 10000.0, 3.0E7);
               List<ClientSubLevel> clientSubLevelGroup = new ObjectArrayList();

               for (SubLevel subLevel : Sable.HELPER.getAllIntersecting(level, bounds)) {
                  clientSubLevelGroup.add((ClientSubLevel)subLevel);
               }

               fbo.bind(true);
               fbo.clear();
               SimpleSubLevelGroupRenderer.renderGroup(
                  level, clientSubLevelGroup, fbo, modelView, PROJECTION_MAT, SHADOW_CAMERA_POSITION, orientation, 8.0F, false
               );
               isRenderingShadowMap = false;
               PostProcessingManager post = VeilRenderSystem.renderer().getPostProcessingManager();
               PostPipeline pipeline = post.getPipeline(Simulated.path("spread_end_sea"));
               if (pipeline != null) {
                  for (int i = 0; i < 5; i++) {
                     post.runPipeline(pipeline, false);
                  }
               }
            }
         }
      }
   }

   public static void renderVoidAnchors(class_4184 camera) {
      if (!voidAnchors.isEmpty()) {
         class_310 minecraft = class_310.method_1551();
         RenderSystem.setShaderTexture(0, Simulated.path("textures/effects/cracks.png"));
         RenderSystem.setShader(class_757::method_34543);
         class_5944 shader = RenderSystem.getShader();
         if (shader != null) {
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            shader.method_60897(class_5596.field_27382, RenderSystem.getModelViewMatrix(), RenderSystem.getProjectionMatrix(), minecraft.method_22683());
            shader.method_34586();
            class_287 builder = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            Vector3d pos = new Vector3d();
            class_243 cameraPos = camera.method_19326();
            ObjectListIterator var6 = voidAnchors.iterator();

            while (var6.hasNext()) {
               Vector3dc voidAnchor = (Vector3dc)var6.next();
               float size = 60.0F;
               voidAnchor.sub(cameraPos.field_1352, cameraPos.field_1351, cameraPos.field_1350, pos);
               Matrix4f pose = new Matrix4f().translate((float)pos.x, (float)pos.y, (float)pos.z);
               builder.method_22918(pose, -60.0F, 0.0F, -60.0F).method_22913(0.0F, 0.0F).method_22915(0.5F, 0.0F, 0.0F, 1.0F);
               builder.method_22918(pose, 60.0F, 0.0F, -60.0F).method_22913(1.0F, 0.0F).method_22915(0.5F, 0.0F, 0.0F, 1.0F);
               builder.method_22918(pose, 60.0F, 0.0F, 60.0F).method_22913(1.0F, 1.0F).method_22915(0.5F, 0.0F, 0.0F, 1.0F);
               builder.method_22918(pose, -60.0F, 0.0F, 60.0F).method_22913(0.0F, 1.0F).method_22915(0.5F, 0.0F, 0.0F, 1.0F);
            }

            class_286.method_43433(builder.method_60800());
            RenderSystem.disableDepthTest();
            shader.method_34585();
            voidAnchors.clear();
         }
      }
   }

   @Nullable
   public static AdvancedFbo getShadowsFramebuffer() {
      return VeilRenderSystem.renderer().getFramebufferManager().getFramebuffer(Simulated.path("end_sea_shadows"));
   }

   public static boolean renderingShadowMap() {
      return isRenderingShadowMap;
   }

   public static Vector3dc getLastRenderOrigin() {
      return SHADOW_CAMERA_POSITION;
   }

   public static void addVoidAnchor(VoidAnchorBlockEntity voidAnchor) {
      voidAnchors.add(Sable.HELPER.projectOutOfSubLevel(voidAnchor.method_10997(), JOMLConversion.atCenterOf(voidAnchor.method_11016())));
   }
}
