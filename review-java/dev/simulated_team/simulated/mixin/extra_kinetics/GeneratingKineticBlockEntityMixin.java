package dev.simulated_team.simulated.mixin.extra_kinetics;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.simibubi.create.content.kinetics.base.GeneratingKineticBlockEntity;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraBlockPos;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({GeneratingKineticBlockEntity.class})
public abstract class GeneratingKineticBlockEntityMixin extends KineticBlockEntity {
   public GeneratingKineticBlockEntityMixin(class_2591<?> typeIn, class_2338 pos, class_2680 state) {
      super(typeIn, pos, state);
   }

   @WrapOperation(
      method = {"setSource(Lnet/minecraft/class_2338;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1937;method_8321(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;"
      )}
   )
   public class_2586 simulated$getExtraKinetics(class_1937 instance, class_2338 blockPos, Operation<class_2586> original) {
      class_2586 be = instance.method_8321(blockPos);
      if (be instanceof ExtraKinetics ek && blockPos instanceof ExtraBlockPos) {
         be = ek.getExtraKinetics();
      }

      return be;
   }
}
