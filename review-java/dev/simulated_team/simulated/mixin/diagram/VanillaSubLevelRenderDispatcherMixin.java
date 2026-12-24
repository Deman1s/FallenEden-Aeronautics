package dev.simulated_team.simulated.mixin.diagram;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.sublevel.render.dispatcher.VanillaSubLevelRenderDispatcher;
import dev.simulated_team.simulated.util.SimpleSubLevelGroupRenderer;
import net.minecraft.class_5944;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({VanillaSubLevelRenderDispatcher.class})
public class VanillaSubLevelRenderDispatcherMixin {
   @WrapOperation(
      method = {"renderSectionLayer(Ljava/lang/Iterable;Lnet/minecraft/class_1921;Lnet/minecraft/class_5944;DDDLorg/joml/Matrix4f;Lorg/joml/Matrix4f;F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ldev/ryanhcode/sable/sublevel/render/dispatcher/VanillaSubLevelRenderDispatcher;setupDynamicEffects(Lnet/minecraft/class_5944;ZZ)V",
         ordinal = 0
      )}
   )
   private void simulated$overrideNormalLighting(class_5944 shader, boolean onSubLevel, boolean upload, Operation<Void> original) {
      if (SimpleSubLevelGroupRenderer.RENDERING_SIMPLE) {
         original.call(new Object[]{shader, false, upload});
      } else {
         original.call(new Object[]{shader, onSubLevel, upload});
      }
   }
}
