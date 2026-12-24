package dev.simulated_team.simulated.network.packets.contraption_diagram;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.entities.diagram.DiagramConfig;
import dev.simulated_team.simulated.content.entities.diagram.DiagramEntity;
import dev.simulated_team.simulated.content.entities.diagram.screen.DiagramScreen;
import foundry.veil.api.network.handler.ClientPacketContext;
import net.minecraft.class_1937;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record DiagramOpenPacket(int entityID, DiagramConfig config) implements class_8710 {
   public static final class_9154<DiagramOpenPacket> TYPE = new class_9154(Simulated.path("open_diagram"));
   public static final class_9139<class_9129, DiagramOpenPacket> CODEC = class_9139.method_56435(
      class_9135.field_49675, DiagramOpenPacket::entityID, DiagramConfig.STREAM_CODEC, DiagramOpenPacket::config, DiagramOpenPacket::new
   );

   public void handle(ClientPacketContext context) {
      class_1937 level = context.level();

      assert level != null;

      if (level.method_8469(this.entityID()) instanceof DiagramEntity diagram) {
         SubLevel subLevel = Sable.HELPER.getContaining(diagram);
         if (subLevel == null) {
            return;
         }

         DiagramScreen.open(diagram, this.config, subLevel);
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
