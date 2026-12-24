package dev.simulated_team.simulated.network.packets;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.handle.HandleBlockEntity;
import dev.simulated_team.simulated.content.blocks.handle.ServerHandleHoldingHandler;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import foundry.veil.api.network.handler.ServerPacketContext;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_3222;
import net.minecraft.class_5134;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record UpdatePlayerUsingHandlePacket(float desiredRange, boolean remove, class_2338 interactionPos) implements class_8710 {
   public static class_9139<class_9129, UpdatePlayerUsingHandlePacket> CODEC = class_9139.method_56436(
      class_9135.field_48552,
      UpdatePlayerUsingHandlePacket::desiredRange,
      class_9135.field_48547,
      UpdatePlayerUsingHandlePacket::remove,
      class_2338.field_48404,
      UpdatePlayerUsingHandlePacket::interactionPos,
      UpdatePlayerUsingHandlePacket::new
   );
   public static class_9154<UpdatePlayerUsingHandlePacket> TYPE = new class_9154(Simulated.path("update_player_handle"));

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(ServerPacketContext ctx) {
      class_3222 player = ctx.player();
      class_1937 level = ctx.level();
      if (player != null && level != null) {
         class_2586 be = level.method_8321(this.interactionPos);
         if (this.remove) {
            ServerHandleHoldingHandler.stopHolding(player);
         }

         if (be instanceof HandleBlockEntity hbe) {
            if (this.remove) {
               hbe.stopGrabbingServer(player.method_5667());
            } else {
               if (!Float.isFinite(this.desiredRange)) {
                  return;
               }

               double reach = player.method_45325(class_5134.field_47758) + 4.0;
               if (Sable.HELPER.distanceSquaredWithSubLevels(level, JOMLConversion.toJOML(player.method_33571()), hbe.getGrabCenter()) > reach * reach) {
                  return;
               }

               ServerHandleHoldingHandler.startHolding(player);
               hbe.startGrabbingServer(player.method_5667(), this.desiredRange);
               SimAdvancements.GET_A_GRIP.awardTo(player);
               if (player.field_6017 > 64.0F) {
                  SimAdvancements.GOT_A_GRIP.awardTo(player);
               }
            }
         }
      }
   }
}
