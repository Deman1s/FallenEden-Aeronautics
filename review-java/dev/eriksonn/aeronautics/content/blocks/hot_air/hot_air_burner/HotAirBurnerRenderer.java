package dev.eriksonn.aeronautics.content.blocks.hot_air.hot_air_burner;

import com.mojang.blaze3d.systems.RenderSystem;
import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.index.AeroPartialModels;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.util.SimColors;
import foundry.veil.api.client.render.VeilRenderSystem;
import foundry.veil.api.client.render.shader.program.ShaderProgram;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.createmod.ponder.api.level.PonderLevel;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_7833;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_5614.class_5615;
import org.joml.Matrix4f;

public class HotAirBurnerRenderer extends SmartBlockEntityRenderer<HotAirBurnerBlockEntity> {
   private static final class_2960 BURNER_FLAME_SHADER = Aeronautics.path("burner_flame");

   public HotAirBurnerRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(HotAirBurnerBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      super.renderSafe(be, partialTicks, ms, buffer, light, overlay);
      float signalStrength = Math.max(0.0F, be.getSignalStrength() / 15.0F);
      SuperByteBuffer indicator = CachedBuffers.partial(AeroPartialModels.HOT_AIR_BURNER_INDICATOR, be.method_11010());
      class_4588 vb = buffer.getBuffer(class_1921.method_23579());
      ms.method_22903();
      ms.method_46416(0.5F, 0.5F, 0.5F);
      ms.method_22905(1.002F, 1.002F, 1.002F);
      ms.method_46416(-0.5F, -0.5F, -0.5F);
      indicator.light(light).color(SimColors.redstone(signalStrength)).renderInto(ms, vb);
      ms.method_22909();
      if (!(signalStrength <= 0.0)) {
         ms.method_22903();

         try {
            ms.method_22904(-0.5, 0.35, 0.5);
            class_2338 pos = be.method_11016();
            class_243 center = pos.method_46558();
            class_310 minecraft = class_310.method_1551();
            class_243 camera = center.method_1031(0.0, 1.0, 1.0);
            if (be.method_10997() instanceof PonderLevel) {
               if (minecraft.method_1560() != null) {
                  camera = minecraft.method_1560().method_30950(partialTicks);
               } else if (minecraft.field_1773 != null && minecraft.field_1773.method_19418() != null) {
                  camera = minecraft.field_1773.method_19418().method_19326();
               }
            } else if (minecraft.field_1773 != null && minecraft.field_1773.method_19418() != null) {
               camera = minecraft.field_1773.method_19418().method_19326();
            }

            SubLevel sublevel = Sable.HELPER.getContaining(be);
            if (sublevel != null) {
               camera = sublevel.logicalPose().transformPositionInverse(camera);
            }

            float angle = (float)Math.atan2(camera.method_10215() - center.method_10215(), camera.method_10216() - center.method_10216());
            HotAirBurnerBlock.Variant variant = (HotAirBurnerBlock.Variant)be.method_11010().method_11654(HotAirBurnerBlock.VARIANT);
            float palette = variant == HotAirBurnerBlock.Variant.FIRE ? 0.25F : 0.75F;
            ShaderProgram shader = VeilRenderSystem.setShader(BURNER_FLAME_SHADER);
            if (shader != null) {
               float flameRenderTime = (float)class_3532.method_16436(partialTicks, be.lastRenderTime, be.renderTime) + be.getTimeOffset();
               shader.getUniformSafe("FlameRenderTime").setFloat(flameRenderTime);
               shader.getUniformSafe("Intensity").setFloat(be.getFlameIntensity(partialTicks));
               shader.getUniformSafe("Palette").setFloat(palette);
               ms.method_49278(class_7833.field_40716.rotation((float)(-angle + (Math.PI / 2))), 1.0F, 0.0F, 0.0F);
               renderFlame(ms);
            }
         } finally {
            ms.method_22909();
         }
      }
   }

   private static void renderFlame(class_4587 poseStack) {
      float size = 2.0F;
      class_287 builder = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1585);
      RenderSystem.enableDepthTest();
      RenderSystem.disableCull();
      Matrix4f pose = poseStack.method_23760().method_23761();
      builder.method_22918(pose, 0.0F, 0.0F, 0.0F).method_22913(0.0F, 1.0F);
      builder.method_22918(pose, 2.0F, 0.0F, 0.0F).method_22913(1.0F, 1.0F);
      builder.method_22918(pose, 2.0F, 2.0F, 0.0F).method_22913(1.0F, 0.0F);
      builder.method_22918(pose, 0.0F, 2.0F, 0.0F).method_22913(0.0F, 0.0F);
      class_286.method_43433(builder.method_60800());
      RenderSystem.disableDepthTest();
      RenderSystem.enableCull();
   }
}
