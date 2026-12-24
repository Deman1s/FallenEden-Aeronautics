package dev.simulated_team.simulated.content.blocks.void_anchor;

import dev.simulated_team.simulated.content.end_sea.EndSeaShadowRenderer;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_827;
import net.minecraft.class_5614.class_5615;

public class VoidAnchorRenderer implements class_827<VoidAnchorBlockEntity> {
   public VoidAnchorRenderer(class_5615 context) {
   }

   public boolean shouldRender(VoidAnchorBlockEntity blockEntity, class_243 vec3) {
      return true;
   }

   public int method_33893() {
      return 512;
   }

   public boolean shouldRenderOffScreen(VoidAnchorBlockEntity blockEntity) {
      return true;
   }

   public void render(VoidAnchorBlockEntity blockEntity, float f, class_4587 poseStack, class_4597 multiBufferSource, int i, int j) {
      if (!EndSeaShadowRenderer.renderingShadowMap()) {
         EndSeaShadowRenderer.addVoidAnchor(blockEntity);
      }
   }
}
