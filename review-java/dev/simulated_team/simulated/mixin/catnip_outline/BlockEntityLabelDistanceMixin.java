package dev.simulated_team.simulated.mixin.catnip_outline;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.simibubi.create.content.redstone.link.LinkRenderer;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringRenderer;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import net.minecraft.class_243;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(
   value = {FilteringRenderer.class, LinkRenderer.class},
   remap = false
)
public class BlockEntityLabelDistanceMixin {
   @WrapOperation(
      method = {"renderOnBlockEntity(Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_243;method_1025(Lnet/minecraft/class_243;)D",
         remap = true
      )}
   )
   private static double simulated$distanceInSubLevel(class_243 viewer, class_243 blockCenter, Operation<Double> original, SmartBlockEntity be) {
      ClientSubLevel subLevel = Sable.HELPER.getContainingClient(be);
      if (subLevel != null) {
         viewer = subLevel.logicalPose().transformPositionInverse(viewer);
      }

      return (Double)original.call(new Object[]{viewer, blockCenter});
   }
}
