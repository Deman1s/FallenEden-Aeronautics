package dev.simulated_team.simulated.mixin.diagram;

import dev.simulated_team.simulated.mixin_interface.diagram.LightTextureExtension;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_310;
import net.minecraft.class_765;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({class_765.class})
public abstract class LightTextureMixin implements LightTextureExtension {
   @Shadow
   private boolean field_4135;
   @Shadow
   @Final
   private class_1043 field_4138;
   @Shadow
   @Final
   private class_310 field_4137;
   @Shadow
   @Final
   private class_1011 field_4133;

   @Shadow
   protected static void method_46557(Vector3f color) {
   }

   @Shadow
   protected abstract float method_23795(float var1);

   @Unique
   private static float simulated$getBrightness(int lightLevel) {
      float f = lightLevel / 15.0F;
      return f / (4.0F - 3.0F * f);
   }

   @Override
   public void simulated$makeDiagramLightTexture(float brightnessMultiplier) {
      Vector3f color = new Vector3f();

      for (int x = 0; x < 16; x++) {
         for (int y = 0; y < 16; y++) {
            float brightness = simulated$getBrightness(y) * 0.6F + 0.15F;
            float brightnessG = brightness * ((brightness * 0.6F + 0.4F) * 0.6F + 0.4F);
            float brightnessB = brightness * (brightness * brightness * 0.6F + 0.4F);
            color.set(brightness, brightnessG, brightnessB);
            color.lerp(new Vector3f(0.99F, 1.12F, 1.0F), 0.25F);
            method_46557(color);
            float gamma = 0.55F;
            Vector3f notGamma = new Vector3f(this.method_23795(color.x), this.method_23795(color.y), this.method_23795(color.z));
            color.lerp(notGamma, Math.max(0.0F, 0.55F));
            color.lerp(new Vector3f(0.75F, 0.75F, 0.75F), 0.04F);
            method_46557(color);
            color.mul(255.0F);
            color.mul(brightnessMultiplier);
            int r = (int)color.x();
            int g = (int)color.y();
            int b = (int)color.z();
            this.field_4133.method_4305(y, x, 0xFF000000 | b << 16 | g << 8 | r);
         }
      }

      this.field_4135 = true;
      this.field_4138.method_4524();
   }
}
