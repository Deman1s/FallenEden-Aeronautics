package dev.simulated_team.simulated.mixin.handle;

import dev.simulated_team.simulated.index.SimClickInteractions;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public class MinecraftMixin {
   @Inject(
      method = {"method_1583()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1269;method_23666()Z"
      )}
   )
   private void makeHandleHandlerCountUsing(CallbackInfo ci) {
      SimClickInteractions.HANDLE_HANDLER.setActuallyUsedBlockCountdown(4);
   }
}
