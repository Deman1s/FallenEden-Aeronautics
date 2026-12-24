package dev.simulated_team.simulated.mixin.hold_interaction;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.equipment.goggles.GoggleOverlayRenderer;
import dev.simulated_team.simulated.index.SimClickInteractions;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({GoggleOverlayRenderer.class})
public class GoggleOverlayRendererMixin {
   @Shadow(
      remap = false
   )
   public static int hoverTicks;

   @Inject(
      method = {"renderOverlay(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_3532;method_15363(FFF)F",
         shift = Shift.BEFORE,
         remap = true
      )},
      remap = false
   )
   private static void decrementRenderTicks(CallbackInfo ci) {
      if (SimClickInteractions.STEERING_WHEEL_MANAGER.isActive()) {
         hoverTicks = class_3532.method_15340(hoverTicks - 2, 0, 24);
      }
   }

   @WrapOperation(
      method = {"renderOverlay(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_3532;method_15363(FFF)F",
         remap = true
      )},
      remap = false
   )
   private static float fixPartialTicks(float var0, float var1, float var2, Operation var3, @Local(argsOnly = true) class_9779 var4) {
      return SimClickInteractions.STEERING_WHEEL_MANAGER.isActive()
         ? class_3532.method_15363(hoverTicks - var4.method_60637(false), 0.0F, 24.0F) / 24.0F
         : (Float)var3.call(new Object[]{var0, var1, var2});
   }

   @Inject(
      method = {"renderOverlay(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_3532;method_15363(FFF)F",
         remap = true
      )},
      remap = false,
      cancellable = true
   )
   private static void dontRenderTheText(class_332 var0, class_9779 var1, CallbackInfo var2) {
      if (hoverTicks - var1.method_60637(false) <= 0.0F) {
         var2.cancel();
      }
   }
}
