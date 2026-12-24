package dev.eriksonn.aeronautics.content.blocks.propeller.small;

import com.simibubi.create.content.contraptions.bearing.BearingBlock;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;

public abstract class SimplePropellerRenderer<T extends BasePropellerBlockEntity> extends SimKineticBlockEntityRenderer<T> {
   public SimplePropellerRenderer(class_5615 context) {
      super(context);
   }

   public void renderSafe(T be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      be.method_10997();
      if (true) {
         super.renderSafe(be, partialTicks, ms, buffer, light, overlay);
         class_2680 state = be.method_11010();
         class_2350 dir = (class_2350)state.method_11654(class_2741.field_12525);
         class_4588 vb = buffer.getBuffer(class_1921.method_23577());
         SuperByteBuffer propeller = CachedBuffers.partialFacing(this.getCurrentModel(be), state);
         float angle = this.getAngle(partialTicks, dir, be);
         kineticRotationTransform(propeller, be, dir.method_10166(), angle, light);
         if (dir.method_10166().method_10179()) {
            propeller.rotateCentered(AngleHelper.rad(AngleHelper.horizontalAngle(dir.method_10153())), class_2350.field_11036);
         }

         if (dir.method_10166().method_10178()) {
            propeller.rotateCentered(AngleHelper.rad(AngleHelper.verticalAngle(dir.method_10153())), class_2350.field_11034);
         }

         ((SuperByteBuffer)propeller.translate(0.0F, 0.0F, -0.1875F))
            .rotateCentered(AngleHelper.rad(-90.0F - AngleHelper.verticalAngle(dir)), class_2350.field_11034);
         propeller.renderInto(ms, vb);
      }
   }

   public abstract PartialModel getCurrentModel(T var1);

   public float getAngle(float partialTicks, class_2350 dir, T be) {
      float angle = be.getPreviousAngle() * (1.0F - partialTicks) + be.getAngle() * partialTicks;
      angle = angle / 180.0F * (float) Math.PI;
      return angle * 2.0F;
   }

   protected SuperByteBuffer getRotatedModel(T be, class_2680 state) {
      return CachedBuffers.partialFacing(
         SimKineticBlockEntityRenderer.createShaftHalf(), state, ((class_2350)be.method_11010().method_11654(BearingBlock.FACING)).method_10153()
      );
   }
}
