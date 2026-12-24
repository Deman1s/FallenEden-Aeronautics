package dev.simulated_team.simulated.content.blocks.auger_shaft;

import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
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
import net.minecraft.class_7833;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_5614.class_5615;

public class AugerShaftRenderer extends SimKineticBlockEntityRenderer<AugerShaftBlockEntity> {
   public AugerShaftRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(AugerShaftBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      class_2680 state = this.getRenderedBlockState(be);
      be.method_10997();
      if (true) {
         class_1921 type = this.getRenderType(be, state);
         renderRotatingBuffer(be, this.getRotatedModel(be, state), ms, buffer.getBuffer(type), light);
      }

      if (be.method_11010().method_26204() instanceof AugerCogBlock) {
         class_2350 facing = class_2350.method_10156(class_2352.field_11056, (class_2351)state.method_11654(AugerShaftBlock.AXIS));
         class_4588 solid = buffer.getBuffer(class_1921.method_23577());

         for (int i = 0; i < 2; i++) {
            SuperByteBuffer redstone = CachedBuffers.partialFacing(
               be.flowDirection == (i == 1 ? facing.method_10153() : facing) && be.getSpeed() != 0.0F
                  ? SimPartialModels.AUGER_REDSTONE_ON
                  : SimPartialModels.AUGER_REDSTONE_OFF,
               state,
               facing
            );
            ((PoseTransformStack)((PoseTransformStack)TransformStack.of(redstone.getTransforms()).center()).rotateToFace(facing))
               .rotate(class_7833.field_40713.rotationDegrees((facing.method_10166().method_10179() ? 90 : 0) + i * 180))
               .uncenter();
            redstone.light(light).renderInto(ms, solid);
         }
      }
   }

   protected SuperByteBuffer getRotatedModel(AugerShaftBlockEntity be, class_2680 state) {
      if (!(be.method_11010().method_26204() instanceof AugerCogBlock)) {
         return super.getRotatedModel(be, state);
      } else {
         class_2350 facing = class_2350.method_10156(class_2352.field_11056, (class_2351)state.method_11654(AugerShaftBlock.AXIS));
         return CachedBuffers.partialDirectional(
            SimPartialModels.AUGER_COG,
            state,
            facing,
            () -> {
               class_4587 poseStack = new class_4587();
               ((PoseTransformStack)((PoseTransformStack)TransformStack.of(poseStack).center()).rotateToFace(facing))
                  .rotate(class_7833.field_40713.rotationDegrees(90.0F))
                  .uncenter();
               return poseStack;
            }
         );
      }
   }

   protected class_2680 getRenderedBlockState(AugerShaftBlockEntity be) {
      return shaft(getRotationAxisOf(be));
   }
}
