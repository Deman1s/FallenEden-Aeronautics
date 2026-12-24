package dev.simulated_team.simulated.mixin.creative_tab_sections;

import dev.simulated_team.simulated.mixin_interface.SpriteContentsExtension;
import net.minecraft.class_7764;
import net.minecraft.class_7768;
import net.minecraft.class_7764.class_7765;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_7764.class})
public class SpriteContentsMixin implements SpriteContentsExtension {
   @Unique
   private class_7765 simulated$ticker = null;

   @Override
   public class_7765 simulated$getTicker() {
      return this.simulated$ticker;
   }

   @Override
   public void simulated$setTicker(class_7765 ticker) {
      this.simulated$ticker = ticker;
   }

   @Inject(
      method = {"method_45818()Lnet/minecraft/class_7768;"},
      at = {@At("RETURN")}
   )
   private void simulated$createTicker(CallbackInfoReturnable<class_7768> cir) {
      this.simulated$setTicker((class_7765)cir.getReturnValue());
   }
}
