package dev.eriksonn.aeronautics.mixin.levitite;

import dev.eriksonn.aeronautics.index.AeroTags;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_727;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_727.class})
public abstract class TerrainParticleMixin extends class_703 {
   @Unique
   private float aeronautics$extraYFriction = 1.0F;

   protected TerrainParticleMixin(class_638 level, double x, double y, double z) {
      super(level, x, y, z);
   }

   @Inject(
      method = {"<init>(Lnet/minecraft/class_638;DDDDDDLnet/minecraft/class_2680;Lnet/minecraft/class_2338;)V"},
      at = {@At("TAIL")}
   )
   private void levititeParticles(
      class_638 level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, class_2680 state, class_2338 pos, CallbackInfo ci
   ) {
      if (state.method_26164(AeroTags.BlockTags.LEVITITE)) {
         this.field_3844 = 0.0F;
         this.field_3852 *= 0.5;
         this.field_3869 *= 0.5;
         this.field_3850 *= 0.5;
         this.field_28786 = 0.9F;
         this.aeronautics$extraYFriction = 0.99F;
      }
   }

   public void method_3070() {
      super.method_3070();
      this.field_3869 = this.field_3869 * this.aeronautics$extraYFriction;
   }
}
