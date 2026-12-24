package dev.eriksonn.aeronautics.mixin.propeller_collision;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.simibubi.create.content.contraptions.AbstractContraptionEntity;
import com.simibubi.create.content.contraptions.ContraptionCollider;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.contraption.PropellerBearingContraptionEntity;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.propeller_bearing.PropellerBearingBlockEntity;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ContraptionCollider.class})
public abstract class ContraptionColliderMixin {
   @Shadow
   static class_243 collide(class_243 p_20273_, class_1297 e) {
      return null;
   }

   @Inject(
      method = {"collideEntities(Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1297;method_5805()Z"
      )}
   )
   private static void sable$removeInitialDeltaMovement(
      CallbackInfo ci,
      @Local(argsOnly = true) AbstractContraptionEntity contraptionEntity,
      @Local(ordinal = 0) class_1297 entity,
      @Share("previousDeltaMovement") LocalRef<class_243> previousDeltaMovement
   ) {
      previousDeltaMovement.set(null);
   }

   @Inject(
      method = {"collideEntities(Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1297;method_18798()Lnet/minecraft/class_243;"
      )}
   )
   private static void sable$saveInitialDeltaMovement(
      CallbackInfo ci,
      @Local(argsOnly = true) AbstractContraptionEntity contraptionEntity,
      @Local(ordinal = 0) class_1297 entity,
      @Share("previousDeltaMovement") LocalRef<class_243> previousDeltaMovement
   ) {
      if (contraptionEntity instanceof PropellerBearingContraptionEntity propeller) {
         PropellerBearingBlockEntity bearing = propeller.getBearingEntity();
         if (bearing != null && Math.abs(bearing.getDirectionIndependentSpeed()) > 32.0) {
            previousDeltaMovement.set(entity.method_18798());
         }
      }
   }

   @Redirect(
      method = {"collideEntities(Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1297;method_18799(Lnet/minecraft/class_243;)V"
      )}
   )
   private static void sable$setDeltaMovement(
      class_1297 instance, class_243 deltaMovement, @Share("previousDeltaMovement") LocalRef<class_243> previousDeltaMovement
   ) {
      if (previousDeltaMovement.get() != null) {
         instance.method_18799(deltaMovement.method_35590((class_243)previousDeltaMovement.get(), 0.75));
      } else {
         instance.method_18799(deltaMovement);
      }
   }

   @Redirect(
      method = {"collideEntities(Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/content/contraptions/ContraptionCollider;collide(Lnet/minecraft/class_243;Lnet/minecraft/class_1297;)Lnet/minecraft/class_243;"
      )}
   )
   private static class_243 sable$overrideCollisionStrength(
      class_243 vec,
      class_1297 entity,
      @Local(argsOnly = true) AbstractContraptionEntity contraptionEntity,
      @Share("previousDeltaMovement") LocalRef<class_243> previousDeltaMovement
   ) {
      return previousDeltaMovement.get() != null ? collide(vec, entity).method_1021(0.2) : collide(vec, entity);
   }
}
