package dev.simulated_team.simulated.content.particle;

import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4184;
import net.minecraft.class_4588;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;
import net.minecraft.class_708;
import net.minecraft.class_761;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class MagnetFieldParticle2 extends class_708 {
   protected int timeUntilEnd;

   protected MagnetFieldParticle2(
      class_638 world,
      double x,
      double y,
      double z,
      double prevX,
      double prevY,
      double prevZ,
      double nextX,
      double nextY,
      double nextZ,
      class_4002 sprite,
      boolean negative,
      int timeUntilEnd
   ) {
      super(world, x, y, z, sprite, world.field_9229.method_43057() * 0.5F);
      this.field_3862 = false;
      this.field_3847 = 5;
      this.field_3858 = prevX;
      this.field_3838 = prevY;
      this.field_3856 = prevZ;
      this.field_3874 = x;
      this.field_3854 = y;
      this.field_3871 = z;
      this.field_3852 = nextX;
      this.field_3869 = nextY;
      this.field_3850 = nextZ;
      this.timeUntilEnd = timeUntilEnd;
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

   public void method_3074(class_4588 buffer, class_4184 renderInfo, float partialTicks) {
      Quaternionf quaternionf = new Quaternionf();
      this.method_55245().setRotation(quaternionf, renderInfo, partialTicks);
      if (this.field_3839 != 0.0F) {
         quaternionf.rotateZ(class_3532.method_16439(partialTicks, this.field_3857, this.field_3839));
      }

      new Vector3f(1.0F, 1.0F, 1.0F);
      float t = (float)(class_310.method_1551().field_1687.method_8510() % 1000L) + partialTicks;
      t = (float)(t * 0.2);
      new Vector3f();
      class_243 vec3 = renderInfo.method_19326();
      float x = (float)(this.field_3874 - vec3.method_10216());
      float y = (float)(this.field_3854 - vec3.method_10214());
      float z = (float)(this.field_3871 - vec3.method_10215());
      float dirX = (float)class_3532.method_16436(partialTicks, this.field_3858, this.field_3852);
      float dirY = (float)class_3532.method_16436(partialTicks, this.field_3838, this.field_3869);
      float dirZ = (float)class_3532.method_16436(partialTicks, this.field_3856, this.field_3850);
      float offsetX = (float)class_3532.method_16436(partialTicks, -this.field_3858, this.field_3852) * 0.5F;
      float offsetY = (float)class_3532.method_16436(partialTicks, -this.field_3838, this.field_3869) * 0.5F;
      float offsetZ = (float)class_3532.method_16436(partialTicks, -this.field_3856, this.field_3850) * 0.5F;
      quaternionf.identity();
      quaternionf.lookAlong(new Vector3f(dirX, dirY, dirZ), new Vector3f(x, y, z)).conjugate();
      quaternionf.rotateX((float) (Math.PI / 2));
      this.method_60374(buffer, quaternionf, x + offsetX, y + offsetY, z + offsetZ, partialTicks);
   }

   public float method_18132(float scaleFactor) {
      float x = (float)class_3532.method_16436(scaleFactor, this.field_3858, this.field_3852);
      float y = (float)class_3532.method_16436(scaleFactor, this.field_3838, this.field_3869);
      float z = (float)class_3532.method_16436(scaleFactor, this.field_3856, this.field_3850);
      return (float)class_3532.method_33825(x, y, z) * 0.5F;
   }

   public void method_3070() {
      if (this.field_3866++ >= this.field_3847) {
         this.method_3085();
      } else {
         this.selectSprite(this.field_3866 + 1);
      }
   }

   public int method_3068(float partialTick) {
      class_2338 blockpos = new class_2338((int)this.field_3874, (int)this.field_3854, (int)this.field_3871);
      return this.field_3851.method_8477(blockpos) ? class_761.method_23794(this.field_3851, blockpos) : 0;
   }

   private void selectSprite(int index) {
      int n = 6;
      int clampedIndex = 2 * index < 6 ? Math.min(index, this.timeUntilEnd) : Math.max(index, 6 - this.timeUntilEnd + 1);
      this.method_18141(this.field_17866.method_18138(clampedIndex, 6));
   }

   public static class Factory implements class_707<MagnetFieldParticleData2> {
      private final class_4002 spriteSet;

      public Factory(class_4002 animatedSprite) {
         this.spriteSet = animatedSprite;
      }

      public class_703 createParticle(MagnetFieldParticleData2 data, class_638 level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
         return new MagnetFieldParticle2(
            level,
            x,
            y,
            z,
            data.previousOffset.field_1352,
            data.previousOffset.field_1351,
            data.previousOffset.field_1350,
            data.nextOffset.field_1352,
            data.nextOffset.field_1351,
            data.nextOffset.field_1350,
            this.spriteSet,
            data.isNegative(),
            data.getTimeUntilEnd()
         );
      }
   }
}
