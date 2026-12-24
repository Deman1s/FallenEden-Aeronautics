package dev.simulated_team.simulated.mixin.ponder;

import com.llamalad7.mixinextras.sugar.Local;
import dev.simulated_team.simulated.mixin_interface.ponder.PonderSceneExtension;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.PonderScene.SceneTransform;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({SceneTransform.class})
public abstract class PonderSceneTransformMixin {
   @Redirect(
      method = {"apply(Lnet/minecraft/class_4587;F)Lnet/minecraft/class_4587;"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/createmod/ponder/foundation/PonderScene;scaleFactor:F"
      )}
   )
   private float interpolateScaleFactor(PonderScene instance, @Local(argsOnly = true) float pt) {
      return ((PonderSceneExtension)instance).simulated$getScale(pt);
   }

   @Redirect(
      method = {"apply(Lnet/minecraft/class_4587;F)Lnet/minecraft/class_4587;"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/createmod/ponder/foundation/PonderScene;yOffset:F"
      )}
   )
   private float interpolateYOffset(PonderScene instance, @Local(argsOnly = true) float pt) {
      return ((PonderSceneExtension)instance).simulated$getYOffset(pt);
   }
}
