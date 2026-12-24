package dev.simulated_team.simulated.network.packets.physics_staff;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.SimulatedClient;
import foundry.veil.api.network.handler.PacketContext;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import net.createmod.catnip.codecs.stream.CatnipStreamCodecBuilders;
import net.minecraft.class_1937;
import net.minecraft.class_4844;
import net.minecraft.class_5321;
import net.minecraft.class_7924;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public class PhysicsStaffLocksPacket implements class_8710 {
   public static class_9154<PhysicsStaffLocksPacket> TYPE = new class_9154(Simulated.path("physics_staff_locks"));
   public static final class_9139<class_9129, PhysicsStaffLocksPacket> CODEC = class_9139.method_56435(
      class_5321.method_56038(class_7924.field_41223),
      packet -> packet.dimension,
      CatnipStreamCodecBuilders.list(class_4844.field_48453),
      packet -> packet.locks,
      PhysicsStaffLocksPacket::new
   );
   protected final List<UUID> locks;
   private final class_5321<class_1937> dimension;

   public PhysicsStaffLocksPacket(class_5321<class_1937> dimension, Collection<UUID> locks) {
      this.dimension = dimension;
      this.locks = new ObjectArrayList(locks);
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(PacketContext context) {
      SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER.setLocks(this.dimension, this.locks);
   }
}
