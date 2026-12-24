package dev.simulated_team.simulated.content.blocks.analog_transmission;

import com.simibubi.create.content.kinetics.base.IRotate;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_5614.class_5615;

public class AnalogTransmissionRenderer extends SimKineticBlockEntityRenderer<AnalogTransmissionBlockEntity> {
   public AnalogTransmissionRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(AnalogTransmissionBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      be.method_10997();
      if (true) {
         super.renderSafe(be, partialTicks, ms, buffer, light, overlay);
         class_2680 state = be.method_11010();
         class_2351 axis = ((IRotate)state.method_26204()).getRotationAxis(state);
         SuperByteBuffer cogwheel = kineticRotationTransform(
            CachedBuffers.partialFacingVertical(
               SimPartialModels.ANALOG_TRANSMISSION_COG,
               state,
               class_2350.method_10169((class_2351)state.method_11654(AnalogTransmissionBlock.AXIS), class_2352.field_11056)
            ),
            be.getExtraKinetics(),
            axis,
            getAngleForBe(be.getExtraKinetics(), be.method_11016(), axis),
            light
         );
         cogwheel.renderInto(ms, buffer.getBuffer(class_1921.method_23577()));
         class_4588 vb = buffer.getBuffer(class_1921.method_23577());
         renderRotatingKineticBlock(be, shaft(getRotationAxisOf(be)), ms, vb, light);
      }
   }

   protected class_2680 getRenderedBlockState(AnalogTransmissionBlockEntity be) {
      return shaft(getRotationAxisOf(be));
   }
}
