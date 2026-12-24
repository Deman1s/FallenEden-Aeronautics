package dev.simulated_team.simulated.network.packets.physics_staff;

import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffAction;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffItem;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffServerHandler;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.util.SimCodecUtil;
import foundry.veil.api.network.handler.ServerPacketContext;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2658;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_4844;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class PhysicsStaffActionPacket implements class_8710 {
   public static class_9154<PhysicsStaffActionPacket> TYPE = new class_9154(Simulated.path("physics_staff_action"));
   public static final class_9139<class_9129, PhysicsStaffActionPacket> CODEC = class_9139.method_56436(
      PhysicsStaffAction.STREAM_CODEC,
      packet -> packet.action,
      class_4844.field_48453,
      packet -> packet.subLevel,
      SimCodecUtil.STREAM_VECTOR3D,
      packet -> packet.location,
      PhysicsStaffActionPacket::new
   );
   protected final PhysicsStaffAction action;
   protected final UUID subLevel;
   protected final Vector3d location;

   public PhysicsStaffActionPacket(PhysicsStaffAction action, UUID subLevel, Vector3dc location) {
      this.action = action;
      this.subLevel = subLevel;
      this.location = new Vector3d(location);
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(ServerPacketContext context) {
      if (context.level() instanceof class_3218 level) {
         class_1657 player = context.player();
         if (player != null) {
            if (!player.method_6047().method_31574((class_1792)SimItems.PHYSICS_STAFF.get())
               && !player.method_6079().method_31574((class_1792)SimItems.PHYSICS_STAFF.get())) {
               context.disconnect(class_2561.method_43470("Invalid packet"));
            } else {
               if (!Double.isFinite(this.location.x) || !Double.isFinite(this.location.y) || !Double.isFinite(this.location.z)) {
                  return;
               }

               if (this.action == PhysicsStaffAction.LOCK) {
                  PhysicsStaffServerHandler handler = PhysicsStaffServerHandler.get(level);
                  SubLevelContainer container = SubLevelContainer.getContainer(level);
                  SubLevel target = container == null ? null : container.getSubLevel(this.subLevel);
                  if (target == null) {
                     return;
                  }

                  double maxRange = PhysicsStaffItem.RANGE + 1.0;
                  if (target.boundingBox().toMojang().method_49271(player.method_33571()) > maxRange * maxRange) {
                     return;
                  }

                  handler.toggleLock(this.subLevel);
               }

               if (this.action == PhysicsStaffAction.STOP_DRAG) {
                  PhysicsStaffServerHandler.get(level).stopDragging(player.method_5667());
               }

               if (this.action == PhysicsStaffAction.LOCK) {
                  Vector3d beamStart = JOMLConversion.toJOML(player.method_33571());
                  Vector3d beamEnd = new Vector3d(this.location);
                  class_1923 chunk = new class_1923(class_2338.method_49637(this.location.x(), this.location.y(), this.location.z()));
                  class_2658 beamPacket = new class_2658(new PhysicsStaffBeamPacket(player.method_5667(), beamStart, beamEnd));

                  for (class_3222 otherPlayer : level.method_14178().field_17254.method_17210(chunk, false)) {
                     if (otherPlayer != player) {
                        otherPlayer.field_13987.method_14364(beamPacket);
                     }
                  }
               }
            }
         }
      }
   }
}
