package dev.simulated_team.simulated.content.blocks.redstone.modulating_receiver;

import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import dev.simulated_team.simulated.index.SimPartialModels;
import net.createmod.catnip.data.Iterate;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2741;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;

public class ModulatingLinkedReceiverRenderer extends SmartBlockEntityRenderer<ModulatingLinkedReceiverBlockEntity> {
   public ModulatingLinkedReceiverRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(ModulatingLinkedReceiverBlockEntity be, float partialTicks, class_4587 ms, class_4597 bufferSource, int light, int overlay) {
      super.renderSafe(be, partialTicks, ms, bufferSource, light, overlay);
      be.method_10997();
      if (true) {
         super.renderSafe(be, partialTicks, ms, bufferSource, light, overlay);
         class_2350 facing = (class_2350)be.method_11010().method_11654(class_2741.field_12525);
         class_243 pixelNormal = new class_243(facing.method_23955()).method_1021(0.0625);
         float minPos = 5.5F * ((be.minRange - 1) * 275.0F) / (255.0F * (20.0F + be.minRange - 1.0F));
         float maxPos = 5.5F * ((be.maxRange - 1) * 275.0F) / (255.0F * (20.0F + be.maxRange - 1.0F));

         for (boolean bottom : Iterate.trueAndFalse) {
            SuperByteBuffer superBuffer = CachedBuffers.partial(SimPartialModels.MODULATING_RECEIVER_PLATE, be.method_11010());
            if (bottom) {
               superBuffer.translate(pixelNormal.method_1021(minPos));
            } else {
               superBuffer.translate(pixelNormal.method_1021(0.5 + maxPos));
            }

            if (facing.method_10166().method_10179()) {
               superBuffer.rotateCentered(AngleHelper.rad(AngleHelper.horizontalAngle(facing.method_10153())), class_2350.field_11036);
            }

            superBuffer.rotateCentered(AngleHelper.rad(-90.0F - AngleHelper.verticalAngle(facing)), class_2350.field_11034);
            superBuffer.light(light);
            superBuffer.renderInto(ms, bufferSource.getBuffer(class_1921.method_23577()));
         }
      }
   }
}
