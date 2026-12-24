package falleneden.aero.compat.mixin.client;

import com.mojang.blaze3d.systems.RenderSystem;
import falleneden.aero.compat.event.client.FogEvents;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_758;
import net.minecraft.class_758.class_4596;
import net.minecraft.class_758.class_7285;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Environment(EnvType.CLIENT)
@Mixin({class_758.class})
public abstract class FogRendererMixin {
   @Shadow
   private static float field_4034;
   @Shadow
   private static float field_4033;
   @Shadow
   private static float field_4032;

   @ModifyArgs(
      method = {"setupColor"},
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;clearColor(FFFF)V",
         remap = false
      )
   )
   private static void modifyFogColors(Args args, class_4184 camera, float partialTicks, class_638 level, int renderDistanceChunks, float bossColorModifier) {
      FogEvents.ColorData data = new FogEvents.ColorData(camera, field_4034, field_4033, field_4032);
      ((FogEvents.SetColor)FogEvents.SET_COLOR.invoker()).setColor(data, partialTicks);
      field_4034 = data.getRed();
      field_4033 = data.getGreen();
      field_4032 = data.getBlue();
   }

   @Inject(
      method = {"setupFog"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void setupFog(class_4184 camera, class_4596 fogType, float viewDistance, boolean thickFog, float tickDelta, CallbackInfo ci) {
      float density = ((FogEvents.SetDensity)FogEvents.SET_DENSITY.invoker()).setDensity(camera, 0.1F);
      if (density != 0.1F) {
         RenderSystem.setShaderFogStart(-8.0F);
         RenderSystem.setShaderFogEnd(density * 0.5F);
         ci.cancel();
      }
   }

   @Inject(
      method = {"setupFog"},
      at = {@At("TAIL")},
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   private static void fogRenderEvent(
      class_4184 camera,
      class_4596 fogMode,
      float viewDistance,
      boolean thickFog,
      float partialTick,
      CallbackInfo ci,
      class_5636 fogType,
      class_1297 entity,
      class_7285 fogData
   ) {
      FogEvents.FogData data = new FogEvents.FogData(fogData.field_38340, fogData.field_38341, fogData.field_38342);
      if (((FogEvents.RenderFog)FogEvents.RENDER_FOG.invoker())
         .onFogRender(fogMode, fogType, camera, partialTick, viewDistance, fogData.field_38340, fogData.field_38341, fogData.field_38342, data)) {
         RenderSystem.setShaderFogStart(data.getNearPlaneDistance());
         RenderSystem.setShaderFogEnd(data.getFarPlaneDistance());
         RenderSystem.setShaderFogShape(data.getFogShape());
      }
   }
}
