package dev.simulated_team.simulated.content.blocks.lasers.optical_sensor;

import dev.simulated_team.simulated.content.blocks.lasers.AbstractLaserRenderer;
import dev.simulated_team.simulated.content.blocks.lasers.LaserBehaviour;
import net.minecraft.class_239;
import net.minecraft.class_5614.class_5615;
import org.joml.Vector4f;

public class OpticalSensorRenderer extends AbstractLaserRenderer<OpticalSensorBlockEntity> {
   public OpticalSensorRenderer(class_5615 context) {
      super(context);
   }

   public Vector4f getColors(OpticalSensorBlockEntity blockEntity, float partialTicks) {
      Vector4f laserColor = new Vector4f(0.75F, 0.15F, 0.15F, 0.4F * blockEntity.getOpacity());
      if ((Boolean)blockEntity.method_11010().method_11654(OpticalSensorBlock.POWERED)) {
         laserColor.set(0.0F, 0.05F, 0.8F, 0.4F * blockEntity.getOpacity());
      }

      return laserColor;
   }

   @Override
   public float getLaserScale(LaserBehaviour laser) {
      return 0.378F;
   }

   @Override
   public class_239 getRenderedHitResult(LaserBehaviour laser) {
      return laser.getBlockHitResult();
   }
}
