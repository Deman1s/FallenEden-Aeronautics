package dev.eriksonn.aeronautics.mixin.levitite;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.eriksonn.aeronautics.index.AeroTags;
import net.minecraft.class_2248;
import net.minecraft.class_247;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_2248.class})
public class BlockMixin {
   @WrapOperation(
      method = {"method_9607(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;Lnet/minecraft/class_2338;)Z"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_259;method_1074(Lnet/minecraft/class_265;Lnet/minecraft/class_265;Lnet/minecraft/class_247;)Z"
      )}
   )
   private static boolean shouldRenderFace(
      class_265 shape1,
      class_265 shape2,
      class_247 ops,
      Operation<Boolean> original,
      @Local(argsOnly = true,ordinal = 0) class_2680 blockstate1,
      @Local(ordinal = 1) class_2680 blockstate2
   ) {
      if ((Boolean)original.call(new Object[]{shape1, shape2, ops})) {
         return true;
      } else {
         boolean l1 = blockstate1.method_26164(AeroTags.BlockTags.LEVITITE);
         boolean l2 = blockstate2.method_26164(AeroTags.BlockTags.LEVITITE);
         return l1 ^ l2;
      }
   }
}
