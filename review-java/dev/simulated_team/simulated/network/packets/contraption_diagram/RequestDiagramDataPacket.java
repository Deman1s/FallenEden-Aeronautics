package dev.simulated_team.simulated.network.packets.contraption_diagram;

import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.entities.diagram.DiagramEntity;
import foundry.veil.api.network.handler.ServerPacketContext;
import java.util.UUID;
import net.minecraft.class_1937;
import net.minecraft.class_3222;
import net.minecraft.class_4844;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record RequestDiagramDataPacket(UUID subLevel) implements class_8710 {
   public static class_9154<RequestDiagramDataPacket> TYPE = new class_9154(Simulated.path("request_diagram_data"));
   public static class_9139<class_9129, RequestDiagramDataPacket> CODEC = class_9139.method_56434(
      class_4844.field_48453, RequestDiagramDataPacket::subLevel, RequestDiagramDataPacket::new
   );

   public void handle(ServerPacketContext context) {
      class_3222 player = context.player();
      class_1937 level = player.method_37908();
      SubLevelContainer container = SubLevelContainer.getContainer(level);

      assert container != null;

      if (container.getSubLevel(this.subLevel) instanceof ServerSubLevel serverSubLevel) {
         DiagramEntity.queueDiagramDataFor(serverSubLevel, player);
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
