package dev.simulated_team.simulated.content.blocks.lasers.laser_pointer;

import dev.simulated_team.simulated.content.blocks.lasers.AbstractLaserRenderer;
import dev.simulated_team.simulated.content.blocks.lasers.LaserBehaviour;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.index.SimRenderTypes;
import dev.simulated_team.simulated.util.SimColors;
import java.awt.Color;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_156;
import net.minecraft.class_2350;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;
import org.joml.Vector3d;
import org.joml.Vector4f;

public class LaserPointerRenderer extends AbstractLaserRenderer<LaserPointerBlockEntity> {
   public LaserPointerRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(LaserPointerBlockEntity blockEntity, float partialTicks, class_4587 pose, class_4597 buffer, int light, int overlay) {
      Vector4f colors = this.getColors(blockEntity, partialTicks);
      boolean isDarkerThanDark = colors.x == 0.0F && colors.y == 0.0F && colors.z == 0.0F;
      SuperByteBuffer superBuffer;
      if (blockEntity.shouldCast() && !isDarkerThanDark) {
         superBuffer = CachedBuffers.partial(SimPartialModels.LASER_POINTER_LENS_ON, blockEntity.method_11010());
      } else {
         superBuffer = CachedBuffers.partial(SimPartialModels.LASER_POINTER_LENS_OFF, blockEntity.method_11010());
      }

      superBuffer.translate(0.5, 0.5, 0.5);
      superBuffer.rotateToFace((class_2350)blockEntity.method_11010().method_11654(LaserPointerBlock.field_10927));
      superBuffer.translate(-0.5, -0.5, -0.5);
      if (blockEntity.shouldCast()) {
         superBuffer.light(15728880);
      } else {
         superBuffer.light(light);
      }

      superBuffer.disableDiffuse();
      superBuffer.color((int)(colors.x * 255.0F), (int)(colors.z * 255.0F), (int)(colors.y * 255.0F), 255);
      superBuffer.renderInto(pose, buffer.getBuffer(SimRenderTypes.lens()));
      if (!isDarkerThanDark) {
         super.renderSafe(blockEntity, partialTicks, pose, buffer, light, overlay);
      }
   }

   @Override
   public float getLaserScale(LaserBehaviour laser) {
      return 0.48F;
   }

   public Vector4f getColors(LaserPointerBlockEntity blockEntity, float partialTicks) {
      Color c = new Color(blockEntity.laserColor);
      if (blockEntity.isRainbow()) {
         Vector3d baseLCh = SimColors.LabToLCh(SimColors.toOklab(c));
         float t;
         if (blockEntity.isVirtual()) {
            t = (float)(class_156.method_658() % 5000L * 2L * Math.PI / 5000.0);
         } else {
            long timeOff = blockEntity.method_10997().method_8510();
            t = (float)(((float)(timeOff % 100L) + partialTicks) * 2.0F * Math.PI / 100.0);
         }

         c = SimColors.LChOklab(0.8F, 0.3F, (float)(t + baseLCh.z()));
      }

      return new Vector4f(c.getRed() / 255.0F, c.getBlue() / 255.0F, c.getGreen() / 255.0F, blockEntity.getPower() / 60.0F);
   }
}
