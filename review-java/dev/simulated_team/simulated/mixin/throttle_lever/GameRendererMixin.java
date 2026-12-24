package dev.simulated_team.simulated.mixin.throttle_lever;

import dev.ryanhcode.sable.Sable;
import dev.simulated_team.simulated.content.blocks.throttle_lever.ThrottleLeverBlockEntity;
import dev.simulated_team.simulated.content.blocks.throttle_lever.ThrottleLeverClientGripHandler;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_757;
import net.minecraft.class_239.class_240;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public class GameRendererMixin {
   @Shadow
   @Final
   private class_310 field_4015;

   @Inject(
      method = {"method_3190(F)V"},
      at = {@At("TAIL")}
   )
   private void simulated$pickThrottleLever(float partialTicks, CallbackInfo ci) {
      if (this.field_4015 != null) {
         class_746 player = this.field_4015.field_1724;
         if (player != null) {
            class_243 eyePos = Sable.HELPER.getEyePositionInterpolated(player, partialTicks);
            class_239 mcHitResult = this.field_4015.field_1765;
            double minDistance = mcHitResult != null && mcHitResult.method_17783() != class_240.field_1333
               ? Sable.HELPER.distanceSquaredWithSubLevels(player.method_37908(), eyePos, mcHitResult.method_17784())
               : Double.MAX_VALUE;

            for (ThrottleLeverBlockEntity lever : ThrottleLeverClientGripHandler.getNearbyThrottleLevers()) {
               if (!lever.method_11015()) {
                  Double hitResultDistance = ThrottleLeverClientGripHandler.raycastLever(eyePos, player.method_5828(partialTicks), lever, partialTicks);
                  if (hitResultDistance != null && hitResultDistance < minDistance) {
                     minDistance = hitResultDistance;
                     this.field_4015.field_1765 = new class_3965(lever.method_11016().method_46558(), class_2350.field_11036, lever.method_11016(), false);
                  }
               }
            }
         }
      }
   }
}
