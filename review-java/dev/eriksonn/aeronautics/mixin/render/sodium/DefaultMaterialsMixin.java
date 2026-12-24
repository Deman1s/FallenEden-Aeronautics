package dev.eriksonn.aeronautics.mixin.render.sodium;

import dev.eriksonn.aeronautics.index.client.AeroRenderTypes;
import net.caffeinemc.mods.sodium.client.render.chunk.terrain.material.DefaultMaterials;
import net.caffeinemc.mods.sodium.client.render.chunk.terrain.material.Material;
import net.minecraft.class_1921;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({DefaultMaterials.class})
public class DefaultMaterialsMixin {
   @Shadow
   @Final
   public static Material SOLID;

   @Inject(
      method = {"forRenderLayer"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1921;method_23583()Lnet/minecraft/class_1921;"
      )},
      cancellable = true
   )
   private static void aeronautics$injectMaterialMapping(class_1921 layer, CallbackInfoReturnable<Material> cir) {
      if (layer == AeroRenderTypes.levitite()) {
         cir.setReturnValue(SOLID);
      } else if (layer == AeroRenderTypes.levititeGhosts()) {
         cir.setReturnValue(SOLID);
      }
   }
}
