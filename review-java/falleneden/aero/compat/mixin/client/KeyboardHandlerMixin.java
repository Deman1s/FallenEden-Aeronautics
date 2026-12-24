package falleneden.aero.compat.mixin.client;

import falleneden.aero.compat.event.client.KeyInputCallback;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin({class_309.class})
public abstract class KeyboardHandlerMixin {
   @Inject(
      method = {"keyPress"},
      slice = {@Slice(
         from = @At(
            value = "RETURN",
            ordinal = 0,
            shift = Shift.AFTER
         )
      )},
      at = {@At("RETURN")}
   )
   public void port_lib$onHandleKeyInput(long window, int key, int scancode, int action, int mods, CallbackInfo ci) {
      ((KeyInputCallback)KeyInputCallback.EVENT.invoker()).onKeyInput(key, scancode, action, mods);
   }
}
