package dev.eriksonn.aeronautics.content.blocks.propeller.bearing.propeller_bearing;

import com.simibubi.create.content.contraptions.bearing.BearingBlock;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.eriksonn.aeronautics.index.AeroPartialModels;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;

public class PropellerBearingRenderer extends SimKineticBlockEntityRenderer<PropellerBearingBlockEntity> {
   public PropellerBearingRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(PropellerBearingBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      be.method_10997();
      if (true) {
         super.renderSafe(be, partialTicks, ms, buffer, light, overlay);
         class_2350 facing = (class_2350)be.method_11010().method_11654(class_2741.field_12525);
         PartialModel top = AeroPartialModels.BEARING_PLATE;
         SuperByteBuffer superBuffer = CachedBuffers.partial(top, be.method_11010());
         float interpolatedAngle = be.getInterpolatedAngle(partialTicks - 1.0F);
         kineticRotationTransform(superBuffer, be, facing.method_10166(), (float)(interpolatedAngle / 180.0F * Math.PI), light);
         if (facing.method_10166().method_10179()) {
            superBuffer.rotateCentered(AngleHelper.rad(AngleHelper.horizontalAngle(facing.method_10153())), class_2350.field_11036);
         }

         superBuffer.rotateCentered(AngleHelper.rad(-90.0F - AngleHelper.verticalAngle(facing)), class_2350.field_11034);
         superBuffer.renderInto(ms, buffer.getBuffer(class_1921.method_23577()));
      }
   }

   protected SuperByteBuffer getRotatedModel(PropellerBearingBlockEntity te, class_2680 state) {
      return CachedBuffers.partialFacing(
         SimKineticBlockEntityRenderer.createShaftHalf(), state, ((class_2350)te.method_11010().method_11654(BearingBlock.FACING)).method_10153()
      );
   }
}
