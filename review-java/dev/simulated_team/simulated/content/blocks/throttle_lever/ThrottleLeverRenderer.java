package dev.simulated_team.simulated.content.blocks.throttle_lever;

import com.simibubi.create.content.redstone.analogLever.AnalogLeverBlock;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.mixin.accessor.LevelRendererAccessor;
import dev.simulated_team.simulated.util.SimColors;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2341;
import net.minecraft.class_2350;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2738;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;

public class ThrottleLeverRenderer extends SafeBlockEntityRenderer<ThrottleLeverBlockEntity> {
   protected static final double ANGLE_LIMIT = 40.0;

   public ThrottleLeverRenderer(class_5615 context) {
   }

   public static void transformHandleExternal(ThrottleLeverBlockEntity blockEntity, float partialTicks, class_4587 ms) {
      float state = blockEntity.clientAngle.getValue(partialTicks);
      class_2738 face = (class_2738)blockEntity.method_11010().method_11654(class_2341.field_11007);
      float angle = (float)((state / 15.0F * 80.0 - 40.0) / 180.0 * Math.PI);
      if (face == class_2738.field_12471) {
         angle = -angle;
      }

      PoseTransformStack stack = TransformStack.of(ms);
      transform(stack, blockEntity.method_11010());
      ((PoseTransformStack)((PoseTransformStack)stack.translate(0.5, 0.1875, 0.5)).rotateX(angle)).translateBack(0.5, 0.1875, 0.5);
   }

   protected void renderSafe(ThrottleLeverBlockEntity be, float partialTicks, class_4587 ms, class_4597 bufferSource, int light, int overlay) {
      class_2680 leverState = be.method_11010();
      float state = be.clientAngle.getValue(partialTicks);
      class_2738 face = (class_2738)be.method_11010().method_11654(class_2341.field_11007);
      float angle = (float)((state / 15.0F * 80.0 - 40.0) / 180.0 * Math.PI);
      if (face == class_2738.field_12471) {
         angle = -angle;
      }

      be.method_10997();
      if (true) {
         class_4588 vb = bufferSource.getBuffer(class_1921.method_23579());
         SuperByteBuffer handle = CachedBuffers.partial(SimPartialModels.THROTTLE_LEVER_HANDLE, leverState);
         SuperByteBuffer button = CachedBuffers.partial(SimPartialModels.THROTTLE_LEVER_BUTTON, leverState);
         float signalStrength = Math.max(0.0F, be.state / 15.0F);
         SuperByteBuffer diode = CachedBuffers.partial(SimPartialModels.THROTTLE_LEVER_DIODE, leverState);
         int color = SimColors.redstone(signalStrength);
         double buttonAngle = be.clientPressedLerp.getValue(partialTicks) * -7.0F;
         transform(handle, leverState);
         transform(button, leverState);
         transform(diode, leverState);
         this.transformHandleExternal(handle, angle, face);
         handle.light(light).renderInto(ms, vb);
         ((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)this.transformHandleExternal(button, angle, face).translate(0.0F, 0.875F, 0.5F))
                  .rotateXDegrees((float)buttonAngle))
               .translateBack(0.0F, 0.875F, 0.5F))
            .light(light)
            .renderInto(ms, vb);
         diode.light(light).color(color).renderInto(ms, vb);
      }

      class_310 minecraft = class_310.method_1551();
      if (!be.isVirtual() && minecraft.field_1765 instanceof class_3965 hitResult && hitResult.method_17777().equals(be.method_11016())) {
         renderOutline(be, ms, bufferSource, angle);
      }
   }

   private static void renderOutline(ThrottleLeverBlockEntity be, class_4587 ms, class_4597 bufferSource, float angle) {
      class_4588 consumer = bufferSource.getBuffer(class_1921.method_23594());
      class_265 leverShape = ((ThrottleLeverBlock)SimBlocks.THROTTLE_LEVER.get()).getHandleShape(SimBlocks.THROTTLE_LEVER.getDefaultState());
      ms.method_22903();
      PoseTransformStack stack = TransformStack.of(ms);
      transform(stack, be.method_11010());
      ((PoseTransformStack)((PoseTransformStack)stack.translate(0.5, 0.1875, 0.5)).rotateX(angle)).translateBack(0.5, 0.1875, 0.5);
      LevelRendererAccessor.invokeRenderShape(ms, consumer, leverShape, 0.0, 0.0, 0.0, 0.0F, 0.0F, 0.0F, 0.4F);
      ms.method_22909();
   }

   private <T extends TransformStack<T>> TransformStack<T> transformHandleExternal(TransformStack<T> buffer, float angle, class_2738 face) {
      return (TransformStack<T>)((TransformStack)((TransformStack)((TransformStack)buffer.translate(0.5F, 0.1875F, 0.5F)).rotateX(angle))
            .translateBack(0.5F, 0.1875F, 0.5F))
         .rotateCentered(face == class_2738.field_12471 ? (float) Math.PI : 0.0F, class_2350.field_11036);
   }

   private static <T extends TransformStack<T>> TransformStack<T> transform(TransformStack<T> buffer, class_2680 leverState) {
      class_2738 attached = (class_2738)leverState.method_11654(AnalogLeverBlock.field_11007);
      class_2350 facing = (class_2350)leverState.method_11654(AnalogLeverBlock.field_11177);

      float rX = switch (attached) {
         case field_12475 -> 0.0F;
         case field_12471 -> 90.0F;
         default -> 180.0F;
      };
      float rY = AngleHelper.horizontalAngle(facing);
      buffer.rotateCentered((float)(rY / 180.0F * Math.PI), class_2350.field_11036);
      buffer.rotateCentered((float)(rX / 180.0F * Math.PI), class_2350.field_11034);
      buffer.rotateCentered(attached == class_2738.field_12473 ? (float) Math.PI : 0.0F, class_2350.field_11036);
      return buffer;
   }
}
