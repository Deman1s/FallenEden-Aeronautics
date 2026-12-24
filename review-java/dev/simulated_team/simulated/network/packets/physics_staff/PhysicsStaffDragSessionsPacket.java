package dev.simulated_team.simulated.network.packets.physics_staff;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.SimulatedClient;
import dev.simulated_team.simulated.util.SimCodecUtil;
import foundry.veil.api.network.handler.PacketContext;
import java.util.List;
import java.util.UUID;
import net.createmod.catnip.codecs.stream.CatnipStreamCodecBuilders;
import net.createmod.catnip.data.Pair;
import net.minecraft.class_1937;
import net.minecraft.class_4844;
import net.minecraft.class_5321;
import net.minecraft.class_7924;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.joml.Vector3d;

public record PhysicsStaffDragSessionsPacket(class_5321<class_1937> dimension, List<Pair<UUID, Vector3d>> sessions) implements class_8710 {
   public static class_9154<PhysicsStaffDragSessionsPacket> TYPE = new class_9154(Simulated.path("physics_staff_drag_sessions"));
   public static final class_9139<class_9129, PhysicsStaffDragSessionsPacket> CODEC = class_9139.method_56435(
      class_5321.method_56038(class_7924.field_41223),
      i -> i.dimension,
      CatnipStreamCodecBuilders.list(Pair.streamCodec(class_4844.field_48453, SimCodecUtil.STREAM_VECTOR3D)),
      i -> i.sessions,
      PhysicsStaffDragSessionsPacket::new
   );

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(PacketContext context) {
      SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER.setServerDragSessions(this.dimension, this.sessions);
   }
}
