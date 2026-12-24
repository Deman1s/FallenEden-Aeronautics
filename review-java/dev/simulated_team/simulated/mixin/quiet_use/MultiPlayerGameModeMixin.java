package dev.simulated_team.simulated.mixin.quiet_use;

import dev.simulated_team.simulated.util.QuietUse;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public class MultiPlayerGameModeMixin {
   @Inject(
      method = {"method_2896(Lnet/minecraft/class_746;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/apache/commons/lang3/mutable/MutableObject;<init>()V"
      )},
      cancellable = true
   )
   private void quietUseIntercept(class_746 player, class_1268 hand, class_3965 result, CallbackInfoReturnable<class_1269> cir) {
      class_2680 state = player.method_37908().method_8320(result.method_17777());
      if (state.method_26204() instanceof QuietUse quietUse) {
         class_1269 useResult = quietUse.quietUse(player, hand, result.method_17777(), state);
         if (useResult != null) {
            cir.setReturnValue(useResult);
         }
      }
   }
}
