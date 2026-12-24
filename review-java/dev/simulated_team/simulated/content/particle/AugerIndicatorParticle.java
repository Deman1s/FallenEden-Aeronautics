package dev.simulated_team.simulated.content.particle;

import com.simibubi.create.content.equipment.goggles.GogglesItem;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.math.VecHelper;
import net.createmod.catnip.theme.Color;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4002;
import net.minecraft.class_4184;
import net.minecraft.class_4588;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;
import net.minecraft.class_708;
import net.minecraft.class_746;

public class AugerIndicatorParticle extends class_708 {
   protected float radius;
   protected float radius1;
   protected float radius2;
   protected float angleOffset;
   protected float speed;
   protected class_2350 direction;
   protected class_243 origin;
   protected class_243 offset;
   protected boolean isVisible;

   protected AugerIndicatorParticle(
      class_638 level,
      double x,
      double y,
      double z,
      int color,
      float radius1,
      float radius2,
      float angle,
      float speed,
      class_2350 direction,
      int lifeSpan,
      boolean isVisible,
      class_4002 sprite
   ) {
      super(level, x, y, z, sprite, 0.0F);
      this.field_3852 = 0.0;
      this.field_3869 = 0.0;
      this.field_3850 = 0.0;
      class_2382 normal = direction.method_10163();
      this.origin = new class_243(x - normal.method_10263() * 0.5, y - normal.method_10264() * 0.5, z - normal.method_10260() * 0.5);
      this.field_17867 *= 0.75F;
      this.field_3847 = lifeSpan + this.field_3840.method_43048(32);
      this.method_3092(color);
      this.method_3093(Color.mixColors(color, 16777215, 0.5F));
      this.method_18142(sprite);
      this.radius1 = radius1;
      this.radius = radius1;
      this.radius2 = radius2;
      this.angleOffset = angle;
      this.speed = speed;
      this.direction = direction;
      this.isVisible = isVisible;
      this.offset = direction.method_10166().method_10179() ? new class_243(0.0, 1.0, 0.0) : new class_243(1.0, 0.0, 0.0);
      this.method_3069(0.0, 0.0, 0.0);
      this.field_3858 = this.field_3874;
      this.field_3838 = this.field_3854;
      this.field_3856 = this.field_3871;
   }

   public void method_3070() {
      super.method_3070();
      this.radius = this.radius + (this.radius2 - this.radius) * 0.1F;
   }

   public void method_3074(class_4588 buffer, class_4184 renderInfo, float partialTicks) {
      if (this.isVisible) {
         super.method_3074(buffer, renderInfo, partialTicks);
      }
   }

   public void method_3069(double x, double y, double z) {
      float time = AnimationTickHolder.getTicks(this.field_3851);
      float angle = time * this.speed % 360.0F - this.speed / 2.0F * this.field_3866 * ((float)this.field_3866 / this.field_3847);
      if (this.speed < 0.0F && this.direction.method_10166().method_10178()) {
         angle += 180.0F;
      }

      angle += this.angleOffset * 360.0F;
      class_243 position = VecHelper.rotate(this.offset.method_1021(this.radius), angle, this.direction.method_10166())
         .method_1019(this.origin)
         .method_1019(class_243.method_24954(this.direction.method_10163()).method_1021((double)this.field_3866 / this.field_3847));
      this.field_3874 = position.field_1352;
      this.field_3854 = position.field_1351;
      this.field_3871 = position.field_1350;
   }

   public static class Factory implements class_707<AugerIndicatorParticleData> {
      private final class_4002 spriteSet;

      public Factory(class_4002 animatedSprite) {
         this.spriteSet = animatedSprite;
      }

      public class_703 createParticle(
         AugerIndicatorParticleData data, class_638 worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed
      ) {
         class_310 mc = class_310.method_1551();
         class_746 player = mc.field_1724;
         boolean visible = worldIn != mc.field_1687 || player != null && GogglesItem.isWearingGoggles(player);
         return new AugerIndicatorParticle(
            worldIn, x, y, z, data.color, data.radius1, data.radius2, data.angleOffset, data.speed, data.direction, data.lifeSpan, visible, this.spriteSet
         );
      }
   }
}
