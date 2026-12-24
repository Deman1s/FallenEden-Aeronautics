package dev.simulated_team.simulated.network.packets.contraption_diagram;

import dev.ryanhcode.sable.api.physics.force.ForceGroup;
import dev.ryanhcode.sable.api.physics.force.QueuedForceGroup.PointForce;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.entities.diagram.screen.DiagramScreen;
import dev.simulated_team.simulated.util.SimCodecUtil;
import foundry.veil.api.network.handler.ClientPacketContext;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_310;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record DiagramDataPacket(Map<ForceGroup, List<PointForce>> forces, double mass) implements class_8710 {
   public static final class_9154<DiagramDataPacket> TYPE = new class_9154(Simulated.path("diagram_data"));
   public static final class_9139<class_9129, DiagramDataPacket> CODEC = class_9139.method_56435(
      class_9135.method_56377(
         Object2ObjectOpenHashMap::new, SimCodecUtil.STREAM_FORCE_GROUP, SimCodecUtil.STREAM_POINT_FORCE.method_56433(class_9135.method_56363())
      ),
      DiagramDataPacket::forces,
      class_9135.field_48553,
      DiagramDataPacket::mass,
      DiagramDataPacket::new
   );

   public void handle(ClientPacketContext context) {
      handle(this);
   }

   private static void handle(DiagramDataPacket packet) {
      class_310 minecraft = class_310.method_1551();
      if (minecraft.field_1755 instanceof DiagramScreen diagramScreen) {
         diagramScreen.updateData(packet);
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
