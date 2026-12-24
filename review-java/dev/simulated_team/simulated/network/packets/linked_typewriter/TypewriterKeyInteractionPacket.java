package dev.simulated_team.simulated.network.packets.linked_typewriter;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterBlockEntity;
import dev.simulated_team.simulated.index.SimStats;
import foundry.veil.api.network.handler.ServerPacketContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_8710;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record TypewriterKeyInteractionPacket(class_2338 interactionPos, int key, int scanCode, int action) implements class_8710 {
   public static final class_9154<TypewriterKeyInteractionPacket> TYPE = new class_9154(Simulated.path("key_interaction"));
   public static final class_9139<ByteBuf, TypewriterKeyInteractionPacket> CODEC = class_9139.method_56905(
      class_2338.field_48404,
      TypewriterKeyInteractionPacket::interactionPos,
      class_9135.field_49675,
      TypewriterKeyInteractionPacket::key,
      class_9135.field_49675,
      TypewriterKeyInteractionPacket::scanCode,
      class_9135.field_49675,
      TypewriterKeyInteractionPacket::action,
      TypewriterKeyInteractionPacket::new
   );

   public void handle(ServerPacketContext context) {
      class_1937 level = context.level();
      if (level != null && context.player() != null && level.method_8321(this.interactionPos) instanceof LinkedTypewriterBlockEntity typeWriter) {
         boolean pressed = this.action == 1;
         if (pressed) {
            SimStats.TYPEWRITER_KEY_PRESSES.awardTo(context.player());
         }

         typeWriter.onKeyInteraction(context.player().method_5667(), null, this.key, pressed);
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
