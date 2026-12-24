package dev.simulated_team.simulated.mixin.handle;

import dev.simulated_team.simulated.index.SimClickInteractions;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_746.class})
public class LocalPlayerMixin {
   @Inject(
      method = {"method_20303()Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void simulated$alwaysMovingSlowly(CallbackInfoReturnable<Boolean> cir) {
      if (SimClickInteractions.HANDLE_HANDLER.isActive() && SimClickInteractions.HANDLE_HANDLER.isMovingSubLevel()) {
         cir.setReturnValue(true);
      }
   }
}
