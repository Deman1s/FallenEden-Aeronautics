package dev.simulated_team.simulated.content.particle;

import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;
import net.minecraft.class_708;
import net.minecraft.class_761;

public class MagnetFieldParticle extends class_708 {
   private final class_243 motion;

   protected MagnetFieldParticle(class_638 world, double x, double y, double z, double dx, double dy, double dz, class_4002 sprite, boolean negative) {
      super(world, x, y, z, sprite, world.field_9229.method_43057() * 0.5F);
      this.field_3862 = false;
      this.field_3847 = 5;
      this.field_17867 *= 0.75F;
      this.field_3858 = x;
      this.field_3838 = y;
      this.field_3856 = z;
      this.motion = new class_243(dx, dy, dz);
      this.selectSprite(0);
      this.method_3083(0.4F);
      if (negative) {
         this.method_3084(0.7F, 0.7F, 1.0F);
      } else {
         this.method_3084(1.0F, 0.7F, 0.7F);
      }
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   private void dissipate() {
      this.method_3085();
   }

   public void method_3070() {
      this.field_3858 = this.field_3874;
      this.field_3838 = this.field_3854;
      this.field_3856 = this.field_3871;
      if (this.field_3866++ >= this.field_3847) {
         this.method_3085();
      } else {
         this.selectSprite(this.field_3866);
         this.field_3852 = this.motion.field_1352;
         this.field_3869 = this.motion.field_1351;
         this.field_3850 = this.motion.field_1350;
         this.method_3069(this.field_3852, this.field_3869, this.field_3850);
      }
   }

   public int method_3068(float partialTick) {
      class_2338 blockpos = new class_2338((int)this.field_3874, (int)this.field_3854, (int)this.field_3871);
      return this.field_3851.method_8477(blockpos) ? class_761.method_23794(this.field_3851, blockpos) : 0;
   }

   private void selectSprite(int index) {
      this.method_18141(this.field_17866.method_18138(index, 8));
   }

   public static class Factory implements class_707<MagnetFieldParticleData> {
      private final class_4002 spriteSet;

      public Factory(class_4002 animatedSprite) {
         this.spriteSet = animatedSprite;
      }

      public class_703 createParticle(MagnetFieldParticleData data, class_638 level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
         return new MagnetFieldParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet, data.isNegative());
      }
   }
}
