package dev.simulated_team.simulated.mixin.hold_interaction;

import dev.simulated_team.simulated.events.SimulatedCommonClientEvents;
import dev.simulated_team.simulated.util.SimDistUtil;
import dev.simulated_team.simulated.util.click_interactions.InteractCallback;
import net.minecraft.class_309;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_309.class})
public class KeyboardHandlerMixin {
   @Shadow
   @Final
   private class_310 field_1678;

   @Inject(
      method = {"method_1466(JIIII)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_310;field_1755:Lnet/minecraft/class_437;",
         ordinal = 0,
         opcode = 180
      )},
      cancellable = true
   )
   private void simulated$preOnPress(long windowPointer, int key, int scanCode, int action, int modifiers, CallbackInfo ci) {
      if (this.field_1678.field_1755 == null && SimDistUtil.getClientPlayer() != null && !SimDistUtil.getClientPlayer().method_7325()) {
         InteractCallback.Result status = SimulatedCommonClientEvents.onBeforeMouseInput(InteractCallback.Input.key(key, scanCode), modifiers, action);
         if (status.cancelled()) {
            ci.cancel();
         }
      }
   }
}
