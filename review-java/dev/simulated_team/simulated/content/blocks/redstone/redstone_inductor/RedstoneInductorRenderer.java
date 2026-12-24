package dev.simulated_team.simulated.content.blocks.redstone.redstone_inductor;

import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.util.SimColors;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2741;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;

public class RedstoneInductorRenderer extends SafeBlockEntityRenderer<RedstoneInductorBlockEntity> {
   public RedstoneInductorRenderer(class_5615 context) {
   }

   protected void renderSafe(RedstoneInductorBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      be.method_10997();
      if (true) {
         SuperByteBuffer render = this.getOverlayBuffer(be).color(this.getColor(be, partialTicks)).light(light);
         class_2350 facing = (class_2350)be.method_11010().method_11654(class_2741.field_12481);
         render.translate(0.5, 0.0, 0.5);
         ((SuperByteBuffer)render.rotateYDegrees(AngleHelper.horizontalAngle(facing))).pushPose();
         render.renderInto(ms, buffer.getBuffer(class_1921.method_23581()));
      }
   }

   protected int getColor(RedstoneInductorBlockEntity te, float partialTicks) {
      float state = te.lerpedState.getValue(partialTicks);
      return SimColors.redstone(state / 15.0F);
   }

   protected SuperByteBuffer getOverlayBuffer(RedstoneInductorBlockEntity te) {
      return CachedBuffers.partial(SimPartialModels.REDSTONE_INDUCTOR_INDICATOR, te.method_11010());
   }
}
