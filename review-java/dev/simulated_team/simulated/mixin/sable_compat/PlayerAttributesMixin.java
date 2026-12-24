package dev.simulated_team.simulated.mixin.sable_compat;

import dev.ryanhcode.sable.index.SableAttributes;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_5132;
import net.minecraft.class_5135;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_5135.class})
public abstract class PlayerAttributesMixin {
   @Unique
   private static class_5132 simulated$playerSupplier;

   @Inject(
      method = {"method_26873(Lnet/minecraft/class_1299;)Lnet/minecraft/class_5132;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void simulated$addSablePunchAttributes(class_1299<? extends class_1309> type, CallbackInfoReturnable<class_5132> cir) {
      if (type == class_1299.field_6097 && SableAttributes.PUNCH_STRENGTH != null && SableAttributes.PUNCH_COOLDOWN != null) {
         class_5132 original = (class_5132)cir.getReturnValue();
         if (!original.method_27310(SableAttributes.PUNCH_COOLDOWN)) {
            if (simulated$playerSupplier == null) {
               simulated$playerSupplier = class_1657.method_26956()
                  .method_26867(SableAttributes.PUNCH_STRENGTH)
                  .method_26867(SableAttributes.PUNCH_COOLDOWN)
                  .method_26866();
            }

            cir.setReturnValue(simulated$playerSupplier);
         }
      }
   }
}
