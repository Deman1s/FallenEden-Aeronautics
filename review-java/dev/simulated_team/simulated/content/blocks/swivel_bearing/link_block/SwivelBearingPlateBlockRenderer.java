package dev.simulated_team.simulated.content.blocks.swivel_bearing.link_block;

import dev.simulated_team.simulated.content.blocks.swivel_bearing.SwivelBearingBlock;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_5614.class_5615;

public class SwivelBearingPlateBlockRenderer extends SimKineticBlockEntityRenderer<SwivelBearingPlateBlockEntity> {
   public SwivelBearingPlateBlockRenderer(class_5615 context) {
      super(context);
   }

   protected SuperByteBuffer getRotatedModel(SwivelBearingPlateBlockEntity be, class_2680 state) {
      return CachedBuffers.partialFacing(SimPartialModels.SHAFT_SIXTEENTH, state, (class_2350)be.method_11010().method_11654(SwivelBearingBlock.FACING));
   }
}
