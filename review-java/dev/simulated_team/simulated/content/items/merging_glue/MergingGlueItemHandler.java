package dev.simulated_team.simulated.content.items.merging_glue;

import com.simibubi.create.AllSpecialTextures;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.network.packets.PlaceMergingGluePacket;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.util.SimColors;
import dev.simulated_team.simulated.util.SimDistUtil;
import foundry.veil.api.network.VeilPacketManager;
import net.createmod.catnip.outliner.Outliner;
import net.createmod.catnip.theme.Color;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_2390;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_8710;
import net.minecraft.class_239.class_240;

public class MergingGlueItemHandler {
   public class_2338 firstPos;
   public class_2350 firstDirection;

   public boolean onItemUseBlock(class_1937 level, class_1657 player, class_1799 itemStack, class_1268 hand) {
      if (itemStack.method_7960() || !itemStack.method_31573(SimTags.Items.MERGING_GLUE)) {
         return false;
      } else if (player.method_5715()) {
         this.reset(true);
         return false;
      } else {
         if (class_310.method_1551().field_1765 instanceof class_3965 hit && hit.method_17783() != class_240.field_1333) {
            class_2350 normal = hit.method_17780();
            class_2338 pos = hit.method_17777();
            if (this.firstPos != null && Sable.HELPER.getContaining(level, this.firstPos) == null) {
               sendMessage("only_between_sub_levels", SimColors.NUH_UH_RED);
               return false;
            }

            SubLevel subLevel = Sable.HELPER.getContaining(level, pos);
            if (subLevel == null) {
               sendMessage("only_between_sub_levels", SimColors.NUH_UH_RED);
               return false;
            }

            float maxRange = SimConfigService.INSTANCE.server().assembly.mergingGlueRange.getF();
            if (this.firstPos != null
               && Sable.HELPER.distanceSquaredWithSubLevels(level, class_243.method_24953(pos), class_243.method_24953(this.firstPos)) > maxRange * maxRange) {
               sendMessage("out_of_range", SimColors.NUH_UH_RED);
               return false;
            }

            class_2338 relative = pos.method_10093(normal);
            if (this.firstPos != null && this.firstPos.method_10093(this.firstDirection).equals(relative)) {
               sendMessage("same_block", SimColors.NUH_UH_RED);
               return false;
            }

            if (!level.method_8320(relative).method_45474()) {
               sendMessage("block_exists", SimColors.NUH_UH_RED);
               return false;
            }

            if (this.firstDirection != null) {
               if (this.firstDirection.method_10166().method_10179() != normal.method_10166().method_10179()) {
                  sendMessage("invalid_directions.horizontal_vertical", SimColors.NUH_UH_RED);
                  return false;
               }

               if (normal.method_10166().method_10178() && normal == this.firstDirection) {
                  if (this.firstDirection == class_2350.field_11036) {
                     sendMessage("invalid_directions.up_up", SimColors.NUH_UH_RED);
                  } else {
                     sendMessage("invalid_directions.down_down", SimColors.NUH_UH_RED);
                  }

                  return false;
               }
            }

            if (this.firstPos != null && subLevel == Sable.HELPER.getContaining(level, this.firstPos)) {
               sendMessage("same_sub_level", SimColors.NUH_UH_RED);
               return false;
            }

            if (!canSupportGlue(level, pos, normal)) {
               if (this.firstPos == null) {
                  this.firstPos = pos;
                  this.firstDirection = normal;
                  return true;
               }

               if (!this.firstPos.method_10093(this.firstDirection).equals(relative)) {
                  player.method_6104(hand);
                  VeilPacketManager.server().sendPacket(new class_8710[]{new PlaceMergingGluePacket(this.firstPos, pos, this.firstDirection, normal, hand)});
                  this.reset(false);
                  return true;
               }
            } else if (this.firstPos != null) {
               sendMessage("not_enough_support", SimColors.NUH_UH_RED);
            }
         }

         return false;
      }
   }

   public void resetWhenShiftRC(class_1657 player, class_1799 stack) {
      if (player.method_5715() && stack.method_31573(SimTags.Items.MERGING_GLUE)) {
         this.reset(true);
      }
   }

