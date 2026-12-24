package dev.eriksonn.aeronautics.mixin.render.vanilla;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import dev.eriksonn.aeronautics.content.blocks.levitite.LevititeShaderManager;
import dev.eriksonn.aeronautics.index.client.AeroRenderTypes;
import javax.annotation.Nullable;
import net.minecraft.class_1921;
import net.minecraft.class_284;
import net.minecraft.class_310;
import net.minecraft.class_5944;
import net.minecraft.class_638;
import net.minecraft.class_761;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_761.class},
   priority = 990
)
public class LevelRendererMixin {
   @Shadow
   @Nullable
   private class_638 field_4085;

   @Inject(
      method = {"method_3251(Lnet/minecraft/class_1921;DDDLorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_5944;method_34586()V",
         shift = Shift.AFTER
      )}
   )
   public void aeronautics$setupLevititeShaders(
      class_1921 renderType,
      double x,
      double y,
      double z,
      Matrix4f frustrumMatrix,
      Matrix4f projectionMatrix,
      CallbackInfo ci,
      @Local class_5944 shaderinstance,
      @Local LocalBooleanRef flag1
   ) {
      if (renderType == AeroRenderTypes.levititeGhosts()) {
         flag1.set(false);
      } else if (renderType == AeroRenderTypes.levitite()) {
         class_284 time = shaderinstance.method_34582("time");
         if (time != null) {
            long ticks = this.field_4085.method_8510();
            float pt = class_310.method_1551().method_60646().method_60637(true);
            ticks %= 100000L;
            time.method_1251((float)ticks + pt);
         }

         LevititeShaderManager.prepareShaderForWorld(shaderinstance, x, y, z);
      }
   }

   @Inject(
      method = {"method_3251(Lnet/minecraft/class_1921;DDDLorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"},
      at = {@At("TAIL")}
   )
   public void aeronautics$cleanupLevititeShaders(
      class_1921 renderType,
      double x,
      double y,
      double z,
      Matrix4f frustrumMatrix,
      Matrix4f projectionMatrix,
      CallbackInfo ci,
      @Local class_5944 shaderinstance
   ) {
      if (renderType == AeroRenderTypes.levitite()) {
         LevititeShaderManager.prepareShaderForWorld(shaderinstance, x, y, z);
      }
   }
}
