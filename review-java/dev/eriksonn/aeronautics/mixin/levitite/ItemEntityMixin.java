package dev.eriksonn.aeronautics.mixin.levitite;

import dev.eriksonn.aeronautics.content.components.Levitating;
import dev.eriksonn.aeronautics.index.AeroDataComponents;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1542.class})
public abstract class ItemEntityMixin extends class_1297 {
   public ItemEntityMixin(class_1299<?> entityType, class_1937 level) {
      super(entityType, level);
   }

   @Shadow
   public abstract class_1799 method_6983();

   @Inject(
      method = {"method_7490()D"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void aeronautics$levitatingGravity(CallbackInfoReturnable<Double> cir) {
      Levitating component = (Levitating)this.method_6983().method_57824(AeroDataComponents.LEVITATING);
      if (component != null) {
         cir.setReturnValue(0.0);
      }
   }

   @Inject(
      method = {"method_5773()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1542;method_5784(Lnet/minecraft/class_1313;Lnet/minecraft/class_243;)V"
      )}
   )
   private void aeronautics$levitatingDragAndSparkles(CallbackInfo ci) {
      Levitating component = (Levitating)this.method_6983().method_57824(AeroDataComponents.LEVITATING);
      if (component != null) {
         float dragFraction = Math.clamp(component.dragFraction(), 0.0F, 1.0F);
         this.method_18799(this.method_18798().method_1021(dragFraction));
         if (this.method_37908().field_9236
            && component.particle().isPresent()
            && this.method_37908().field_9229.method_43057() < class_3532.method_15340(this.method_6983().method_7947() - 10, 5, 100) / 64.0F) {
            class_243 ppos = VecHelper.offsetRandomly(this.method_30950(0.0F), this.method_59922(), 0.4F).method_1031(0.0, 0.3, 0.0);
            this.method_37908().method_8406(component.particle().get(), ppos.field_1352, ppos.field_1351, ppos.field_1350, 0.0, 0.0, 0.0);
         }
      }
   }
}
