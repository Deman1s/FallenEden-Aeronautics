package dev.simulated_team.simulated.mixin.rope;

import dev.simulated_team.simulated.content.blocks.rope.strand.client.ZiplineClientManager;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public class LevelRendererMixin {
   @Inject(
      method = {"method_22712(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;Lnet/minecraft/class_1297;DDDLnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void sable$cancelBlockHitOutline(
      class_4587 poseStack, class_4588 consumer, class_1297 entity, double camX, double camY, double camZ, class_2338 pos, class_2680 state, CallbackInfo ci
   ) {
      if (ZiplineClientManager.hoveringRope != null) {
         ci.cancel();
      }
   }
}
