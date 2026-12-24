package dev.simulated_team.simulated.mixin.conditional_display_target;

import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.api.behaviour.display.DisplayTarget;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkBlockEntity;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import dev.simulated_team.simulated.api.ConditionalDisplayTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({DisplayLinkBlockEntity.class})
public class DisplayLinkBlockEntityMixin {
   @Shadow(
      remap = false
   )
   public DisplayTarget activeTarget;

   @Inject(
      method = {"updateGatheredData()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/api/behaviour/display/DisplaySource;transferData(Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;Lcom/simibubi/create/api/behaviour/display/DisplayTarget;I)V",
         shift = Shift.BEFORE
      )},
      cancellable = true,
      remap = false
   )
   private void simulated$stopConditionalTransfer(CallbackInfo ci, @Local(name = {"context"}) DisplayLinkContext context) {
      if (this.activeTarget instanceof ConditionalDisplayTarget cdt && !cdt.allowsWriting(context)) {
         ci.cancel();
      }
   }
}
