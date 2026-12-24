package dev.eriksonn.aeronautics.mixin.levitite;

import dev.eriksonn.aeronautics.content.fluids.LevititeBlendFluid;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_1432;
import net.minecraft.class_243;
import net.minecraft.class_3610;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1309.class})
public abstract class LevititeBlendLivingEntityMixin {
   @Shadow
   protected abstract boolean method_29920();

   @Inject(
      method = {"method_6091(Lnet/minecraft/class_243;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1309;method_6128()Z",
         ordinal = 0
      )},
      cancellable = true
   )
   private void aeronautics$travelInLevititeBlend(class_243 travelVector, CallbackInfo ci) {
      class_1309 self = (class_1309)this;
      double height = self.method_5861(LevititeBlendFluid.TAG);
      if (!(height <= 0.0) && this.method_29920()) {
         class_3610 fluidState = self.method_37908().method_8316(self.method_24515());
         if (!self.method_26319(fluidState)) {
            double gravity = self.method_56989();
            if (self.method_18798().field_1351 <= 0.0 && self.method_6059(class_1294.field_5906)) {
               gravity = Math.min(gravity, 0.01);
            }

            LevititeBlendFluid.move(self, travelVector, gravity, height);
            self.method_29242(self instanceof class_1432);
            ci.cancel();
         }
      }
   }
}
