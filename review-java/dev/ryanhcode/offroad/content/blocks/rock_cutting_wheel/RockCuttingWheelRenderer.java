package dev.ryanhcode.offroad.content.blocks.rock_cutting_wheel;

import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.contraptions.render.ContraptionMatrices;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import com.simibubi.create.foundation.virtualWorld.VirtualRenderWorld;
import dev.ryanhcode.offroad.index.OffroadPartialModels;
import dev.simulated_team.simulated.content.blocks.util.AbstractDirectionalAxisBlock;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_761;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_5614.class_5615;

public class RockCuttingWheelRenderer extends SafeBlockEntityRenderer<RockCuttingWheelBlockEntity> {
   public RockCuttingWheelRenderer(class_5615 context) {
   }

   private static void transformBuffer(class_2350 facing, boolean alongFirstCoords, SuperByteBuffer wheel) {
      if ((facing.method_10166() == class_2351.field_11051 || facing.method_10166() == class_2351.field_11052) ^ alongFirstCoords) {
         ((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)wheel.rotateCentered(facing.method_23224())).rotateZCenteredDegrees(90.0F))
               .rotateXCenteredDegrees(0.0F))
            .translate(0.625, 0.5, 0.0);
      } else {
         ((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)wheel.rotateCentered(facing.method_23224())).rotateZCenteredDegrees(0.0F))
               .rotateXCenteredDegrees(90.0F))
            .translate(0.0, 0.5, -0.625);
      }
   }

   public static void renderInContraption(MovementContext context, VirtualRenderWorld renderWorld, ContraptionMatrices matrices, class_4597 buffer) {
      class_2680 state = context.state;
      class_2350 facing = (class_2350)state.method_11654(class_2741.field_12525);
      SuperByteBuffer wheel = CachedBuffers.partial(OffroadPartialModels.ROCK_CUTTING_WHEEL_WHEEL, state);
      wheel.transform(matrices.getModel());
      transformBuffer(facing, (Boolean)state.method_11654(AbstractDirectionalAxisBlock.AXIS_ALONG_FIRST_COORDINATE), wheel);
      wheel.rotateYCenteredDegrees(((LerpedFloat)context.temporaryData).getValue(AnimationTickHolder.getPartialTicks(context.world)));
      wheel.light(class_761.method_23794(renderWorld, context.localPos))
         .useLevelLight(context.world, matrices.getWorld())
         .renderInto(matrices.getViewProjection(), buffer.getBuffer(class_1921.method_23577()));
   }

   protected void renderSafe(RockCuttingWheelBlockEntity blockEntity, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      class_2680 state = blockEntity.method_11010();
      SuperByteBuffer wheel = CachedBuffers.partial(OffroadPartialModels.ROCK_CUTTING_WHEEL_WHEEL, state);
      ms.method_22903();
      transformBuffer(
         (class_2350)state.method_11654(class_2741.field_12525), (Boolean)state.method_11654(AbstractDirectionalAxisBlock.AXIS_ALONG_FIRST_COORDINATE), wheel
      );
      if (blockEntity.isVirtual()) {
         wheel.rotateYCenteredDegrees(blockEntity.getAnimatedSpeed(partialTicks));
      }

      wheel.light(light).renderInto(ms, buffer.getBuffer(class_1921.method_23577()));
      ms.method_22909();
   }
}
