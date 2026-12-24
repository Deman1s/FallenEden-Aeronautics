package dev.eriksonn.aeronautics.mixin.sable_hooks;

import dev.eriksonn.aeronautics.events.AeronauticsCommonEvents;
import dev.ryanhcode.sable.SableCommonEvents;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_3218;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({SableCommonEvents.class})
public class SableCommonEventsMixin {
   @Inject(
      method = {"handleBlockChange(Lnet/minecraft/class_3218;Lnet/minecraft/class_2818;IIILnet/minecraft/class_2680;Lnet/minecraft/class_2680;)V"},
      at = {@At("HEAD")}
   )
   private static void onBlockChange(class_3218 level, class_2818 chunk, int x, int y, int z, class_2680 oldState, class_2680 newState, CallbackInfo ci) {
      AeronauticsCommonEvents.onBlockModifiedEvent(level, new class_2338(x, y, z), oldState, newState);
   }
}
