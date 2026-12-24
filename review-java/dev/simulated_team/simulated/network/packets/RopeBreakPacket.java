package dev.simulated_team.simulated.network.packets;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.rope.RopeStrandHolderBehavior;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.RopeAttachment;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.RopeAttachmentPoint;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.ServerLevelRopeManager;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.ServerRopeStrand;
import foundry.veil.api.network.handler.ServerPacketContext;
import java.util.UUID;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_3222;
import net.minecraft.class_4844;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record RopeBreakPacket(UUID uuid) implements class_8710 {
   public static class_9154<RopeBreakPacket> TYPE = new class_9154(Simulated.path("break_rope"));
   public static class_9139<class_9129, RopeBreakPacket> CODEC = class_9139.method_56434(class_4844.field_48453, RopeBreakPacket::uuid, RopeBreakPacket::new);

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(ServerPacketContext ctx) {
      class_3222 player = ctx.player();
      if (player != null) {
         class_1937 level = player.method_37908();
         ServerLevelRopeManager manager = ServerLevelRopeManager.getOrCreate(level);
         ServerRopeStrand strand = manager.getStrand(this.uuid);
         if (strand != null) {
            RopeAttachment startAttachment = strand.getAttachment(RopeAttachmentPoint.START);
            if (startAttachment == null) {
               return;
            }

            class_2338 blockAttachment = startAttachment.blockAttachment();
            if (!(level.method_8321(blockAttachment) instanceof SmartBlockEntity smartBlockEntity)) {
               return;
            }

            RopeStrandHolderBehavior holder = (RopeStrandHolderBehavior)smartBlockEntity.getBehaviour(RopeStrandHolderBehavior.TYPE);
            if (holder == null) {
               return;
            }

            holder.destroyRope(player, null, !player.method_56992());
         }
      }
   }
}
