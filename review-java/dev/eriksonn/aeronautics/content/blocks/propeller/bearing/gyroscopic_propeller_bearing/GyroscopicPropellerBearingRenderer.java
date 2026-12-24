package dev.eriksonn.aeronautics.content.blocks.propeller.bearing.gyroscopic_propeller_bearing;

import com.simibubi.create.content.contraptions.bearing.BearingBlock;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.eriksonn.aeronautics.index.AeroPartialModels;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_5614.class_5615;
import org.joml.Quaternionf;

public class GyroscopicPropellerBearingRenderer extends SimKineticBlockEntityRenderer<GyroscopicPropellerBearingBlockEntity> {
   public GyroscopicPropellerBearingRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(GyroscopicPropellerBearingBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      be.method_10997();
      if (true) {
         super.renderSafe(be, partialTicks, ms, buffer, light, overlay);
         class_2350 facing = (class_2350)be.method_11010().method_11654(class_2741.field_12525);
         class_243 normal = new class_243(facing.method_10148(), facing.method_10164(), facing.method_10165());
         Quaternionf tiltQuat = new Quaternionf(be.previousTiltQuat).slerp(be.tiltQuat, partialTicks);
         Quaternionf Q = new Quaternionf(tiltQuat);
         Q.conjugate();
         Q.mul(new Quaternionf((float)normal.field_1352, (float)normal.field_1351, (float)normal.field_1350, 0.0F));
         Q.mul(tiltQuat);
         class_243 contraptionNormal = new class_243(Q.x(), Q.y(), Q.z());
         PartialModel top = AeroPartialModels.BEARING_PLATE_METAL;
         SuperByteBuffer superBuffer = CachedBuffers.partial(top, be.method_11010());
         superBuffer.translate(normal.method_1021(0.25));
         superBuffer.rotateCentered(tiltQuat);
         superBuffer.translate(normal.method_1021(-0.25));
         float interpolatedAngle = be.getInterpolatedAngle(partialTicks - 1.0F);
         kineticRotationTransform(superBuffer, be, facing.method_10166(), (float)(interpolatedAngle / 180.0F * Math.PI), light);
         if (facing.method_10166().method_10179()) {
            superBuffer.rotateCentered(AngleHelper.rad(AngleHelper.horizontalAngle(facing.method_10153())), class_2350.field_11036);
         }

         superBuffer.rotateCentered(AngleHelper.rad(-90.0F - AngleHelper.verticalAngle(facing)), class_2350.field_11034);
         superBuffer.renderInto(ms, buffer.getBuffer(class_1921.method_23577()));

         for (int i = 0; i < 4; i++) {
            SuperByteBuffer headBuffer = CachedBuffers.partial(AeroPartialModels.GYRO_BEARING_PISTON_HEAD, be.method_11010());
            SuperByteBuffer poleBuffer = CachedBuffers.partial(AeroPartialModels.GYRO_BEARING_PISTON_POLE, be.method_11010());
            class_243 originalPos = VecHelper.rotate(new class_243(0.36875, 0.0, 0.0), -90 * i, class_2351.field_11052);
            class_243 translatedPos = originalPos;
            if (facing.method_10166().method_10179()) {
               translatedPos = VecHelper.rotate(originalPos, AngleHelper.horizontalAngle(facing), class_2351.field_11051);
               translatedPos = VecHelper.rotate(translatedPos, -90.0F + AngleHelper.verticalAngle(facing), class_2351.field_11048);
            }

            double translateDistance = translatedPos.method_1026(contraptionNormal) / normal.method_1026(contraptionNormal);
            translatedPos = translatedPos.method_1019(normal.method_1021(translateDistance + 0.1875));
            headBuffer.translate(translatedPos);
            headBuffer.translate(0.5F, 0.5F, 0.5F);
            poleBuffer.translate(translatedPos);
            poleBuffer.translate(0.5F, 0.5F, 0.5F);
            headBuffer.rotate(tiltQuat);
            int j = i;
            if (facing == class_2350.field_11033) {
               if (i % 2 == 0) {
                  headBuffer.rotate(AngleHelper.rad(180.0), class_2350.field_11034);
                  poleBuffer.rotate(AngleHelper.rad(180.0), class_2350.field_11034);
               } else {
                  headBuffer.rotate(AngleHelper.rad(180.0), class_2350.field_11035);
                  poleBuffer.rotate(AngleHelper.rad(180.0), class_2350.field_11035);
               }
            }

            if (facing.method_10166().method_10179()) {
               headBuffer.rotate(AngleHelper.rad(AngleHelper.horizontalAngle(facing.method_10153())), class_2350.field_11036);
               poleBuffer.rotate(AngleHelper.rad(AngleHelper.horizontalAngle(facing.method_10153())), class_2350.field_11036);
               headBuffer.rotate(AngleHelper.rad(-90.0F + AngleHelper.verticalAngle(facing)), class_2350.field_11034);
               poleBuffer.rotate(AngleHelper.rad(-90.0F + AngleHelper.verticalAngle(facing)), class_2350.field_11034);
               j = 2 - i;
            }

            poleBuffer.translate(0.0, 0.03125, 0.0);
            headBuffer.rotate(AngleHelper.rad(-90 * j), class_2350.field_11036);
            poleBuffer.rotate(AngleHelper.rad(-90 * j), class_2350.field_11036);
            headBuffer.light(light).renderInto(ms, buffer.getBuffer(class_1921.method_23577()));
            poleBuffer.light(light).renderInto(ms, buffer.getBuffer(class_1921.method_23577()));
         }
      }
   }

   protected SuperByteBuffer getRotatedModel(GyroscopicPropellerBearingBlockEntity be, class_2680 state) {
      return CachedBuffers.partialFacing(
         SimKineticBlockEntityRenderer.createShaftHalf(), state, ((class_2350)be.method_11010().method_11654(BearingBlock.FACING)).method_10153()
      );
   }
}
