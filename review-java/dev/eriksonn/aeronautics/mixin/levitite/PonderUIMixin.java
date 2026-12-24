package dev.eriksonn.aeronautics.mixin.levitite;

import dev.eriksonn.aeronautics.content.blocks.levitite.LevititeShaderManager;
import net.createmod.ponder.foundation.ui.PonderUI;
import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({PonderUI.class})
public class PonderUIMixin {
   @Inject(
      method = {"renderScene(Lnet/minecraft/class_332;IIIF)V"},
      at = {@At("HEAD")}
   )
   protected void renderScene(class_332 graphics, int mouseX, int mouseY, int i, float partialTicks, CallbackInfo ci) {
      LevititeShaderManager.disableShader();
   }
}
