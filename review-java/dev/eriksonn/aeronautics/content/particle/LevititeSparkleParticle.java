package dev.eriksonn.aeronautics.content.particle;

import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;
import net.minecraft.class_708;
import org.jetbrains.annotations.Nullable;

public class LevititeSparkleParticle extends class_708 {
   protected LevititeSparkleParticle(class_638 level, double x, double y, double z, double dx, double dy, double dz, class_4002 sprite, int color) {
      super(level, x, y, z, sprite, level.field_9229.method_43057() * 0.5F);
      this.field_3862 = false;
      this.field_3847 = 16;
      this.field_17867 *= 0.75F;
      this.selectSprite(level.field_9229.method_43048(2));
      this.field_3866++;
      this.method_3093(color);
   }

   private void selectSprite(int index) {
      this.method_18141(this.field_17866.method_18138(7 - index, 8));
   }

   public void method_3070() {
      if (this.field_3866++ >= this.field_3847) {
         this.method_3085();
      } else {
         this.field_3858 = this.field_3874;
         this.field_3838 = this.field_3854;
         this.field_3856 = this.field_3871;
         int previousIndex = (this.field_3866 - 1) * 4 / (this.field_3847 + 1);
         int index = this.field_3866 * 4 / (this.field_3847 + 1);
         if (previousIndex != index) {
            this.selectSprite(index * 2 + this.field_3851.field_9229.method_43048(2));
         }

         this.method_3069(this.field_3852, this.field_3869, this.field_3850);
      }
   }

   public static class Factory implements class_707<LevititeSparkleParticleData> {
      private final class_4002 spriteSet;

      public Factory(class_4002 animatedSprite) {
         this.spriteSet = animatedSprite;
      }

      @Nullable
      public class_703 createParticle(
         LevititeSparkleParticleData levititeSparkleParticleData, class_638 level, double x, double y, double z, double dx, double dy, double dz
      ) {
         return new LevititeSparkleParticle(level, x, y, z, dx, dy, dz, this.spriteSet, levititeSparkleParticleData.color);
      }
   }
}
