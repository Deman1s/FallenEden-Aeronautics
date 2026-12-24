package dev.simulated_team.simulated.mixin.extra_kinetics;

import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.kinetics.base.KineticBlock;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import net.minecraft.class_1936;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({KineticBlock.class})
public class KineticBlockMixin {
   @Inject(
      method = {"method_9517(Lnet/minecraft/class_2680;Lnet/minecraft/class_1936;Lnet/minecraft/class_2338;II)V"},
      at = {@At("TAIL")}
   )
   public void simulated$extraKineticsReset(class_2680 stateIn, class_1936 worldIn, class_2338 pos, int flags, int count, CallbackInfo ci, @Local class_2586 be) {
      if (be instanceof ExtraKinetics ek) {
         KineticBlockEntity extraKinetics = ek.getExtraKinetics();
         if (extraKinetics != null) {
            extraKinetics.warnOfMovement();
            extraKinetics.clearKineticInformation();
            extraKinetics.updateSpeed = true;
         }
      }
   }
}
