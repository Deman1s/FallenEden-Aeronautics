package dev.simulated_team.simulated.mixin.extra_kinetics;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.encased.EncasedCogwheelBlock;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_4538;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({EncasedCogwheelBlock.class})
public class EncasedCogwheelBlockMixin {
   @WrapOperation(
      method = {"handleEncasing(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1799;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/kinetics/base/IRotate;hasShaftTowards(Lnet/minecraft/class_4538;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z"
      )}
   )
   private boolean simulated$handleEncasingExtraKinetics(
      IRotate instance, class_4538 level, class_2338 pos, class_2680 state, class_2350 direction, Operation<Boolean> original
   ) {
      boolean bl = (Boolean)original.call(new Object[]{instance, level, pos, state, direction});
      if (!bl && level.method_8321(pos) instanceof ExtraKinetics ek) {
         KineticBlockEntity extraKinetics = ek.getExtraKinetics();
         if (extraKinetics != null && extraKinetics.method_11010().method_26204() instanceof ExtraKinetics.ExtraKineticsBlock ekb) {
            return ekb.getExtraKineticsRotationConfiguration().hasShaftTowards(level, pos, state, direction);
         }
      }

      return bl;
   }
}
