package dev.simulated_team.simulated.mixin.ponder;

import com.llamalad7.mixinextras.sugar.Local;
import dev.simulated_team.simulated.mixin_interface.ponder.PonderSceneExtension;
import java.util.List;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.ui.PonderUI;
import net.minecraft.class_243;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({PonderUI.class})
public class PonderUIMixin {
   @Shadow
   private List<PonderScene> scenes;

   @ModifyConstant(
      method = {"renderScene(Lnet/minecraft/class_332;IIIF)V"},
      constant = {@Constant(
         intValue = 1711276032,
         ordinal = 0
      )}
   )
   private int customShadowFade(int constant, class_332 graphics, int mouseX, int mouseY, int i, float partialTicks) {
      int alpha = (int)((constant >> 24) * ((PonderSceneExtension)this.scenes.get(i)).simulated$getBasePlateAnimationTimer(partialTicks));
      return alpha << 24 | constant & 16777215;
   }

   @Inject(
      method = {"renderScene(Lnet/minecraft/class_332;IIIF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4587;method_46416(FFF)V",
         ordinal = 1,
         shift = Shift.AFTER
      )}
   )
   private void shadowTranslate(class_332 graphics, int mouseX, int mouseY, int i, float partialTicks, CallbackInfo ci, @Local class_4587 ms) {
      class_243 offset = ((PonderSceneExtension)this.scenes.get(i)).simulated$getShadowOffset(partialTicks);
      ms.method_22904(offset.field_1352, offset.field_1351, offset.field_1350);
   }
}
