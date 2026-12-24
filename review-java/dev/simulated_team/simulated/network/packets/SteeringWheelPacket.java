package dev.simulated_team.simulated.network.packets;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.steering_wheel.SteeringWheelBlockEntity;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.index.SimStats;
import dev.simulated_team.simulated.util.hold_interaction.BlockHoldInteraction;
import foundry.veil.api.network.handler.ServerPacketContext;
import net.minecraft.class_2338;
import net.minecraft.class_3222;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record SteeringWheelPacket(boolean shouldStop, float targetAngle, class_2338 pos) implements class_8710 {
   public static class_9154<SteeringWheelPacket> TYPE = new class_9154(Simulated.path("steering_wheel_update"));
   public static class_9139<class_9129, SteeringWheelPacket> CODEC = class_9139.method_56436(
      class_9135.field_48547,
      SteeringWheelPacket::shouldStop,
      class_9135.field_48552,
      SteeringWheelPacket::targetAngle,
      class_2338.field_48404,
      SteeringWheelPacket::pos,
      SteeringWheelPacket::new
   );

   public void handle(ServerPacketContext context) {
      class_3222 player = context.player();
      if (player != null && player.method_37908().method_8321(this.pos) instanceof SteeringWheelBlockEntity be) {
         if (!BlockHoldInteraction.inInteractionRange(player, this.pos.method_46558(), 2.0)) {
            return;
         }

         be.targetAngleToUpdate = this.targetAngle();
         if (this.shouldStop()) {
            be.stopHolding();
         } else {
            be.startHolding();
            SimStats.INTERACT_WITH_STEERING_WHEEL.awardTo(player);
            SimAdvancements.UNPOWERED_STEERING.awardTo(player);
         }
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
