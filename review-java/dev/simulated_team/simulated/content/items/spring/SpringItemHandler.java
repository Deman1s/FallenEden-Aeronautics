package dev.simulated_team.simulated.content.items.spring;

import dev.ryanhcode.sable.Sable;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.network.packets.PlaceSpringPacket;
import dev.simulated_team.simulated.util.SimColors;
import dev.simulated_team.simulated.util.SimDistUtil;
import dev.simulated_team.simulated.util.click_interactions.InteractCallback;
import foundry.veil.api.network.VeilPacketManager;
import net.createmod.catnip.outliner.Outliner;
import net.createmod.catnip.theme.Color;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_2390;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_8710;
import net.minecraft.class_239.class_240;
import org.jetbrains.annotations.Nullable;

public class SpringItemHandler implements InteractCallback {
   public static final double MAX_LENGTH = 9.0;
   public class_2338 linkPos;
   public class_2350 linkDirection;

   public boolean tryStartPlacement(class_1838 context) {
      class_746 player = (class_746)SimDistUtil.getClientPlayer();
      class_1937 level = player.method_37908();
      class_2350 dir = context.method_8038();
      class_2338 pos = context.method_8037();
      class_2338 relative = pos.method_10093(dir);
      if (this.linkPos != null) {
         return false;
      } else if (!this.testPlacementAndSendError(level, relative, pos, dir)) {
         return false;
      } else {
         this.linkPos = pos;
         this.linkDirection = dir;
         return true;
      }
   }

   @Override
   public InteractCallback.Result onUse(int modifiers, int action, class_304 rightKey) {
      class_746 player = (class_746)SimDistUtil.getClientPlayer();
      class_1937 level = player.method_37908();
      if (action == 1) {
         class_1268 hand = this.getHandOrNull(player);
         if (hand == null) {
            this.reset(true);
            return InteractCallback.Result.empty();
         }

         if (this.linkPos != null && player.method_5715()) {
            player.method_6104(hand);
            this.reset(true);
            return new InteractCallback.Result(true);
         }

         if (class_310.method_1551().field_1765 instanceof class_3965 hit && hit.method_17783() != class_240.field_1333 && this.linkPos != null) {
            class_2350 dir = hit.method_17780();
            class_2338 pos = hit.method_17777();
            class_2338 childCenter = pos.method_10093(dir);
            class_2338 parentCenter = this.linkPos.method_10093(this.linkDirection);
            if (this.testExceedsRange(level, childCenter, parentCenter)) {
               this.sendMessage("out_of_range", SimColors.NUH_UH_RED);
               return InteractCallback.Result.empty();
            }

            if (parentCenter.equals(childCenter)) {
               this.sendMessage("same_block", SimColors.NUH_UH_RED);
               return InteractCallback.Result.empty();
            }

            if (!this.testPlacementAndSendError(level, childCenter, pos, dir)) {
               return InteractCallback.Result.empty();
            }

            player.method_6104(hand);
            VeilPacketManager.server().sendPacket(new class_8710[]{new PlaceSpringPacket(this.linkPos, pos, this.linkDirection, dir, hand)});
            this.reset(false);
            return new InteractCallback.Result(true);
         }
      }

      return InteractCallback.Result.empty();
   }

   private boolean testExceedsRange(class_1937 level, class_2338 childPos, class_2338 parentPos) {
      return Sable.HELPER
            .distanceSquaredWithSubLevels(
               level,
               childPos.method_10263() + 0.5,
               childPos.method_10264() + 0.5,
               childPos.method_10260() + 0.5,
               parentPos.method_10263() + 0.5,
               parentPos.method_10264() + 0.5,
               parentPos.method_10260() + 0.5
            )
         > 81.0;
   }

   private boolean testPlacementAndSendError(class_1937 level, class_2338 relative, class_2338 pos, class_2350 dir) {
      if (!level.method_8320(relative).method_45474()) {
         this.sendMessage("block_exists", SimColors.NUH_UH_RED);
         return false;
      } else if (!class_2248.method_20044(level, pos, dir)) {
         this.sendMessage("not_enough_support", SimColors.NUH_UH_RED);
         return false;
      } else {
         return true;
      }
   }

   @Nullable
   public class_1268 getHandOrNull(class_746 player) {
      class_1799 mainItem = player.method_5998(class_1268.field_5808);
      class_1799 offHandItem = player.method_5998(class_1268.field_5810);
      class_1268 hand = null;
      if (mainItem.method_7909() instanceof SpringItem) {
         hand = class_1268.field_5808;
      } else if (offHandItem.method_7909() instanceof SpringItem) {
         hand = class_1268.field_5810;
      }

      return hand;
   }

   public void reset(boolean sayMessage) {
      if (sayMessage && this.linkPos != null) {
         this.sendMessage("connection_terminated", SimColors.NUH_UH_RED);
      }

      this.linkPos = null;
      this.linkDirection = null;
   }

   public void sendMessage(String message, int color) {
      SimLang.translate("spring." + message).color(color).sendStatus(SimDistUtil.getClientPlayer());
   }

   @Override
   public void clientTick(class_1937 level, class_746 player) {
      if (!player.method_6047().method_31574((class_1792)SimItems.SPRING.get()) && !player.method_6079().method_31574((class_1792)SimItems.SPRING.get())) {
         this.reset(true);
      } else if (this.linkPos != null) {
         class_243 linkVec = new class_243(this.linkDirection.method_10148(), this.linkDirection.method_10164(), this.linkDirection.method_10165());
         class_238 linkAABB = new class_238(this.linkPos).method_1014(-0.3).method_997(linkVec.method_1021(0.65));
         Outliner.getInstance().showAABB(this.linkPos + "Spring", linkAABB).colored(SimColors.SUCCESS_LIME).lineWidth(0.0625F);
         class_239 clientHit = class_310.method_1551().field_1765;
         if (clientHit != null && clientHit.method_17783() != class_240.field_1333 && clientHit instanceof class_3965 hit) {
            class_2338 pos = hit.method_17777();
            class_2350 dir = hit.method_17780();
            class_2338 childCenter = pos.method_10093(dir);
            class_2338 parentCenter = this.linkPos.method_10093(this.linkDirection);
            int color = SimColors.SUCCESS_LIME;
            if (!level.method_8320(pos.method_10093(dir)).method_45474()
               || !class_2248.method_20044(level, pos, dir)
               || this.linkPos.method_10093(this.linkDirection).equals(pos.method_10093(dir))
               || this.testExceedsRange(level, childCenter, parentCenter)) {
               color = SimColors.NUH_UH_RED;
            }

            class_238 hitAABB = new class_238(pos)
               .method_1014(-0.3)
               .method_997(new class_243(dir.method_10148(), dir.method_10164(), dir.method_10165()).method_1021(0.65));
            class_243 globalFirstPoint = Sable.HELPER.projectOutOfSubLevel(level, linkAABB.method_1005());
            class_243 globalTarget = Sable.HELPER.projectOutOfSubLevel(level, hitAABB.method_1005());
            class_2390 data = new class_2390(new Color(color).asVectorF(), 1.0F);
            double totalFlyingTicks = 10.0;
            int segments = 4;

            for (int i = 0; i < 4; i++) {
               class_243 vec = globalFirstPoint.method_35590(globalTarget, level.method_8409().method_43057());
               level.method_8406(data, vec.field_1352, vec.field_1351, vec.field_1350, 0.0, 0.0, 0.0);
            }

            Outliner.getInstance().showAABB(this.linkPos + " Spring Selection", hitAABB).colored(color).lineWidth(0.0625F);
         }
      }
   }
}
