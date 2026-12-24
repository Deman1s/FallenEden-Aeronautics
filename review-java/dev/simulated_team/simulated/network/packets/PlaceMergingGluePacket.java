package dev.simulated_team.simulated.network.packets;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.merging_glue.MergingGlueBlock;
import dev.simulated_team.simulated.content.blocks.merging_glue.MergingGlueBlockEntity;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.service.SimConfigService;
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

public record PlaceMergingGluePacket(class_2338 parentPos, class_2338 childPos, class_2350 parentFacing, class_2350 childFacing, class_1268 hand)
   implements class_8710 {
   public static class_9154<PlaceMergingGluePacket> TYPE = new class_9154(Simulated.path("place_merging_glue"));
   public static class_9139<class_9129, PlaceMergingGluePacket> CODEC = class_9139.method_56906(
      class_9135.field_49675,
      packet -> packet.hand().ordinal(),
      class_2338.field_48404,
      PlaceMergingGluePacket::parentPos,
      class_2338.field_48404,
      PlaceMergingGluePacket::childPos,
      class_2350.field_48450,
      PlaceMergingGluePacket::parentFacing,
      class_2350.field_48450,
      PlaceMergingGluePacket::childFacing,
      (hand, parentPos, childPos, parentFacing, childFacing) -> new PlaceMergingGluePacket(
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
         class_1799 glue = player.method_5998(this.hand);
         double distanceSquared = Sable.HELPER.distanceSquaredWithSubLevels(level, this.parentPos.method_46558(), this.childPos.method_46558());
         float mergingGlueRange = SimConfigService.INSTANCE.server().assembly.mergingGlueRange.getF();
         if (glue.method_31573(SimTags.Items.MERGING_GLUE) && !(distanceSquared > mergingGlueRange * mergingGlueRange)) {
            class_2338 parentRelative = this.parentPos().method_10093(this.parentFacing);
            class_2338 childRelative = this.childPos().method_10093(this.childFacing);
            SubLevel parentSubLevel = Sable.HELPER.getContaining(level, parentRelative);
            SubLevel childSubLevel = Sable.HELPER.getContaining(level, childRelative);
            if (parentSubLevel != null && childSubLevel != null) {
               MergingGlueBlockEntity controller = this.addMergingGlue(level, parentRelative, childRelative, this.parentFacing(), true, (float)distanceSquared);
               MergingGlueBlockEntity partner = this.addMergingGlue(level, childRelative, parentRelative, this.childFacing(), false, (float)distanceSquared);
               if (controller != null && partner != null) {
                  player.method_7259(class_3468.field_15372.method_14956(glue.method_7909()));
                  controller.startControlling(partner);
               } else {
                  level.method_8501(parentRelative, class_2246.field_10124.method_9564());
                  level.method_8501(childRelative, class_2246.field_10124.method_9564());
               }
            }
         }
      }
   }

   private MergingGlueBlockEntity addMergingGlue(
      class_1937 level, class_2338 placedPos, class_2338 childPos, class_2350 facing, boolean controller, float distance
   ) {
      class_2680 newState = SimBlocks.MERGING_GLUE.getDefaultState();
      if (level.method_8501(placedPos, (class_2680)newState.method_11657(MergingGlueBlock.field_10927, facing))) {
         MergingGlueBlockEntity parentSpring = (MergingGlueBlockEntity)level.method_8321(placedPos);
         if (parentSpring == null) {
            return null;
         } else {
            parentSpring.setPartnerPos(childPos);
            parentSpring.notifyUpdate();
            return parentSpring;
         }
      } else {
         return null;
      }
   }
}
