package dev.simulated_team.simulated.network.packets;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.throttle_lever.ThrottleLeverBlockEntity;
import dev.simulated_team.simulated.util.hold_interaction.BlockHoldInteraction;
import foundry.veil.api.network.handler.ServerPacketContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.class_2338;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_8710;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record ThrottleLeverSignalPacket(class_2338 pos, int signal) implements class_8710 {
   public static final class_9154<ThrottleLeverSignalPacket> TYPE = new class_9154(Simulated.path("throttle_lever_signal"));
   public static final class_9139<ByteBuf, ThrottleLeverSignalPacket> CODEC = class_9139.method_56435(
      class_2338.field_48404, ThrottleLeverSignalPacket::pos, class_9135.field_49675, ThrottleLeverSignalPacket::signal, ThrottleLeverSignalPacket::new
   );

   public class_9154<ThrottleLeverSignalPacket> method_56479() {
      return TYPE;
   }

   public void handle(ServerPacketContext context) {
      class_3222 player = context.player();
      if (player != null && context.level() instanceof class_3218 level) {
         if (level.method_8321(this.pos) instanceof ThrottleLeverBlockEntity throttleLever) {
            if (!BlockHoldInteraction.inInteractionRange(player, this.pos.method_46558(), 1.0)) {
               return;
            }

            throttleLever.setSignal(this.signal);
         }
      }
   }
}
