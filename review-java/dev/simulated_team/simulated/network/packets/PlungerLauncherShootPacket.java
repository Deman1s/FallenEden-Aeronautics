package dev.simulated_team.simulated.network.packets;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.SimulatedClient;
import dev.simulated_team.simulated.content.items.plunger_launcher.PlungerLauncherItemRenderer;
import foundry.veil.api.network.handler.PacketContext;
import io.netty.buffer.ByteBuf;
import net.createmod.catnip.codecs.stream.CatnipStreamCodecs;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_8710;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public class PlungerLauncherShootPacket implements class_8710 {
   public static class_9154<PlungerLauncherShootPacket> TYPE = new class_9154(Simulated.path("plunger_launcher_shoot"));
   public static final class_9139<ByteBuf, PlungerLauncherShootPacket> CODEC = class_9139.method_56434(
      CatnipStreamCodecs.HAND, packet -> packet.hand, PlungerLauncherShootPacket::new
   );
   protected final class_1268 hand;

   public PlungerLauncherShootPacket(class_1268 hand) {
      this.hand = hand;
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(PacketContext context) {
      class_1297 renderViewEntity = class_310.method_1551().method_1560();
      if (renderViewEntity != null) {
         PlungerLauncherItemRenderer.RenderHandler handler = SimulatedClient.PLUNGER_LAUNCHER_RENDER_HANDLER;
         handler.basicShoot(this.hand);
         handler.playSound(this.hand, context.player().method_19538());
      }
   }
}
