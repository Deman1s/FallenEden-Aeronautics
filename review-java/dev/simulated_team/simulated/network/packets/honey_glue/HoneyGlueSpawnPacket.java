package dev.simulated_team.simulated.network.packets.honey_glue;

import dev.ryanhcode.sable.Sable;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.entities.honey_glue.HoneyGlueEntity;
import dev.simulated_team.simulated.content.entities.honey_glue.HoneyGlueMaxSizing;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.index.SimEntityTypes;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.index.SimSoundEvents;
import foundry.veil.api.network.handler.ServerPacketContext;
import net.createmod.catnip.data.Pair;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3468;
import net.minecraft.class_5134;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record HoneyGlueSpawnPacket(class_2338 from, class_2338 to) implements class_8710 {
   public static class_9154<HoneyGlueSpawnPacket> TYPE = new class_9154(Simulated.path("honey_glue_spawn"));
   public static class_9139<class_9129, HoneyGlueSpawnPacket> CODEC = class_9139.method_56437(
      HoneyGlueSpawnPacket::writeToBuf, HoneyGlueSpawnPacket::readFromBuf
   );

   public static void writeToBuf(class_9129 buf, HoneyGlueSpawnPacket packet) {
      buf.method_10807(packet.from);
      buf.method_10807(packet.to);
   }

   public static HoneyGlueSpawnPacket readFromBuf(class_9129 buf) {
      return new HoneyGlueSpawnPacket(buf.method_10811(), buf.method_10811());
   }

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   private class_1268 getHoneyGlueHand(class_1657 player) {
      return player.method_5998(class_1268.field_5808).method_31574((class_1792)SimItems.HONEY_GLUE.get())
         ? class_1268.field_5808
         : (player.method_5998(class_1268.field_5810).method_31574((class_1792)SimItems.HONEY_GLUE.get()) ? class_1268.field_5810 : null);
   }

   public void handle(ServerPacketContext context) {
      class_3222 player = context.player();
      if (player != null && context.level() instanceof class_3218 level) {
         class_1268 hand = this.getHoneyGlueHand(player);
         if (hand != null) {
            class_238 newBounds = class_238.method_54784(this.from, this.to);
            Pair<Boolean, String> pair = HoneyGlueMaxSizing.checkBounds(newBounds);
            if ((Boolean)pair.getFirst()) {
               double maxRange = player.method_45325(class_5134.field_47758) * 5.0 + 2.0;
               double reachToBounds = maxRange + newBounds.method_995() * 0.5;
               if (Sable.HELPER.distanceSquaredWithSubLevels(level, player.method_33571(), newBounds.method_1005()) > reachToBounds * reachToBounds) {
                  return;
               }

               level.method_8396(player, this.to, SimSoundEvents.HONEY_ADDED.event(), class_3419.field_15245, 0.5F, 0.95F);
               level.method_8396(player, this.to, class_3417.field_14667, class_3419.field_15245, 0.75F, 1.0F);
               class_1799 honeyGlueItem = player.method_5998(hand);
               honeyGlueItem.method_7956(1, level, player, item -> {});
               HoneyGlueEntity entity = (HoneyGlueEntity)SimEntityTypes.HONEY_GLUE.create(level);
               if (entity == null) {
                  return;
               }

               entity.setBounds(newBounds);
               level.method_8649(entity);
               entity.spawnParticles();
               player.method_7259(class_3468.field_15372.method_14956(honeyGlueItem.method_7909()));
               SimAdvancements.NOT_GONNA_SUGARCOAT_IT.awardTo(player);
            }
         }
      }
   }
}
