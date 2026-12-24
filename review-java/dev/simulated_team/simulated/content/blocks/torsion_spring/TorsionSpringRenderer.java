package dev.simulated_team.simulated.content.blocks.torsion_spring;

import com.simibubi.create.content.contraptions.bearing.BearingBlock;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;

public class TorsionSpringRenderer extends SimKineticBlockEntityRenderer<TorsionSpringBlockEntity> {
   public TorsionSpringRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(TorsionSpringBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      be.method_10997();
      if (true) {
         super.renderSafe(be, partialTicks, ms, buffer, light, overlay);
         class_2350 facing = (class_2350)be.method_11010().method_11654(TorsionSpringBlock.FACING);
         SuperByteBuffer spring = CachedBuffers.partial(SimPartialModels.TORSION_SPRING, be.method_11010());
         float angle = be.interpolatedSpring(partialTicks);
         kineticRotationTransform(spring, be, facing.method_10166(), (float) (Math.PI / 180.0) * angle, light);
         if (facing.method_10166().method_10179()) {
            spring.rotateCentered(AngleHelper.rad(AngleHelper.horizontalAngle(facing.method_10153())), class_2350.field_11036);
         }

         spring.rotateCentered(AngleHelper.rad(-90.0F - AngleHelper.verticalAngle(facing)), class_2350.field_11034);
         spring.renderInto(ms, buffer.getBuffer(class_1921.method_23577()));
         SuperByteBuffer shaftOut = CachedBuffers.partialFacing(SimKineticBlockEntityRenderer.createShaftHalf(), be.method_11010(), facing);
         kineticRotationTransform(shaftOut, be, facing.method_10166(), getAngleForBe(be.getExtraKinetics(), be.method_11016(), facing.method_10166()), light);
         shaftOut.renderInto(ms, buffer.getBuffer(class_1921.method_23577()));
      }
   }

   protected SuperByteBuffer getRotatedModel(TorsionSpringBlockEntity be, class_2680 state) {
      class_2350 facing = (class_2350)be.method_11010().method_11654(BearingBlock.FACING);
      return CachedBuffers.partialFacing(SimKineticBlockEntityRenderer.createShaftHalf(), state, facing.method_10153());
   }
}
