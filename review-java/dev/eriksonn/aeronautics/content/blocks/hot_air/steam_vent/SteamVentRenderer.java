package dev.eriksonn.aeronautics.content.blocks.hot_air.steam_vent;

import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import dev.eriksonn.aeronautics.content.blocks.hot_air.GasEmitterRenderHandler;
import dev.eriksonn.aeronautics.index.AeroPartialModels;
import dev.simulated_team.simulated.util.SimColors;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;

public class SteamVentRenderer extends SmartBlockEntityRenderer<SteamVentBlockEntity> {
   public SteamVentRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(SteamVentBlockEntity blockEntity, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      super.renderSafe(blockEntity, partialTicks, ms, buffer, light, overlay);
      class_4588 cutoutConsumer = buffer.getBuffer(class_1921.method_23579());
      float signalStrength = Math.max(0.0F, blockEntity.signalStrength / 15.0F);
      class_2680 state = blockEntity.method_11010();
      CachedBuffers.partial(AeroPartialModels.STEAM_VENT_REDSTONE, state).light(light).color(SimColors.redstone(signalStrength)).renderInto(ms, cutoutConsumer);
      GasEmitterRenderHandler renderHandler = blockEntity.getRenderHandler();
      int alpha = renderHandler.getAlpha(partialTicks);
      if (alpha > 2) {
         float position = renderHandler.getPosition(partialTicks);
         class_4588 translucentConsumer = buffer.getBuffer(class_1921.method_23583());
         SuperByteBuffer base = CachedBuffers.partial(AeroPartialModels.STEAM_VENT_BASE, state);
         SuperByteBuffer jet = CachedBuffers.partial(AeroPartialModels.STEAM_VENT_JET, state);
         ms.method_22903();
         base.disableDiffuse().light(15728880).color(255, 255, 255, alpha).renderInto(ms, translucentConsumer);
         ms.method_46416(0.0F, (position - 1.0F) / 3.0F, 0.0F);
         jet.disableDiffuse().light(15728880).color(255, 255, 255, alpha).renderInto(ms, translucentConsumer);
         ms.method_22909();
      }
   }
}
