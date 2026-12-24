package dev.simulated_team.simulated.content.blocks.altitude_sensor;

import com.simibubi.create.content.kinetics.base.HorizontalKineticBlock;
import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.ryanhcode.sable.util.SableDistUtil;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.util.SimColors;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_1937;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2738;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_5614.class_5615;
import org.joml.Matrix4f;

public class AltitudeSensorRenderer extends SmartBlockEntityRenderer<AltitudeSensorBlockEntity> {
   public AltitudeSensorRenderer(class_5615 context) {
      super(context);
   }

   public static float calculateLinearDial(float minHeight, float maxHeight, float height) {
      float fraction = (height - minHeight) / (maxHeight - minHeight);
      return Math.min(Math.max(fraction, 0.0F), 1.0F);
   }

   public static void render(
      class_2680 blockState,
      int tickCount,
      float dialValue,
      float visualHeight,
      class_4587 poseStack,
      class_4587 contraptionPose,
      Matrix4f worldLight,
      class_4597 bufferSource,
      int light
   ) {
      class_1937 level = SableDistUtil.getClientLevel();
      class_4588 vb = bufferSource.getBuffer(class_1921.method_23581());
      SuperByteBuffer indicator = CachedBuffers.partial(SimPartialModels.ALTITUDE_SENSOR_INDICATOR, blockState);
      PartialModel box = SimPartialModels.ALTITUDE_SENSOR_LINEAR_CASE;
      PartialModel dial = SimPartialModels.ALTITUDE_SENSOR_LINEAR_HAND;
      boolean isRadial = blockState.method_11654(AltitudeSensorBlock.DIAL) == AltitudeSensorBlock.FaceType.RADIAL;
      if (isRadial) {
         box = SimPartialModels.ALTITUDE_SENSOR_RADIAL_CASE;
         dial = SimPartialModels.ALTITUDE_SENSOR_RADIAL_HAND;
      }

      SuperByteBuffer face = CachedBuffers.partial(box, blockState);
      SuperByteBuffer dialBuffer = CachedBuffers.partial(dial, blockState);
      class_2350 direction = (class_2350)blockState.method_11654(HorizontalKineticBlock.HORIZONTAL_FACING);
      if (contraptionPose != null) {
         face.transform(contraptionPose);
         dialBuffer.transform(contraptionPose);
         indicator.transform(contraptionPose);
      }

      if (isRadial) {
         dialBuffer.rotateCentered(-((float)(visualHeight * Math.PI / 2.0)), direction);
      } else {
         dialBuffer.translate(0.0F, (dialValue * 8.0F - 4.0F) / 16.0F, 0.0F);
      }

      class_2738 attachFace = (class_2738)blockState.method_11654(AltitudeSensorBlock.field_11007);
      float attachFaceAngle = attachFace == class_2738.field_12471 ? 90.0F : (attachFace == class_2738.field_12473 ? 180.0F : 0.0F);
      float time = tickCount + AnimationTickHolder.getPartialTicks();
      float wobbleAngle = (float)(-Math.sin(time * 0.8) * Math.exp(-time / 3.5)) * 0.7F;
      float yRot = !direction.method_10166().equals(class_2351.field_11051)
         ? (float)Math.toRadians(((class_2350)blockState.method_11654(HorizontalKineticBlock.HORIZONTAL_FACING)).method_10153().method_10144())
         : (float)Math.toRadians(((class_2350)blockState.method_11654(HorizontalKineticBlock.HORIZONTAL_FACING)).method_10144());
      ((SuperByteBuffer)face.rotateCentered((float)(yRot + Math.PI), class_2350.field_11036)).rotateCentered(wobbleAngle, class_2350.field_11039);
      ((SuperByteBuffer)dialBuffer.rotateCentered((float)(yRot + Math.PI), class_2350.field_11036)).rotateCentered(wobbleAngle, class_2350.field_11039);
      ((SuperByteBuffer)indicator.rotateCentered((float)(yRot + Math.PI), class_2350.field_11036))
         .rotateCentered((float)Math.toRadians(attachFaceAngle), class_2350.field_11039);
      if (worldLight != null) {
         face.useLevelLight(level, new Matrix4f(worldLight));
         dialBuffer.useLevelLight(level, new Matrix4f(worldLight));
         indicator.useLevelLight(level, new Matrix4f(worldLight));
      }

      face.light(light);
      dialBuffer.light(light);
      indicator.light(light);
      int color = SimColors.redstone(dialValue);
      indicator.color(color);
      face.renderInto(poseStack, vb);
      dialBuffer.renderInto(poseStack, vb);
      indicator.renderInto(poseStack, vb);
   }

   protected void renderSafe(AltitudeSensorBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      super.renderSafe(be, partialTicks, ms, buffer, light, overlay);
      render(be.method_11010(), be.tickCount, be.getValue(), be.getVisualHeight(partialTicks), ms, null, null, buffer, light);
   }
}
