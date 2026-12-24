package dev.simulated_team.simulated.network.packets;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.spring.SpringBlock;
import dev.simulated_team.simulated.content.blocks.spring.SpringBlockEntity;
import dev.simulated_team.simulated.content.items.spring.SpringItem;
import dev.simulated_team.simulated.index.SimBlocks;
import foundry.veil.api.network.handler.ServerPacketContext;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_3222;
import net.minecraft.class_3468;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_8710.class_9154;

public record PlaceSpringPacket(class_2338 parentPos, class_2338 childPos, class_2350 parentFacing, class_2350 childFacing, class_1268 hand)
   implements class_8710 {
   public static class_9154<PlaceSpringPacket> TYPE = new class_9154(Simulated.path("place_spring"));
   public static class_9139<class_9129, PlaceSpringPacket> CODEC = class_9139.method_56906(
      class_9135.field_49675,
      packet -> packet.hand().ordinal(),
      class_2338.field_48404,
      PlaceSpringPacket::parentPos,
      class_2338.field_48404,
      PlaceSpringPacket::childPos,
      class_2350.field_48450,
      PlaceSpringPacket::parentFacing,
      class_2350.field_48450,
      PlaceSpringPacket::childFacing,
      (hand, parentPos, childPos, parentFacing, childFacing) -> new PlaceSpringPacket(
         parentPos, childPos, parentFacing, childFacing, hand == 0 ? class_1268.field_5808 : class_1268.field_5810
      )
   );

   public class_9154<? extends class_8710> method_56479() {
      return TYPE;
   }

   public void handle(ServerPacketContext ctx) {
      class_3222 player = ctx.player();
      class_1937 level = ctx.level();
      if (player != null && level != null) {
         class_2338 parentRelative = this.parentPos().method_10093(this.parentFacing);
         class_2338 childRelative = this.childPos().method_10093(this.childFacing);
         class_1799 spring = player.method_5998(this.hand);
         double distanceSquared = Sable.HELPER.distanceSquaredWithSubLevels(level, parentRelative.method_46558(), childRelative.method_46558());
         if (spring.method_7909() instanceof SpringItem && !(distanceSquared > 100.0)) {
            SpringBlockEntity controllerSpring = this.addSpring(level, parentRelative, childRelative, this.parentFacing(), true, (float)distanceSquared);
            SpringBlockEntity partnerSpring = this.addSpring(level, childRelative, parentRelative, this.childFacing(), false, (float)distanceSquared);
            if (controllerSpring != null && partnerSpring != null) {
               double distance = Math.clamp(Math.sqrt(distanceSquared) + 1.0, 1.0, 9.0);
               controllerSpring.setDesiredLength(distance);
               partnerSpring.setDesiredLength(distance);
               player.method_7259(class_3468.field_15372.method_14956(spring.method_7909()));
               if (!player.method_56992()) {
                  spring.method_7934(1);
               }
            } else {
               level.method_8501(parentRelative, class_2246.field_10124.method_9564());
               level.method_8501(childRelative, class_2246.field_10124.method_9564());
            }
         }
      }
   }

   private SpringBlockEntity addSpring(class_1937 level, class_2338 placedPos, class_2338 childPos, class_2350 facing, boolean controller, float distance) {
      class_2680 newState = SimBlocks.SPRING.getDefaultState();
      if (level.method_8501(placedPos, (class_2680)newState.method_11657(SpringBlock.field_10927, facing))) {
         SpringBlockEntity parentSpring = (SpringBlockEntity)level.method_8321(placedPos);
         parentSpring.setController(controller);
         SubLevel subLevel = Sable.HELPER.getContaining(level, childPos);
         parentSpring.setPartnerPos(childPos, subLevel != null ? subLevel.getUniqueId() : null);
         parentSpring.notifyUpdate();
         return parentSpring;
      } else {
         return null;
      }
   }
}
