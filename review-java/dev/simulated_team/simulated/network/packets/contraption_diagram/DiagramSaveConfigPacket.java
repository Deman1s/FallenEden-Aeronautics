package dev.simulated_team.simulated.network.packets.contraption_diagram;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.entities.diagram.DiagramConfig;
import dev.simulated_team.simulated.content.entities.diagram.DiagramEntity;
import foundry.veil.api.network.handler.ServerPacketContext;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record DiagramSaveConfigPacket(int entityID, DiagramConfig config) implements class_8710 {
   public static final class_9154<DiagramSaveConfigPacket> TYPE = new class_9154(Simulated.path("save_diagram"));
   public static final class_9139<class_9129, DiagramSaveConfigPacket> CODEC = class_9139.method_56435(
      class_9135.field_49675, DiagramSaveConfigPacket::entityID, DiagramConfig.STREAM_CODEC, DiagramSaveConfigPacket::config, DiagramSaveConfigPacket::new
   );

   public void handle(ServerPacketContext context) {
      class_1937 level = context.level();
      class_1297 entity = level.method_8469(this.entityID());
      if (entity instanceof DiagramEntity diagram && entity.method_5858(context.player()) < 4096.0) {
         SubLevel subLevel = Sable.HELPER.getContaining(diagram);
         if (subLevel == null) {
            return;
         }

         diagram.setConfig(this.config);
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
