package dev.simulated_team.simulated.content.end_sea;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.simulated_team.simulated.Simulated;
import foundry.veil.api.client.render.VeilRenderSystem;
import foundry.veil.api.client.render.framebuffer.AdvancedFbo;
import foundry.veil.api.client.render.shader.program.ShaderProgram;
import foundry.veil.api.client.render.shader.uniform.ShaderUniform;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_293;
import net.minecraft.class_296;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_757;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Vector3dc;

public class EndSeaRenderer {
   private static final class_2960 SHADER = Simulated.path("end_sea");
   private static final int LAYER_COUNT = 48;
   private static final class_293 FORMAT = class_293.method_60833()
      .method_60842("Position", class_296.field_52107)
      .method_60842("Color", class_296.field_52108)
      .method_60842("UV0", class_296.field_52109)
      .method_60842("UV2", class_296.field_52112)
      .method_60840();
   private static final class_243[] LAYER_COLORS = new class_243[]{
      new class_243(0.022087, 0.098399, 0.110818),
      new class_243(0.011892, 0.095924, 0.089485),
      new class_243(0.027636, 0.101689, 0.100326),
      new class_243(0.046564, 0.109883, 0.114838),
      new class_243(0.064901, 0.117696, 0.097189),
      new class_243(0.063761, 0.086895, 0.123646),
      new class_243(0.084817, 0.111994, 0.16638),
      new class_243(0.097489, 0.15412, 0.091064),
      new class_243(0.106152, 0.131144, 0.195191),
      new class_243(0.097721, 0.110188, 0.187229),
      new class_243(0.133516, 0.138278, 0.148582),
      new class_243(0.070006, 0.243332, 0.235792),
      new class_243(0.196766, 0.142899, 0.214696),
      new class_243(0.047281, 0.315338, 0.32197),
      new class_243(0.204675, 0.39001, 0.302066),
      new class_243(0.080955, 0.314821, 0.661491)
   };

   public static void tick() {
   }

   public static void render(class_4184 camera, class_757 gameRenderer) {
      class_310 minecraft = class_310.method_1551();
      EndSeaPhysics physics = EndSeaPhysicsData.of(minecraft.field_1687);
      if (physics != null && !EndSeaShadowRenderer.renderingShadowMap()) {
         renderLayers(physics, camera);
      }
   }

   private static void renderLayers(EndSeaPhysics physics, class_4184 camera) {
      class_310 minecraft = class_310.method_1551();
      ShaderProgram shader = VeilRenderSystem.setShader(SHADER);
      shader.bind();
      shader.setDefaultUniforms(class_5596.field_27382);
      AdvancedFbo shadowBuffer = EndSeaShadowRenderer.getShadowsFramebuffer();
      shader.setTexture("ShadowDepthSampler", 3553, shadowBuffer.getDepthTextureAttachment().method_4624());
      shader.setTexture("ShadowStrengthSampler", 3553, shadowBuffer.getColorTextureAttachment(0).method_4624());
      class_287 builder = class_289.method_1348().method_60827(class_5596.field_27382, FORMAT);

      for (int i = 0; i < LAYER_COLORS.length; i++) {
         LAYER_COLORS[i] = LAYER_COLORS[i].method_35590(LAYER_COLORS[i].method_1029(), 1.0);
      }

      Vector3dc renderOrigin = EndSeaShadowRenderer.getLastRenderOrigin();
      class_4587 poseStack = new class_4587();
      poseStack.method_22904(renderOrigin.x() - camera.method_19326().field_1352, 0.0, renderOrigin.z() - camera.method_19326().field_1350);
      poseStack.method_22905(128.0F, 1.0F, 128.0F);
      poseStack.method_22904(0.0, physics.startY() - camera.method_19326().field_1351, 0.0);
      ShaderUniform volumeSize = shader.getUniform("ShadowVolumeSize");
      if (volumeSize != null) {
         volumeSize.setFloat(128.0F);
      }

      ShaderUniform startY = shader.getUniform("StartY");
      if (startY != null) {
         startY.setFloat((float)physics.startY());
      }

      class_746 player = minecraft.field_1724;
      float renderTime = player.field_6012 + minecraft.method_60646().method_60637(false);

      for (int i = 0; i < 48; i++) {
         class_243 layer = LAYER_COLORS[i % LAYER_COLORS.length];
         float yCoord = -i / 2.0F;
         float uvScale = 10.24F;
         float uvShift = (float)class_3532.method_15385(renderTime / 2000.0) + (float)(renderOrigin.z() / 128.0 * 10.24F / 2.0);
         float parallelUVShift = (float)((float)(layer.field_1352 + layer.field_1351) + renderOrigin.x() / 128.0 * 10.24F / 2.0);
         float alpha = 1.0F;
         Matrix4f pose = poseStack.method_23760().method_23761();
         builder.method_22918(pose, -1.0F, yCoord, -1.0F)
            .method_22915((float)layer.field_1352, (float)layer.field_1351, (float)layer.field_1350, 1.0F)
            .method_22913(0.0F + parallelUVShift, 0.0F + uvShift)
            .method_22921(0, 0);
         builder.method_22918(pose, 1.0F, yCoord, -1.0F)
            .method_22915((float)layer.field_1352, (float)layer.field_1351, (float)layer.field_1350, 1.0F)
            .method_22913(10.24F + parallelUVShift, 0.0F + uvShift)
            .method_22921(1, 0);
         builder.method_22918(pose, 1.0F, yCoord, 1.0F)
            .method_22915((float)layer.field_1352, (float)layer.field_1351, (float)layer.field_1350, 1.0F)
            .method_22913(10.24F + parallelUVShift, 10.24F + uvShift)
            .method_22921(1, 1);
         builder.method_22918(pose, -1.0F, yCoord, 1.0F)
            .method_22915((float)layer.field_1352, (float)layer.field_1351, (float)layer.field_1350, 1.0F)
            .method_22913(0.0F + parallelUVShift, 10.24F + uvShift)
            .method_22921(0, 1);
      }

      RenderSystem.disableCull();
      RenderSystem.enableDepthTest();
      RenderSystem.depthMask(false);
      RenderSystem.enableBlend();
      RenderSystem.blendFuncSeparate(class_4535.SRC_ALPHA, class_4534.ONE, class_4535.ONE, class_4534.ONE);
      class_286.method_43433(builder.method_60800());
      ShaderProgram.unbind();
      RenderSystem.disableBlend();
      RenderSystem.defaultBlendFunc();
      RenderSystem.disableDepthTest();
      RenderSystem.enableCull();
      RenderSystem.depthMask(true);
   }
}
