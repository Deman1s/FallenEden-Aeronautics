package dev.eriksonn.aeronautics.mixin.balloon;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.map.BalloonMap;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_2818.class})
public class LevelChunkMixin {
   @Shadow
   @Final
   private class_1937 field_12858;
   @Unique
   private class_2338 simulated$blockSet = null;

   @Inject(
      method = {"method_12010(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Z)Lnet/minecraft/class_2680;"},
      at = {@At("HEAD")}
   )
   private void simulated$preSetBlockState(class_2338 pPos, class_2680 pState, boolean pIsMoving, CallbackInfoReturnable<class_2680> cir) {
      this.simulated$blockSet = pPos;
   }

   @WrapOperation(
      method = {"method_12010(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Z)Lnet/minecraft/class_2680;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2826;method_16675(IIILnet/minecraft/class_2680;)Lnet/minecraft/class_2680;"
      )}
   )
   private class_2680 simulated$setBlockState(class_2826 instance, int pX, int pY, int pZ, class_2680 newState, Operation<class_2680> original) {
      class_2680 oldState = (class_2680)original.call(new Object[]{instance, pX, pY, pZ, newState});
      if (this.field_12858.method_8608() && oldState != newState) {
         ((BalloonMap)BalloonMap.MAP.get(this.field_12858)).updateNearbyBalloons(this.simulated$blockSet, oldState, newState);
      }

      return oldState;
   }
}
