package dev.simulated_team.simulated.content.blocks.redstone.directional_receiver;

import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;

public class DirectionalLinkedReceiverRenderer extends SmartBlockEntityRenderer<DirectionalLinkedReceiverBlockEntity> {
   public DirectionalLinkedReceiverRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(DirectionalLinkedReceiverBlockEntity be, float partialTicks, class_4587 ms, class_4597 bufferSource, int light, int overlay) {
      super.renderSafe(be, partialTicks, ms, bufferSource, light, overlay);
   }
}
