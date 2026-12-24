package dev.simulated_team.simulated.network.packets.physics_staff;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.SimulatedClient;
import dev.simulated_team.simulated.util.SimCodecUtil;
import foundry.veil.api.network.handler.PacketContext;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.class_1937;
import net.minecraft.class_4844;
import net.minecraft.class_8710;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.joml.Vector3d;

public class PhysicsStaffBeamPacket implements class_8710 {
   public static final class_9139<ByteBuf, PhysicsStaffBeamPacket> CODEC = class_9139.method_56436(
      class_4844.field_48453,
      packet -> packet.uuid,
      SimCodecUtil.STREAM_VECTOR3D,
      packet -> packet.start,
      SimCodecUtil.STREAM_VECTOR3D,
      packet -> packet.end,
      PhysicsStaffBeamPacket::new
   );
   public static class_9154<PhysicsStaffBeamPacket> TYPE = new class_9154(Simulated.path("physics_staff_beam"));
   private final UUID uuid;
   private final Vector3d start;
   private final Vector3d end;

   public PhysicsStaffBeamPacket(UUID uuid, Vector3d start, Vector3d end) {
      this.uuid = uuid;
      this.start = start;
      this.end = end;
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(PacketContext context) {
      class_1937 level = context.level();
      SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER
         .updateBeam(level, this.uuid, Sable.HELPER.projectOutOfSubLevel(level, JOMLConversion.toMojang(this.start)), JOMLConversion.toMojang(this.end));
   }
}
