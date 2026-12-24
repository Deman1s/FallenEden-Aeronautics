package dev.eriksonn.aeronautics.mixin.render.iris;

import dev.eriksonn.aeronautics.index.client.AeroRenderTypes;
import net.irisshaders.iris.pipeline.WorldRenderingPhase;
import net.minecraft.class_1921;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({WorldRenderingPhase.class})
public class WorldRenderingPhaseMixin {
   @Inject(
      method = {"fromTerrainRenderType"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1921;method_29997()Lnet/minecraft/class_1921;"
      )},
      cancellable = true
   )
   private static void aeronautics$injectMaterialMapping(class_1921 layer, CallbackInfoReturnable<WorldRenderingPhase> cir) {
      if (layer == AeroRenderTypes.levitite()) {
         cir.setReturnValue(WorldRenderingPhase.NONE);
      } else if (layer == AeroRenderTypes.levititeGhosts()) {
         cir.setReturnValue(WorldRenderingPhase.NONE);
      }
   }
}
