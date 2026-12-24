package dev.simulated_team.simulated.mixin.spring_item_bounce;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.index.SimDataComponents;
import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3414;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1297.class})
public abstract class EntityMixin {
   @Shadow
   public abstract void method_5783(class_3414 var1, float var2, float var3);

   @Shadow
   public abstract class_1937 method_37908();

   @Shadow
   public abstract class_243 method_30950(float var1);

   @WrapOperation(
      method = {"method_5784(Lnet/minecraft/class_1313;Lnet/minecraft/class_243;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2248;method_9502(Lnet/minecraft/class_1922;Lnet/minecraft/class_1297;)V"
      )}
   )
   private void simulated$bouncyItemVelocity(class_2248 instance, class_1922 level, class_1297 entity, Operation<Void> original) {
      if (entity instanceof class_1542 item) {
         Float bounce = (Float)item.method_6983().method_57824(SimDataComponents.BOUNCINESS);
         if (bounce != null && bounce > 0.0F) {
            entity.method_18799(entity.method_18798().method_18805(1.0, -bounce, 1.0));
            return;
         }
      }

      original.call(new Object[]{instance, level, entity});
   }

   @Inject(
      method = {"method_5623(DZLnet/minecraft/class_2680;Lnet/minecraft/class_2338;)V"},
      at = {@At("HEAD")}
   )
   private void simulated$bouncyItemAdvancement(double d, boolean onGround, class_2680 blockState, class_2338 blockPos, CallbackInfo ci) {
      if (onGround) {
         class_1297 bounce = (class_1297)this;
         if (bounce instanceof class_1542 item) {
            Float bouncex = (Float)item.method_6983().method_57824(SimDataComponents.BOUNCINESS);
            if (bouncex != null && bouncex > 0.0F && item.field_6017 >= 128.0F && item.method_24921() instanceof class_1657 player) {
               SimAdvancements.MUST_COME_UP.awardTo(player);
            }
         }
      }
   }
}
