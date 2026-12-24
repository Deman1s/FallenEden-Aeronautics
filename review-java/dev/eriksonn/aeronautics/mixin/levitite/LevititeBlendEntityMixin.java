package dev.eriksonn.aeronautics.mixin.levitite;

import dev.eriksonn.aeronautics.content.fluids.LevititeBlendFluid;
import net.minecraft.class_1297;
import net.minecraft.class_3611;
import net.minecraft.class_6862;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1297.class})
public abstract class LevititeBlendEntityMixin {
   @Shadow
   public abstract boolean method_5692(class_6862<class_3611> var1, double var2);

   @Shadow
   public abstract void method_38785();

   @Inject(
      method = {"method_5876()Z"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void aeronautics$trackLevititeBlend(CallbackInfoReturnable<Boolean> cir) {
      if (this.method_5692(LevititeBlendFluid.TAG, -0.0023333333F)) {
         this.method_38785();
         cir.setReturnValue(true);
      }
   }
}
