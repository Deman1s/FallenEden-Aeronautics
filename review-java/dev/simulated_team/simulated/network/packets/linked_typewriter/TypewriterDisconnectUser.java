package dev.simulated_team.simulated.network.packets.linked_typewriter;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterBlockEntity;
import foundry.veil.api.network.handler.ServerPacketContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.class_2338;
import net.minecraft.class_8710;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record TypewriterDisconnectUser(class_2338 pos) implements class_8710 {
   public static class_9154<TypewriterDisconnectUser> TYPE = new class_9154(Simulated.path("typewriter_disconnect_user"));
   public static class_9139<ByteBuf, TypewriterDisconnectUser> CODEC = class_9139.method_56434(
      class_2338.field_48404, TypewriterDisconnectUser::pos, TypewriterDisconnectUser::new
   );

   public void handle(ServerPacketContext context) {
      if (context.player() != null) {
         if (context.level().method_8321(this.pos) instanceof LinkedTypewriterBlockEntity lbe && lbe.checkUser(context.player().method_5667())) {
            lbe.disconnectUser();
         }
      }
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }
}
