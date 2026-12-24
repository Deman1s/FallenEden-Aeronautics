package dev.eriksonn.aeronautics.mixin.potato_cannon_projectiles;

import com.simibubi.create.content.equipment.potatoCannon.PotatoProjectileEntity;
import dev.eriksonn.aeronautics.index.AeroAdvancements;
import dev.eriksonn.aeronautics.mixinterface.PotatoProjectileEntityExtension;
import net.minecraft.class_1593;
import net.minecraft.class_2338;
import net.minecraft.class_3966;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({PotatoProjectileEntity.class})
public class PotatoProjectileEntityMixin implements PotatoProjectileEntityExtension {
   @Shadow
   protected float additionalDamageMult;
   @Unique
   public boolean aeronautics$isFromMountedPotatoCannon = false;

   @Override
   public void aeronautics$setIsFromMountedPotatoCannon(boolean value) {
      this.aeronautics$isFromMountedPotatoCannon = value;
   }

   @Override
   public void aeronautics$setDamageMultiplier(float value) {
      this.additionalDamageMult = value;
   }

   @Inject(
      method = {"method_7454(Lnet/minecraft/class_3966;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1297;method_5643(Lnet/minecraft/class_1282;F)Z",
         shift = Shift.AFTER
      )}
   )
   private void onHitEntity(class_3966 ray, CallbackInfo ci) {
      if (this.aeronautics$isFromMountedPotatoCannon && !ray.method_17782().method_5805() && ray.method_17782() instanceof class_1593 phantom) {
         AeroAdvancements.GHOSTBUSTER.awardToNearby(class_2338.method_49638(phantom.method_19538()), phantom.method_37908(), 30.0);
      }
   }
}
