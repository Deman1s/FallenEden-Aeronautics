package dev.ryanhcode.offroad.mixin;

import com.simibubi.create.content.kinetics.RotationPropagator;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import dev.ryanhcode.offroad.content.blocks.borehead_bearing.BoreheadBearingBlockEntity;
import net.minecraft.class_2350;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({RotationPropagator.class})
public class RotationPropagatorMixin {
   @Inject(
      method = {"getAxisModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lnet/minecraft/class_2350;)F"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void offroad$boreheadBearingRotation(KineticBlockEntity be, class_2350 direction, CallbackInfoReturnable<Float> cir) {
      if (be.hasSource() && be instanceof BoreheadBearingBlockEntity bhbe) {
         cir.setReturnValue(bhbe.handleAxisModification(direction));
      }
   }
}
