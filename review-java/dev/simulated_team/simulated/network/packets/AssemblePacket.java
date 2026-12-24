package dev.simulated_team.simulated.network.packets;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.physics_assembler.PhysicsAssemblerBlockEntity;
import dev.simulated_team.simulated.index.SimStats;
import foundry.veil.api.network.handler.ServerPacketContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.class_2338;
import net.minecraft.class_3218;
import net.minecraft.class_8710;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record AssemblePacket(class_2338 pos) implements class_8710 {
   public static final class_9154<AssemblePacket> TYPE = new class_9154(Simulated.path("assemble"));
   public static final class_9139<ByteBuf, AssemblePacket> CODEC = class_9139.method_56434(class_2338.field_48404, packet -> packet.pos, AssemblePacket::new);

   public class_9154<AssemblePacket> method_56479() {
      return TYPE;
   }

   public void handle(ServerPacketContext context) {
      if (context.level() instanceof class_3218 level && context.player() != null) {
         if (level.method_8321(this.pos) instanceof PhysicsAssemblerBlockEntity assembler) {
            assembler.assembleOrDisassemble();
            SimStats.INTERACT_WITH_ASSEMBLER.awardTo(context.player());
         }
      }
   }
}
