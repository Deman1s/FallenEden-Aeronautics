package dev.simulated_team.simulated.mixin.hold_interaction;

import com.llamalad7.mixinextras.sugar.Local;
import dev.simulated_team.simulated.events.SimulatedCommonClientEvents;
import dev.simulated_team.simulated.util.SimDistUtil;
import dev.simulated_team.simulated.util.click_interactions.InteractCallback;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public class MouseHandlerMixin {
   @Inject(
      method = {"method_1606(D)V"},
      cancellable = true,
      at = {@At(
         value = "INVOKE",
         shift = Shift.BEFORE,
         target = "Lnet/minecraft/class_746;method_5872(DD)V"
      )}
   )
   private void simulated$turnPlayer(double d, CallbackInfo ci, @Local(index = 3) double yaw, @Local(index = 5) double pitch, @Local(index = 13) int invert) {
      if (SimDistUtil.getClientPlayer() != null && !SimDistUtil.getClientPlayer().method_7325()) {
         InteractCallback.Result status = SimulatedCommonClientEvents.onMouseMove(yaw, pitch * invert);
         if (status.cancelled()) {
            ci.cancel();
         }
      }
   }

   @Inject(
      method = {"method_1601(JIII)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_18506()Lnet/minecraft/class_4071;",
         ordinal = 0
      )},
      cancellable = true
   )
   private void simulated$preOnPress(
      long windowPointer,
      int button,
      int action,
      int modifiers,
      CallbackInfo ci,
      @Local(ordinal = 1,argsOnly = true) int i,
      @Local(argsOnly = true,ordinal = 0) long l
   ) {
      if (SimDistUtil.getClientPlayer() != null && !SimDistUtil.getClientPlayer().method_7325()) {
         InteractCallback.Result status = SimulatedCommonClientEvents.onBeforeMouseInput(InteractCallback.Input.mouse(button), modifiers, action);
         if (status.cancelled()) {
            ci.cancel();
         }
      }
   }

   @Inject(
      method = {"method_1598(JDD)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_18506()Lnet/minecraft/class_4071;",
         ordinal = 0
      )},
      cancellable = true
   )
   private void simulated$preOnScroll(long l, double d, double e, CallbackInfo ci, @Local(ordinal = 3) double deltaX, @Local(ordinal = 4) double deltaY) {
      if (SimDistUtil.getClientPlayer() != null && !SimDistUtil.getClientPlayer().method_7325()) {
         InteractCallback.Result status = SimulatedCommonClientEvents.onMouseScroll(deltaX, deltaY);
         if (status.cancelled()) {
            ci.cancel();
         }
      }
   }
}
