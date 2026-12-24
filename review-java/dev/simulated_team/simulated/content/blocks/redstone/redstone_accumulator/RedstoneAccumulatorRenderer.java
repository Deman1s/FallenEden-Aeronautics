package dev.simulated_team.simulated.content.blocks.redstone.redstone_accumulator;

import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.index.SimPartialModels;
import foundry.veil.api.client.render.VeilRenderBridge;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4668;
import net.minecraft.class_1921.class_4688;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_5614.class_5615;

public class RedstoneAccumulatorRenderer extends SmartBlockEntityRenderer<RedstoneAccumulatorBlockEntity> {
   public static class_2960 SHADER_NAME = Simulated.path("redstone_accumulator/diode");
   public static class_1921 DIODE_RENDER_TYPE = class_1921.method_24049(
      "redstone_accumulator_diode",
      class_290.field_1590,
      class_5596.field_27382,
      131072,
      true,
      false,
      class_4688.method_23598()
         .method_23608(class_4668.field_21383)
         .method_34578(class_4668.field_29445)
         .method_34577(class_4668.field_21376)
         .method_34578(VeilRenderBridge.shaderState(SHADER_NAME))
         .method_23617(true)
   );

   public RedstoneAccumulatorRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(RedstoneAccumulatorBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      SuperByteBuffer render = CachedBuffers.partial(SimPartialModels.REDSTONE_ACCUMULATOR_DIODE, be.method_11010())
         .color(255, 255, 255, this.getLitAmount(be, partialTicks));
      class_2350 facing = (class_2350)be.method_11010().method_11654(RedstoneAccumulatorBlock.field_11177);
      render.light(light);
      render.translate(0.5, 0.0, 0.5);
      ((SuperByteBuffer)render.rotateYDegrees(AngleHelper.horizontalAngle(facing))).pushPose();
      render.renderInto(ms, buffer.getBuffer(DIODE_RENDER_TYPE));
   }

   private int getLitAmount(RedstoneAccumulatorBlockEntity be, float partialTicks) {
      float state = be.lerpedState.getValue(partialTicks);
      state = 1.0F - (float)Math.pow(state / 15.0F, 1.5);
      return (int)class_3532.method_15363(state * 255.0F, 0.0F, 255.0F);
   }
}
