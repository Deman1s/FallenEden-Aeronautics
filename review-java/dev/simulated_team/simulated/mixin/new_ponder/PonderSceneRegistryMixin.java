package dev.simulated_team.simulated.mixin.new_ponder;

import dev.simulated_team.simulated.ponder.new_ponder_tooltip.NewPonderTooltipManager;
import java.util.List;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.registration.PonderSceneRegistry;
import net.minecraft.class_2960;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({PonderSceneRegistry.class})
public class PonderSceneRegistryMixin {
   @Inject(
      method = {"compile(Lnet/minecraft/class_2960;)Ljava/util/List;"},
      at = {@At("RETURN")}
   )
   private void simulated$compile(class_2960 id, CallbackInfoReturnable<List<PonderScene>> cir) {
      List<PonderScene> scenes = (List<PonderScene>)cir.getReturnValue();
      if (scenes != null && !scenes.isEmpty()) {
         NewPonderTooltipManager.setSceneWatched(scenes.getFirst().getId());
      }
   }
}
