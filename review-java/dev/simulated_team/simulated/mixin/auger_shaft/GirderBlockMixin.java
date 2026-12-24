package dev.simulated_team.simulated.mixin.auger_shaft;

import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.decoration.girder.GirderBlock;
import dev.simulated_team.simulated.content.blocks.auger_shaft.AugerShaftBlock;
import net.minecraft.class_1920;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({GirderBlock.class})
public class GirderBlockMixin {
   @Inject(
      method = {"isConnected(Lnet/minecraft/class_1920;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z"},
      at = {@At("TAIL")},
      cancellable = true
   )
   private static void connectToAugers(
      class_1920 world, class_2338 pos, class_2680 state, class_2350 side, CallbackInfoReturnable<Boolean> cir, @Local(ordinal = 1) class_2680 otherState
   ) {
      if (otherState.method_26204() instanceof AugerShaftBlock) {
         cir.setReturnValue(true);
      }
   }
}
