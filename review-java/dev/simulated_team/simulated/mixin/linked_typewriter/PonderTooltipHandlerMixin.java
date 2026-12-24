package dev.simulated_team.simulated.mixin.linked_typewriter;

import net.createmod.ponder.foundation.PonderTooltipHandler;
import net.minecraft.class_124;
import net.minecraft.class_5250;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({PonderTooltipHandler.class})
public class PonderTooltipHandlerMixin {
   @Redirect(
      method = {"makeProgressBar(F)Lnet/minecraft/class_2561;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_5250;method_27692(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;",
         ordinal = 0
      )}
   )
   private static class_5250 dontBreakMutabilityContracts(class_5250 instance, class_124 format) {
      return instance.method_27661().method_27692(format);
   }
}