   public void clientTick(class_1937 level, class_746 player) {
      if (!player.method_6047().method_31573(SimTags.Items.MERGING_GLUE) && !player.method_6079().method_31573(SimTags.Items.MERGING_GLUE)) {
         this.reset(true);
      } else if (this.firstPos != null) {
         class_243 linkVec = new class_243(this.firstDirection.method_10148(), this.firstDirection.method_10164(), this.firstDirection.method_10165());
         class_238 linkAABB = new class_238(this.firstPos).method_1002(-linkVec.field_1352, -linkVec.field_1351, -linkVec.field_1350).method_1014(-0.1);
         Outliner.getInstance()
            .showAABB(this.firstPos + "MergingGlue", linkAABB)
            .colored(SimColors.SUCCESS_LIME)
            .withFaceTexture(() -> AllSpecialTextures.GLUE.getLocation())
            .lineWidth(0.0625F);
         class_239 clientHit = class_310.method_1551().field_1765;
         if (clientHit.method_17783() != class_240.field_1333
            && clientHit instanceof class_3965 hit
            && Sable.HELPER.getContaining(level, hit.method_17777()) != null) {
            class_2338 pos = hit.method_17777();
            class_2350 normal = hit.method_17780();
            float maxRange = SimConfigService.INSTANCE.server().assembly.mergingGlueRange.getF();
            int color = SimColors.SUCCESS_LIME;
            class_2680 replaceState = level.method_8320(pos.method_10093(normal));
            boolean invalid = !replaceState.method_45474()
               || canSupportGlue(level, pos, normal)
               || this.firstPos.method_10093(this.firstDirection).equals(pos.method_10093(normal))
               || Sable.HELPER
                     .distanceSquaredWithSubLevels(
                        level,
                        pos.method_10263() + 0.5,
                        pos.method_10264() + 0.5,
                        pos.method_10260() + 0.5,
                        this.firstPos.method_10263() + 0.5,
                        this.firstPos.method_10264() + 0.5,
                        this.firstPos.method_10260() + 0.5
                     )
                  > maxRange * maxRange;
            if (this.firstDirection != null
               && (
                  this.firstDirection.method_10166().method_10179() != normal.method_10166().method_10179()
                     || normal.method_10166().method_10178() && normal == this.firstDirection
               )) {
               invalid = true;
            }

            SubLevel subLevel = Sable.HELPER.getContaining(level, pos);
            if (subLevel == null || subLevel == Sable.HELPER.getContaining(level, this.firstPos)) {
               invalid = true;
            }

            if (invalid) {
               color = SimColors.NUH_UH_RED;
            }

            class_238 hitAABB = new class_238(pos).method_1002(-normal.method_10148(), -normal.method_10164(), -normal.method_10165()).method_1014(-0.1);
            class_243 globalFirstPoint = Sable.HELPER.projectOutOfSubLevel(level, linkAABB.method_1005());
            class_243 globalTarget = Sable.HELPER.projectOutOfSubLevel(level, hitAABB.method_1005());
            class_2390 data = new class_2390(new Color(color).asVectorF(), 1.0F);
            int segments = 1;

            for (int i = 0; i < 1; i++) {
               class_243 vec = globalFirstPoint.method_35590(globalTarget, level.method_8409().method_43057() * 0.8 + 0.1);
               float variation = 0.8F;
               vec = vec.method_1031(
                  0.8F * (level.method_8409().method_43057() * 0.5F - 0.25F),
                  0.8F * (level.method_8409().method_43057() * 0.5F - 0.25F),
                  0.8F * (level.method_8409().method_43057() * 0.5F - 0.25F)
               );
               level.method_8406(data, vec.field_1352, vec.field_1351, vec.field_1350, 0.0, 0.0, 0.0);
            }

            Outliner.getInstance()
               .showAABB(this.firstPos + " Merging Glue Selection", hitAABB)
               .colored(color)
               .withFaceTexture(() -> AllSpecialTextures.GLUE.getLocation())
               .lineWidth(0.0625F);
         }
      }
   }

   public void reset(boolean sayMessage) {
      if (sayMessage && this.firstPos != null) {
         sendMessage("connection_terminated", SimColors.DISCARDABLE_ORANGE);
      }

      this.firstPos = null;
      this.firstDirection = null;
   }

   public static void sendMessage(String message, int color) {
      SimLang.translate("merging_glue." + message).color(color).sendStatus(SimDistUtil.getClientPlayer());
   }

   private static boolean canSupportGlue(class_1937 level, class_2338 pos, class_2350 normal) {
      return level.method_8320(pos).method_26222(level, pos).method_20538(normal).method_1110();
   }
}
