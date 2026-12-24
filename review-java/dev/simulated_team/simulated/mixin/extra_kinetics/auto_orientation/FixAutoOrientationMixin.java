package dev.simulated_team.simulated.mixin.extra_kinetics.auto_orientation;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.simibubi.create.content.kinetics.base.DirectionalAxisKineticBlock;
import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.content.kinetics.base.HorizontalKineticBlock;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_4538;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({HorizontalKineticBlock.class, DirectionalAxisKineticBlock.class, DirectionalKineticBlock.class})
public class FixAutoOrientationMixin {
   @WrapOperation(
      method = {"*"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/base/IRotate;hasShaftTowards(Lnet/minecraft/class_4538;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z",
         remap = true
      )},
      remap = false
   )
   public boolean simulated$handleAutoOrientationWithExtraKinetics(
      IRotate instance, class_4538 world, class_2338 pos, class_2680 state, class_2350 incomingDir, Operation<Boolean> originalWrap
   ) {
      Boolean original = (Boolean)originalWrap.call(new Object[]{instance, world, pos, state, incomingDir});
      if (!original && world.method_8321(pos) instanceof ExtraKinetics ek) {
         KineticBlockEntity extraKinetics = ek.getExtraKinetics();
         if (extraKinetics != null && extraKinetics.method_11010().method_26204() instanceof ExtraKinetics.ExtraKineticsBlock ekb) {
            original = ekb.getExtraKineticsRotationConfiguration().hasShaftTowards(world, pos, state, incomingDir);
         }
      }

      return original;
   }
}
