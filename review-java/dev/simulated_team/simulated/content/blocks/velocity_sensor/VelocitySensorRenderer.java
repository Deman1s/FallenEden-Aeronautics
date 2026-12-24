package dev.simulated_team.simulated.content.blocks.velocity_sensor;

import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import dev.simulated_team.simulated.content.blocks.util.AbstractDirectionalAxisBlock;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.util.SimColors;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_5614.class_5615;

public class VelocitySensorRenderer extends SafeBlockEntityRenderer<VelocitySensorBlockEntity> {
   public VelocitySensorRenderer(class_5615 context) {
   }

   protected void renderSafe(VelocitySensorBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      class_4588 vb = buffer.getBuffer(class_1921.method_23579());
      class_2680 state = be.method_11010();
      SuperByteBuffer diode = CachedBuffers.partial(SimPartialModels.VELOCITY_SENSOR_DIODE, state);
      SuperByteBuffer fan = CachedBuffers.partial(SimPartialModels.VELOCITY_SENSOR_FAN, state);
      boolean front = (Integer)state.method_11654(VelocitySensorBlock.POWERED) == 1;
      boolean axis = (Boolean)state.method_11654(VelocitySensorBlock.AXIS_ALONG_FIRST_COORDINATE);

      front = switch ((class_2350)state.method_11654(VelocitySensorBlock.field_10927)) {
         case field_11043, field_11034 -> !front;
         case field_11035, field_11033 -> axis == front;
         case field_11039 -> axis != front;
         case field_11036 -> front;
         default -> throw new MatchException(null, null);
      };
      float signalStrength = be.getRedstoneStrength() / 15.0F;
      int color = SimColors.redstone(signalStrength);
      this.transform(diode, state);
      diode.light(light).color(front ? color : SimColors.REDSTONE_OFF).renderInto(ms, vb);
      this.transform(diode, state);
      diode.rotateCenteredDegrees(180.0F, class_2351.field_11052);
      diode.light(light).color(front ? SimColors.REDSTONE_OFF : color).renderInto(ms, vb);
      this.transform((SuperByteBuffer)fan.rotateCentered(be.getFanAngle(partialTicks), AbstractDirectionalAxisBlock.getDirectionOfAxis(state)), state);
      fan.light(light).renderInto(ms, vb);
   }

   private void transform(SuperByteBuffer diode, class_2680 state) {
      class_2350 dir = (class_2350)state.method_11654(VelocitySensorBlock.field_10927);
      boolean axis = (Boolean)state.method_11654(VelocitySensorBlock.AXIS_ALONG_FIRST_COORDINATE);
      if (axis == (dir.method_10148() == 0)) {
         diode.rotateCenteredDegrees(90.0F, (class_2350)state.method_11654(VelocitySensorBlock.field_10927));
      }

      diode.rotateCentered(dir.method_23224());
   }
}
