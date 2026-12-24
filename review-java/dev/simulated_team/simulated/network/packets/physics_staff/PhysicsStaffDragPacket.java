package dev.simulated_team.simulated.network.packets.physics_staff;

import dev.ryanhcode.sable.util.SableBufferUtils;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffServerHandler;
import foundry.veil.api.network.handler.ServerPacketContext;
import java.util.UUID;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public record PhysicsStaffDragPacket(UUID subLevel, Vector3dc playerRelativeGoal, Vector3dc localAnchor, Quaterniondc orientation) implements class_8710 {
   public static final class_9139<class_9129, PhysicsStaffDragPacket> CODEC = class_9139.method_56437(
      (buf, value) -> value.write(buf), PhysicsStaffDragPacket::read
   );
   public static class_9154<PhysicsStaffDragPacket> TYPE = new class_9154(Simulated.path("physics_staff_drag"));

   private static PhysicsStaffDragPacket read(class_9129 buf) {
      return new PhysicsStaffDragPacket(
         buf.method_10790(),
         SableBufferUtils.read(buf, new Vector3d()),
         SableBufferUtils.read(buf, new Vector3d()),
         SableBufferUtils.read(buf, new Quaterniond())
      );
   }

   private void write(class_9129 buf) {
      buf.method_10797(this.subLevel);
      SableBufferUtils.write(buf, this.playerRelativeGoal);
      SableBufferUtils.write(buf, this.localAnchor);
      SableBufferUtils.write(buf, this.orientation);
   }

   public void handle(ServerPacketContext context) {
      class_3222 player = context.player();
      if (player != null && context.level() instanceof class_3218 level) {
         PhysicsStaffServerHandler.get(level).drag(player.method_7334().getId(), this.subLevel, this.playerRelativeGoal, this.localAnchor, this.orientation);
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
