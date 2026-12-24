package dev.eriksonn.aeronautics.content.particle;

import dev.ryanhcode.sable.api.particle.ParticleSubLevelKickable;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;

public class AirPoofParticle extends class_4003 implements ParticleSubLevelKickable {
   protected AirPoofParticle(class_638 level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
      super(level, x, y, z, xSpeed, ySpeed, zSpeed);
      this.field_3841 = level.field_9229.method_43057() * 0.2F + 0.3F;
      this.field_3852 = xSpeed;
      this.field_3869 = ySpeed;
      this.field_3850 = zSpeed;
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   public boolean sable$shouldKickFromTracking() {
      return false;
   }

   public boolean sable$shouldCollideWithTrackingSubLevel() {
      return false;
   }

   public record Factory(class_4002 spriteSet) implements class_707<AirPoofParticleData> {
      public class_703 createParticle(AirPoofParticleData data, class_638 worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
         AirPoofParticle particle = new AirPoofParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed);
         particle.method_18140(this.spriteSet);
         return particle;
      }
   }
}
