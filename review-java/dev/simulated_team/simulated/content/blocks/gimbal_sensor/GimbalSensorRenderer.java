package dev.simulated_team.simulated.content.blocks.gimbal_sensor;

import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringRenderer;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.util.SimColors;
import dev.simulated_team.simulated.util.SimDirectionUtil;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;
import org.joml.Quaternionf;

public class GimbalSensorRenderer extends SafeBlockEntityRenderer<GimbalSensorBlockEntity> {
   public GimbalSensorRenderer(class_5615 context) {
   }

   protected void renderSafe(GimbalSensorBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      FilteringRenderer.renderOnBlockEntity(be, partialTicks, ms, buffer, light, overlay);
      be.method_10997();
      if (true) {
         class_4588 vb = buffer.getBuffer(class_1921.method_23581());
         Quaternionf Q = be.getBaseQuaternion();
         ms.method_22903();
         ms.method_22904(0.5, 0.0, 0.5);

         for (class_2350 direction : SimDirectionUtil.Y_AXIS_PLANE) {
            ms.method_22903();
            SuperByteBuffer indicator = CachedBuffers.partial(SimPartialModels.GIMBAL_SENSOR_INDICATOR, be.method_11010());
            indicator.rotateToFace(direction);
            indicator.translate(0.0, 0.0, -0.5);
            float signalStrength = Math.max(be.getPower(direction), 0) / 15.0F;
            int color = SimColors.redstone(signalStrength);
            indicator.light(light).color(color).renderInto(ms, buffer.getBuffer(class_1921.method_23581()));
            ms.method_22909();
         }

         ms.method_22909();
         be.applyPrimaryQuaternion(Q, partialTicks);
         this.apply(SimPartialModels.GIMBAL_SENSOR_GIMBAL, be, Q, light, ms, vb);
         be.applySecondaryQuaternion(Q, partialTicks);
         this.apply(SimPartialModels.GIMBAL_SENSOR_COMPASS, be, Q, light, ms, vb);
         be.applyCompassQuaternion(Q, partialTicks);
         this.apply(SimPartialModels.GIMBAL_SENSOR_NEEDLE, be, Q, light, ms, vb);
      }
   }

   private void apply(PartialModel model, GimbalSensorBlockEntity te, Quaternionf Q, int light, class_4587 ms, class_4588 vb) {
      SuperByteBuffer buf = CachedBuffers.partial(model, te.method_11010());
      buf.rotateCentered(Q);
      buf.translate(0.5, 0.5, 0.5);
      buf.light(light).renderInto(ms, vb);
   }
}
