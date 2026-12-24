package dev.simulated_team.simulated.mixin.torsion_spring;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.simulated_team.simulated.api.IDirectionalAnalogOutput;
import net.minecraft.class_1937;
import net.minecraft.class_2286;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_2286.class})
public class ComparatorBlockMixin {
   @WrapOperation(
      method = {"method_9991(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)I"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2680;method_26176(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;)I"
      )}
   )
   private int simulated$potentiallyDirectionalAnalogueSignal(
      class_2680 instance, class_1937 level, class_2338 pos, Operation<Integer> original, @Local class_2350 direction
   ) {
      return instance.method_26204() instanceof IDirectionalAnalogOutput directionalAnalogOutput
         ? directionalAnalogOutput.getAnalogOutputSignalFrom(instance, level, pos, direction)
         : (Integer)original.call(new Object[]{instance, level, pos});
   }
}
