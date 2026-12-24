package dev.simulated_team.simulated.util.render;

import com.simibubi.create.AllPartialModels;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_5614.class_5615;

public abstract class SimKineticBlockEntityRenderer<T extends KineticBlockEntity> extends SafeBlockEntityRenderer<T> {
   protected SimKineticBlockEntityRenderer(class_5615 context) {
   }

   protected void renderSafe(T be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      be.method_10997();
      if (true) {
         class_2680 state = this.getRenderedBlockState(be);
         class_1921 type = this.getRenderType(be, state);
         if (type != null) {
            renderRotatingBuffer(be, this.getRotatedModel(be, state), ms, buffer.getBuffer(type), light);
         }
      }
   }

   protected class_2680 getRenderedBlockState(T be) {
      return shaft(getRotationAxisOf(be));
   }

   protected class_1921 getRenderType(T be, class_2680 state) {
      return class_1921.method_23577();
   }

   protected SuperByteBuffer getRotatedModel(T be, class_2680 state) {
      return CachedBuffers.block(this.getRenderedBlockState(be));
   }

   public static void renderRotatingKineticBlock(KineticBlockEntity be, class_2680 state, class_4587 ms, class_4588 consumer, int light) {
      renderRotatingBuffer(be, CachedBuffers.block(state), ms, consumer, light);
   }

   public static void renderRotatingBuffer(KineticBlockEntity be, SuperByteBuffer buffer, class_4587 ms, class_4588 consumer, int light) {
      class_2351 axis = getRotationAxisOf(be);
      ((SuperByteBuffer)buffer.rotateCentered(getAngleForBe(be, be.method_11016(), axis), class_2350.method_10156(class_2352.field_11056, axis)))
         .light(light)
         .renderInto(ms, consumer);
   }

   public static SuperByteBuffer kineticRotationTransform(SuperByteBuffer buffer, KineticBlockEntity be, class_2351 axis, float angle, int light) {
      return ((SuperByteBuffer)buffer.rotateCentered(angle, class_2350.method_10156(class_2352.field_11056, axis))).light(light);
   }

   public static float getAngleForBe(KineticBlockEntity be, class_2338 pos, class_2351 axis) {
      return KineticBlockEntityRenderer.getAngleForBe(be, pos, axis);
   }

   public static PartialModel modern(PartialModel legacy) {
      return legacy;
   }

   public static PartialModel createShaftHalf() {
      return modern(AllPartialModels.SHAFT_HALF);
   }

   public static PartialModel createBearingTop() {
      return modern(AllPartialModels.BEARING_TOP);
   }

   public static float getRotationOffsetForPosition(KineticBlockEntity be, class_2338 pos, class_2351 axis) {
      return KineticBlockEntityRenderer.getRotationOffsetForPosition(be, pos, axis);
   }

   public static class_2351 getRotationAxisOf(KineticBlockEntity be) {
      return KineticBlockEntityRenderer.getRotationAxisOf(be);
   }

   public static class_2680 shaft(class_2351 axis) {
      return KineticBlockEntityRenderer.shaft(axis);
   }
}
