package dev.simulated_team.simulated.network.packets;

import com.simibubi.create.content.kinetics.chainConveyor.ServerChainConveyorHandler;
import dev.simulated_team.simulated.Simulated;
import foundry.veil.api.network.handler.ServerPacketContext;
import java.util.UUID;
import net.minecraft.class_3222;
import net.minecraft.class_4844;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record RopeRidingPacket(UUID uuid, boolean stop) implements class_8710 {
   public static class_9154<RopeRidingPacket> TYPE = new class_9154(Simulated.path("ride_rope"));
   public static class_9139<class_9129, RopeRidingPacket> CODEC = class_9139.method_56435(
      class_4844.field_48453, RopeRidingPacket::uuid, class_9135.field_48547, RopeRidingPacket::stop, RopeRidingPacket::new
   );

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(ServerPacketContext ctx) {
      class_3222 player = ctx.player();
      if (player != null) {
         player.field_13987.field_14138 = 0;
         player.field_13987.field_14137 = 0;
         player.field_6017 = 0.0F;
         if (this.stop) {
            ServerChainConveyorHandler.handleStopRidingPacket(player);
         } else {
            ServerChainConveyorHandler.handleTTLPacket(player);
         }
      }
   }
}
