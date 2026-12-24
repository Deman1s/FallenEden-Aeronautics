package dev.simulated_team.simulated.mixin.client;

import dev.simulated_team.simulated.events.SimulatedCommonClientEvents;
import dev.simulated_team.simulated.util.hold_interaction.HoldInteractionManager;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class MultiPlayerGameModeMixin {
   @Shadow
   @Final
   private class_310 field_3712;

   @Inject(
      method = {"method_41934(Lnet/minecraft/class_746;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1799;method_7960()Z",
         ordinal = 2
      )},
      cancellable = true
   )
   private void simulated$useItemAfterBlock(class_746 player, class_1268 hand, class_3965 hitResult, CallbackInfoReturnable<class_1269> cir) {
      if (SimulatedCommonClientEvents.useItemOnBlockEvent(this.field_3712.field_1687, player, player.method_5998(hand), hand)) {
         cir.setReturnValue(class_1269.field_21466);
      } else if (HoldInteractionManager.isActive()) {
         cir.setReturnValue(class_1269.field_5814);
      }
   }
}
