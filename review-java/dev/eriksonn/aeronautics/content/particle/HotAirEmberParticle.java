package dev.eriksonn.aeronautics.content.particle;

import dev.ryanhcode.sable.api.particle.ParticleSubLevelKickable;
import net.minecraft.class_2338;
import net.minecraft.class_3532;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;
import net.minecraft.class_761;

public class HotAirEmberParticle extends class_4003 implements ParticleSubLevelKickable {
   private final boolean isSoul;

   protected HotAirEmberParticle(class_638 level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, boolean isSoul) {
      super(level, x, y, z, xSpeed, ySpeed, zSpeed);
      this.isSoul = isSoul;
      this.field_17867 = 0.03125F;
      this.field_3847 = 18;
      float randomStrength = 0.1F;
      this.field_3852 = (Math.random() * 2.0 - 1.0) * 0.1F;
      this.field_3869 = (Math.random() * 2.0 - 1.0) * 0.1F;
      this.field_3850 = (Math.random() * 2.0 - 1.0) * 0.1F;
      double d0 = (Math.random() + Math.random() + 1.0) * 0.15F;
      double d1 = Math.sqrt(this.field_3852 * this.field_3852 + this.field_3869 * this.field_3869 + this.field_3850 * this.field_3850);
      this.field_3852 = this.field_3852 / d1 * d0 * 0.1F;
      this.field_3869 = this.field_3869 / d1 * d0 * 0.1F + 0.1F;
      this.field_3850 = this.field_3850 / d1 * d0 * 0.1F;
      this.field_3852 *= xSpeed;
      this.field_3869 *= ySpeed;
      this.field_3850 *= zSpeed;
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   public void method_3070() {
      super.method_3070();
      int fadeOutTicks = 2;
      this.field_3841 = 1.0F - class_3532.method_15340(this.field_3866 - (this.field_3847 - 2), 0, 1) / 2.0F;
   }

   public int method_3068(float partialTick) {
      class_2338 blockpos = new class_2338((int)this.field_3874, (int)this.field_3854, (int)this.field_3871);
      return this.field_3851.method_8477(blockpos) ? class_761.method_23794(this.field_3851, blockpos) | 240 : 0;
   }

   public int getPalettePosition() {
      return class_3532.method_15375((1.0F - (float)this.field_3866 / this.field_3847) * 7.0F);
   }

   protected float method_18133() {
      return super.method_18133() + this.getPalettePosition() / 7.0F * this.getSpriteWidth();
   }

   protected float method_18134() {
      return super.method_18133() + this.getSpriteWidth() / 7.0F + this.getPalettePosition() / 7.0F * this.getSpriteWidth();
   }

   private float getSpriteWidth() {
      return super.method_18134() - super.method_18133();
   }

   protected float method_18135() {
      return super.method_18135() + this.getSpritePixelHeight() * (this.isSoul ? 1.0F : 0.0F);
   }

   protected float method_18136() {
      return super.method_18135() + this.getSpritePixelHeight() * (this.isSoul ? 2.0F : 1.0F);
   }

   private float getSpritePixelHeight() {
      return (super.method_18136() - super.method_18135()) / 2.0F;
   }

   public boolean sable$shouldKickFromTracking() {
      return false;
   }

   public boolean sable$shouldCollideWithTrackingSubLevel() {
      return false;
   }

   public static class Factory implements class_707<HotAirEmberParticleData> {
      private final class_4002 spriteSet;

      public Factory(class_4002 animatedSprite) {
         this.spriteSet = animatedSprite;
      }

      public class_703 createParticle(
         HotAirEmberParticleData data, class_638 worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed
      ) {
         HotAirEmberParticle particle = new HotAirEmberParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, data.isSoul);
         particle.method_18141(this.spriteSet.method_18138(0, 1));
         return particle;
      }
   }
}
