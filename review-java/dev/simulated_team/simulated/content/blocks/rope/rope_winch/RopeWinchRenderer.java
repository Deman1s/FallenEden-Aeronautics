package dev.simulated_team.simulated.content.blocks.rope.rope_winch;

import com.simibubi.create.content.kinetics.base.DirectionalAxisKineticBlock;
import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringRenderer;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import dev.simulated_team.simulated.content.blocks.rope.strand.client.RopeStrandRenderer;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.index.SimSpriteShifts;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SpriteShiftEntry;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_5614.class_5615;

public class RopeWinchRenderer extends SafeBlockEntityRenderer<RopeWinchBlockEntity> {
   public RopeWinchRenderer(class_5615 context) {
   }

   private static SuperByteBuffer transform(SuperByteBuffer buffer, class_2680 state, boolean axisDirectionMatters) {
      class_2350 facing = (class_2350)state.method_11654(DirectionalKineticBlock.FACING);
      float zRotLast = axisDirectionMatters
            && state.method_11654(DirectionalAxisKineticBlock.AXIS_ALONG_FIRST_COORDINATE) ^ facing.method_10166() == class_2351.field_11051
         ? 90.0F
         : 0.0F;
      float yRot = AngleHelper.horizontalAngle(facing)
         + (!state.method_11654(DirectionalAxisKineticBlock.AXIS_ALONG_FIRST_COORDINATE) && facing.method_10166() == class_2351.field_11052 ? 90.0F : 0.0F);
      float zRot = facing == class_2350.field_11036 ? 270.0F : (facing == class_2350.field_11033 ? 90.0F : 0.0F);
      buffer.rotateCentered((float)(zRot / 180.0F * Math.PI), class_2350.field_11035);
      buffer.rotateCentered((float)(yRot / 180.0F * Math.PI), class_2350.field_11036);
      buffer.rotateCentered((float)(zRotLast / 180.0F * Math.PI), class_2350.field_11035);
      return buffer;
   }

   public boolean shouldRenderOffScreen(RopeWinchBlockEntity be) {
      return true;
   }

   public boolean shouldRender(RopeWinchBlockEntity pBlockEntity, class_243 pCameraPos) {
      return true;
   }

   protected void renderSafe(RopeWinchBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      FilteringRenderer.renderOnBlockEntity(be, partialTicks, ms, buffer, light, overlay);
      this.renderComponents(be, partialTicks, ms, buffer, light, overlay);
   }

   protected void renderComponents(RopeWinchBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      ms.method_22903();
      class_4588 vb = buffer.getBuffer(class_1921.method_23577());
      class_2680 state = be.method_11010();
      SuperByteBuffer shaft = CachedBuffers.partial(SimPartialModels.ROPE_WINCH_SHAFT, state);
      SuperByteBuffer ropeCoil = CachedBuffers.partial(SimPartialModels.ROPE_WINCH_ROPE_COIL, state);
      class_2351 axis = SimKineticBlockEntityRenderer.getRotationAxisOf(be);
      float angle = SimKineticBlockEntityRenderer.getAngleForBe(be, be.method_11016(), axis);
      SimKineticBlockEntityRenderer.kineticRotationTransform(shaft, be, axis, angle, light);
      transform(shaft, state, true).renderInto(ms, vb);
      if (be.getRopeHolder().isAttached() || be.isVirtual() && be.getRopeHolder().renderAttached) {
         ropeCoil.light(light);
         class_2350 facing = (class_2350)state.method_11654(DirectionalKineticBlock.FACING);
         float speed;
         if (facing == class_2350.field_11033) {
            speed = facing.method_10171() == class_2352.field_11060 ? 1.0F : -1.0F;
         } else {
            speed = facing.method_10171() == class_2352.field_11060 == state.method_11654(DirectionalAxisKineticBlock.AXIS_ALONG_FIRST_COORDINATE)
               ? 1.0F
               : -1.0F;
         }

         coilScroll(ropeCoil, this.getCoilShift(), be.clientAngle.getValue(partialTicks), speed);
         transform(ropeCoil, state, true).renderInto(ms, vb);
      }

      ms.method_22909();
      RopeStrandRenderer.render(be, be.getRopeHolder(), partialTicks, ms, buffer);
   }

   private static void coilScroll(SuperByteBuffer coil, SpriteShiftEntry shift, float offset, float speedModifier) {
      if (offset != 0.0F) {
         float spriteSize = shift.getTarget().method_4575() - shift.getTarget().method_4593();
         offset *= speedModifier / 2.0F;
         double scroll = -(offset + 0.1875F) - Math.floor((offset + 0.1875F) * -2.0F) / 2.0;
         coil.shiftUVScrolling(shift, (float)scroll * spriteSize);
      }
   }

   protected SpriteShiftEntry getCoilShift() {
      return SimSpriteShifts.ROPE_WINCH_COIL;
   }
}
