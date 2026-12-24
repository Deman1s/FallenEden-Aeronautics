package dev.simulated_team.simulated.mixin.hold_interaction;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.authlib.GameProfile;
import dev.simulated_team.simulated.util.hold_interaction.HoldInteractionManager;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_744;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_746.class})
public abstract class LocalPlayerMixin extends class_742 {
   public LocalPlayerMixin(class_638 clientLevel, GameProfile gameProfile) {
      super(clientLevel, gameProfile);
   }

   @Inject(
      method = {"method_5715()Z"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void simulated$handlerShiftBlock(CallbackInfoReturnable<Boolean> cir) {
      if ((Boolean)cir.getReturnValue() && !HoldInteractionManager.canCrouch()) {
         cir.setReturnValue(false);
      }
   }

   @WrapOperation(
      method = {"method_5773()V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_744;field_3903:Z"
      )}
   )
   private boolean simulated$shhhhDontTellTheServer(class_744 instance, Operation<Boolean> original) {
      return (Boolean)original.call(new Object[]{instance}) && HoldInteractionManager.canCrouch();
   }
}
