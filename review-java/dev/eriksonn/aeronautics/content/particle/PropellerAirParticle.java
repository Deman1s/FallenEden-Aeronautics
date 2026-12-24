package dev.eriksonn.aeronautics.content.particle;

import com.simibubi.create.AllTags.AllBlockTags;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;
import net.minecraft.class_708;
import net.minecraft.class_761;

public class PropellerAirParticle extends class_708 {
   public static final double frictionScale = 0.2;
   public static final int lifeTime = 20;
   private boolean stoppedByCollision;
   boolean isVirtual;

   protected PropellerAirParticle(
      class_638 world, double x, double y, double z, double dx, double dy, double dz, class_4002 sprite, boolean enableCollision, boolean isVirtual
   ) {
      super(world, x, y, z, sprite, world.field_9229.method_43057() * 0.5F);
      this.field_17867 *= 0.75F;
      this.field_3847 = 20;
      this.field_3849 = this.field_3867 = 0.01F;
      this.field_3862 = enableCollision;
      this.isVirtual = isVirtual;
      this.selectSprite(0);
      this.field_3858 = x;
      this.field_3838 = y;
      this.field_3856 = z;
      this.field_3852 = dx;
      this.field_3869 = dy;
      this.field_3850 = dz;
      this.method_3063(x + dx, y + dy, z + dz);
      this.method_3083(0.25F);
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
         this.selectSprite((int)class_3532.method_15363((float)this.field_3866 / this.field_3847 * 8.0F, 0.0F, 7.0F));
         double friction = 0.2 * new class_243(this.field_3852, this.field_3869, this.field_3850).method_1033();
         friction = Math.min(friction, 0.5);
         this.method_3069(this.field_3852, this.field_3869, this.field_3850);
         this.field_3852 *= 1.0 - friction;
         this.field_3869 *= 1.0 - friction;
         this.field_3850 *= 1.0 - friction;
      }
   }

   public void method_3069(double pX, double pY, double pZ) {
      if (!this.stoppedByCollision) {
         double d0 = pX;
         double d1 = pY;
         double d2 = pZ;
         if (this.isVirtual
            && this.field_3862
            && !this.field_3851
               .method_8320(new class_2338((int)Math.floor(this.field_3874 + pX), (int)Math.floor(this.field_3854 + pY), (int)Math.floor(this.field_3871 + pZ)))
               .method_26215()) {
            this.stoppedByCollision = true;
         }

         if (this.field_3862 && (pX != 0.0 || pY != 0.0 || pZ != 0.0)) {
            if (!this.field_3851
               .method_8320(new class_2338((int)Math.floor(this.field_3874 + pX), (int)Math.floor(this.field_3854 + pY), (int)Math.floor(this.field_3871 + pZ)))
               .method_26164(AllBlockTags.FAN_TRANSPARENT.tag)) {
               class_243 vec3 = class_1297.method_20736(null, new class_243(pX, pY, pZ), this.method_3064(), this.field_3851, List.of());
               pX = vec3.field_1352;
               pY = vec3.field_1351;
               pZ = vec3.field_1350;
            } else {
               d0 = pX;
            }
         }

         if (pX != 0.0 || pY != 0.0 || pZ != 0.0) {
            this.method_3067(this.method_3064().method_989(pX, pY, pZ));
            this.method_3072();
         }

         if (Math.abs(d1) >= 1.0E-5F && Math.abs(pY) < 1.0E-5F) {
            this.stoppedByCollision = true;
         }

         this.field_3845 = d1 != pY && d1 < 0.0;
         if (d0 != pX) {
            this.field_3852 = 0.0;
         }

         if (d2 != pZ) {
            this.field_3850 = 0.0;
         }
      }
   }

   public int method_3068(float partialTick) {
      class_2338 blockpos = new class_2338((int)this.field_3874, (int)this.field_3854, (int)this.field_3871);
      return this.field_3851.method_8477(blockpos) ? class_761.method_23794(this.field_3851, blockpos) : 0;
   }

   private void selectSprite(int index) {
      this.method_18141(this.field_17866.method_18138(index, 8));
   }

   public static class Factory implements class_707<PropellerAirParticleData> {
      private final class_4002 spriteSet;

      public Factory(class_4002 animatedSprite) {
         this.spriteSet = animatedSprite;
      }

      public class_703 createParticle(
         PropellerAirParticleData data, class_638 worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed
      ) {
         return new PropellerAirParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet, data.enableCollision, data.isVirtual);
      }
   }
}
