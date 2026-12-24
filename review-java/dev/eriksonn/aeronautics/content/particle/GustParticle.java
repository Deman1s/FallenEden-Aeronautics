package dev.eriksonn.aeronautics.content.particle;

import dev.ryanhcode.sable.api.particle.ParticleSubLevelKickable;
import dev.ryanhcode.sable.mixinterface.particle.ParticleExtension;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_4184;
import net.minecraft.class_4588;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;
import org.joml.Quaterniondc;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class GustParticle extends class_4003 implements ParticleSubLevelKickable {
   private static final float FPS = 16.0F;
   private static final float FRAMES = 8.0F;
   private final Quaternionf orientation;
   private final Quaternionf renderOrientation = new Quaternionf();
   private final Quaternionf subLevelOrientation = new Quaternionf();

   protected GustParticle(class_638 level, double x, double y, double z, Quaternionf orientation) {
      super(level, x, y, z);
      this.orientation = orientation.normalize();
      this.field_17867 = 2.0F;
      this.field_3847 = 9;
      this.field_3841 = 0.25F;
   }

   public void method_3074(class_4588 buffer, class_4184 renderInfo, float partialTicks) {
      this.renderOrientation.set(this.orientation);
      ParticleExtension extension = (ParticleExtension)this;
      if (extension.sable$getTrackingSubLevel() instanceof ClientSubLevel subLevel) {
         Quaterniondc orientation1 = subLevel.renderPose().orientation();
         this.renderOrientation.premul(this.subLevelOrientation.set(orientation1));
      }

      this.method_60373(buffer, renderInfo, this.renderOrientation, partialTicks);
   }

   protected void method_60374(class_4588 buffer, Quaternionf quaternion, float x, float y, float z, float partialTicks) {
      float f = this.method_18132(partialTicks);
      float f1 = this.method_18133();
      float f2 = this.method_18134();
      float f3 = this.method_18135();
      float f4 = this.method_18136();
      int i = this.method_3068(partialTicks);
      this.renderVertex(buffer, quaternion, x, y, z, 1.0F, -1.0F, f, f2, f4, i);
      this.renderVertex(buffer, quaternion, x, y, z, 1.0F, 1.0F, f, f2, f3, i);
      this.renderVertex(buffer, quaternion, x, y, z, -1.0F, 1.0F, f, f1, f3, i);
      this.renderVertex(buffer, quaternion, x, y, z, -1.0F, -1.0F, f, f1, f4, i);
      this.renderVertex(buffer, quaternion, x, y, z, -1.0F, -1.0F, f, f1, f4, i);
      this.renderVertex(buffer, quaternion, x, y, z, -1.0F, 1.0F, f, f1, f3, i);
      this.renderVertex(buffer, quaternion, x, y, z, 1.0F, 1.0F, f, f2, f3, i);
      this.renderVertex(buffer, quaternion, x, y, z, 1.0F, -1.0F, f, f2, f4, i);
   }

   private void renderVertex(
      class_4588 buffer, Quaternionf quaternion, float x, float y, float z, float xOffset, float yOffset, float quadSize, float u, float v, int packedLight
   ) {
      Vector3f vector3f = new Vector3f(xOffset, yOffset, 0.0F).rotate(quaternion).mul(quadSize).add(x, y, z);
      buffer.method_22912(vector3f.x(), vector3f.y(), vector3f.z())
         .method_22913(u, v)
         .method_22915(this.field_3861, this.field_3842, this.field_3859, this.field_3841)
         .method_60803(packedLight);
   }

   protected float method_18133() {
      float offset = this.getFrameOffset(this.getFrame());
      return super.method_18133() + offset;
   }

   protected float method_18134() {
      float offset = this.getFrameOffset(this.getFrame() + 1);
      return super.method_18133() + offset;
   }

   private float getFrameOffset(int frame) {
      float width = this.field_17886.method_4577() - this.field_17886.method_4594();
      float frameWidth = width / 8.0F;
      return frameWidth * frame;
   }

   private int getFrame() {
      float age = this.field_3866 / 20.0F;
      return (int)(age * 16.0F);
   }

   public void method_18140(class_4002 sprite) {
      super.method_18140(sprite);
   }

   public void method_3070() {
      super.method_3070();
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

   public static class Factory implements class_707<GustParticleData> {
      private final class_4002 spriteSet;

      public Factory(class_4002 animatedSprite) {
         this.spriteSet = animatedSprite;
      }

      public class_703 createParticle(GustParticleData data, class_638 worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
         GustParticle particle = new GustParticle(worldIn, x, y, z, data.orientation());
         particle.method_18141(this.spriteSet.method_18139(worldIn.field_9229));
         return particle;
      }
   }
}
