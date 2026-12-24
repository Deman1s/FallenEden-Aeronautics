package dev.simulated_team.simulated.network.packets.honey_glue;

import dev.ryanhcode.sable.Sable;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.entities.honey_glue.HoneyGlueEntity;
import dev.simulated_team.simulated.content.entities.honey_glue.HoneyGlueMaxSizing;
import dev.simulated_team.simulated.index.SimSoundEvents;
import foundry.veil.api.network.handler.ServerPacketContext;
import java.util.UUID;
import net.createmod.catnip.data.Pair;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5134;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_8710.class_9154;

public record HoneyGlueChangeBoundsPacket(class_238 bounds, UUID honeyGlue) implements class_8710 {
   public static class_9154<HoneyGlueChangeBoundsPacket> TYPE = new class_9154(Simulated.path("honey_glue_change_bounds"));
   public static class_9139<class_9129, HoneyGlueChangeBoundsPacket> CODEC = class_9139.method_56437(
      HoneyGlueChangeBoundsPacket::writeToBuf, HoneyGlueChangeBoundsPacket::readFromBuf
   );

   public static void writeToBuf(class_9129 buf, HoneyGlueChangeBoundsPacket packet) {
      writeAABB(buf, packet.bounds);
      buf.method_10797(packet.honeyGlue());
   }

   public static HoneyGlueChangeBoundsPacket readFromBuf(class_9129 buf) {
      class_238 serializedBounds = new class_238(buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble());
      return new HoneyGlueChangeBoundsPacket(serializedBounds, buf.method_10790());
   }

   public static void writeAABB(class_9129 bytebuf, class_238 bb) {
      HoneyGlueSyncBoundsPacket.writeAABB(bytebuf, bb);
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(ServerPacketContext context) {
      if (context.level() instanceof class_3218 level) {
         class_3222 player = context.player();
         if (player != null) {
            class_1297 entity = level.method_14190(this.honeyGlue);
            if (entity instanceof HoneyGlueEntity honeyGlue) {
               double maxRange = player.method_45325(class_5134.field_47758) * 5.0 + 2.0;
               double reachToBounds = maxRange + honeyGlue.method_5829().method_995() * 0.5;
               if (Sable.HELPER.distanceSquaredWithSubLevels(level, player.method_33571(), honeyGlue.method_5829().method_1005())
                  > reachToBounds * reachToBounds) {
                  return;
               }

               Pair<Boolean, String> pair = HoneyGlueMaxSizing.checkBounds(this.bounds);
               if (!(Boolean)pair.getFirst()) {
                  SimSoundEvents.HONEY_ADDED.play(entity.method_37908(), null, honeyGlue.method_5829().method_1005(), 0.5F, 0.5F);
                  honeyGlue.spawnParticles();
                  entity.method_5650(class_5529.field_26998);
               } else {
                  honeyGlue.setBoundsAndSync(this.bounds, context.player());
               }
            }
         }
      }
   }
}
