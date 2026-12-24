package dev.eriksonn.aeronautics.mixin.levitite;

import com.google.common.collect.UnmodifiableIterator;
import dev.eriksonn.aeronautics.content.fluids.LevititeBlendFluid;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2404;
import net.minecraft.class_2680;
import net.minecraft.class_3486;
import net.minecraft.class_3609;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_2404.class})
public abstract class LevititeBlendLiquidBlockMixin {
   @Shadow
   @Final
   protected class_3609 field_11279;

   @Inject(
      method = {"method_10316(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void aeronautics$levititeBlendInteraction(class_1937 level, class_2338 pos, class_2680 state, CallbackInfoReturnable<Boolean> cir) {
      if (this.field_11279.method_15791(class_3486.field_15518)) {
         UnmodifiableIterator var5 = class_2404.field_34006.iterator();

         while (var5.hasNext()) {
            class_2350 direction = (class_2350)var5.next();
            class_2338 neighbour = pos.method_10093(direction.method_10153());
            if (level.method_8316(neighbour).method_15767(LevititeBlendFluid.TAG)) {
               class_2680 result = level.method_8316(pos).method_15771() ? class_2246.field_10540.method_9564() : class_2246.field_27114.method_9564();
               level.method_8501(pos, result);
               level.method_20290(1501, pos, 0);
               cir.setReturnValue(false);
               return;
            }
         }
      }
   }
}
