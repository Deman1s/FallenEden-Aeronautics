package dev.simulated_team.simulated.content.blocks.swivel_bearing;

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
import net.minecraft.class_5614.class_5615;

public class SwivelBearingRenderer extends SimKineticBlockEntityRenderer<SwivelBearingBlockEntity> {
   public SwivelBearingRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(SwivelBearingBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      be.method_10997();
      if (true) {
         super.renderSafe(be, partialTicks, ms, buffer, light, overlay);
         class_2680 state = be.method_11010();
         class_2351 axis = ((IRotate)state.method_26204()).getRotationAxis(state);
         SuperByteBuffer cogwheel = kineticRotationTransform(
            CachedBuffers.partialFacingVertical(
               SimPartialModels.SWIVEL_BEARING_COG, state, ((class_2350)be.method_11010().method_11654(SwivelBearingBlock.FACING)).method_10153()
            ),
            be.getExtraKinetics(),
            axis,
            getAngleForBe(be.getExtraKinetics(), be.method_11016(), axis),
            light
         );
         class_4588 vb = buffer.getBuffer(class_1921.method_23577());
         cogwheel.renderInto(ms, vb);
         if (!be.isAssembled()) {
            renderRotatingBuffer(
               be,
               CachedBuffers.partialFacing(SimPartialModels.SHAFT_SIXTEENTH, state, (class_2350)state.method_11654(SwivelBearingBlock.FACING)),
               ms,
               vb,
               light
            );
         }
      }
   }

   protected SuperByteBuffer getRotatedModel(SwivelBearingBlockEntity be, class_2680 state) {
      return CachedBuffers.partialFacing(
         SimPartialModels.SHAFT_SIXTEENTH, state, ((class_2350)be.method_11010().method_11654(SwivelBearingBlock.FACING)).method_10153()
      );
   }
}
