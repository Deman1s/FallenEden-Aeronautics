package dev.eriksonn.aeronautics.mixin.levitite;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import dev.eriksonn.aeronautics.service.AeroLevititeService;
import net.minecraft.class_243;
import net.minecraft.class_3610;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({WaterWheelBlockEntity.class})
public class WaterWheelBlockEntityMixin {
   @ModifyReturnValue(
      method = {"getFlowVectorAtPosition(Lnet/minecraft/class_2338;)Lnet/minecraft/class_243;"},
      at = {@At("RETURN")}
   )
   private class_243 aeronautics$getFlowVectorAtPosition(class_243 original, @Local(name = {"fluid"}) class_3610 fluidstate) {
      if (fluidstate.method_15772().method_15774().equals(AeroLevititeService.INSTANCE.getBucket())) {
         original = original.method_22882();
      }

      return original;
   }
}
