package dev.simulated_team.simulated.mixin.handle;

import dev.simulated_team.simulated.content.blocks.handle.PlayerHoldingHandleRenderer;
import net.minecraft.class_1309;
import net.minecraft.class_572;
import net.minecraft.class_630;
import net.minecraft.class_742;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_572.class})
public class HumanoidModelMixin<T extends class_1309> {
   @Shadow
   @Final
   public class_630 field_3391;

   @Inject(
      method = {"method_17087*"},
      at = {@At("RETURN")}
   )
   private void simulated$afterSetupAnim(
      T pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch, CallbackInfo callbackInfo
   ) {
      if (pEntity instanceof class_742 player) {
         PlayerHoldingHandleRenderer.afterSetupAnim(player, (class_572<?>)this);
      }
   }
}
