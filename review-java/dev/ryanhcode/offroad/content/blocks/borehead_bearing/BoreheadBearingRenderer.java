package dev.ryanhcode.offroad.content.blocks.borehead_bearing;

import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.data.Iterate;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_5614.class_5615;

public class BoreheadBearingRenderer extends SimKineticBlockEntityRenderer<BoreheadBearingBlockEntity> {
   public BoreheadBearingRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(BoreheadBearingBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      be.method_10997();
      if (true) {
         class_2680 state = be.method_11010();
         float time = AnimationTickHolder.getRenderTime(be.method_10997());
         class_2351 rotationAxis = getRotationAxisOf(be);

         for (class_2350 direction : Iterate.directionsInAxis(rotationAxis)) {
            SuperByteBuffer dirShaft = CachedBuffers.partialFacing(SimKineticBlockEntityRenderer.createShaftHalf(), state, direction);
            float offset = getRotationOffsetForPosition(be, be.method_11016(), rotationAxis);
            float angle = 0.0F;
            if (be.getSpeed() != 0.0F) {
               angle = direction.method_10171().method_10181() * (time * be.getSpeed() * 3.0F / 10.0F) % 360.0F;
            }

            angle += offset;
            angle = angle / 180.0F * (float) Math.PI;
            kineticRotationTransform(dirShaft, be, rotationAxis, angle, light);
            dirShaft.renderInto(ms, buffer.getBuffer(class_1921.method_23577()));
         }

         class_2350 facing = (class_2350)state.method_11654(class_2741.field_12525);
         SuperByteBuffer bearingTop = CachedBuffers.partial(SimKineticBlockEntityRenderer.createBearingTop(), state);
         float interpolatedAngle = be.getInterpolatedAngle(partialTicks - 1.0F);
         kineticRotationTransform(bearingTop, be, facing.method_10166(), (float)(interpolatedAngle / 180.0F * Math.PI), light);
         if (facing.method_10166().method_10179()) {
            bearingTop.rotateCentered(AngleHelper.rad(AngleHelper.horizontalAngle(facing.method_10153())), class_2350.field_11036);
         }

         bearingTop.rotateCentered(AngleHelper.rad(-90.0F - AngleHelper.verticalAngle(facing)), class_2350.field_11034);
         bearingTop.renderInto(ms, buffer.getBuffer(class_1921.method_23577()));
      }
   }

   protected class_2680 getRenderedBlockState(BoreheadBearingBlockEntity be) {
      return shaft(getRotationAxisOf(be));
   }
}
