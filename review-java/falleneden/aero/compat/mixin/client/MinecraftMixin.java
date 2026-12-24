package falleneden.aero.compat.mixin.client;

import falleneden.aero.compat.event.client.InteractEvents;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Environment(EnvType.CLIENT)
@Mixin({class_310.class})
public abstract class MinecraftMixin {
   @Shadow
   public class_746 field_1724;
   @Shadow
   @Nullable
   public class_239 field_1765;

   @Inject(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getItemInHand(Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/item/ItemStack;"
      )},
      locals = LocalCapture.CAPTURE_FAILHARD,
      cancellable = true
   )
   private void port_lib$onStartUseItem(CallbackInfo ci, class_1268[] var1, int var2, int var3, class_1268 hand) {
      class_1269 result = ((InteractEvents.Use)InteractEvents.USE.invoker()).onUse((class_310)this, this.field_1765, hand);
      if (result != class_1269.field_5811) {
         if (result == class_1269.field_5812) {
            this.field_1724.method_6104(hand);
         }

         ci.cancel();
      }
   }
}
