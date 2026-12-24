package dev.simulated_team.simulated.content.entities.honey_glue;

import com.simibubi.create.AllKeys;
import com.simibubi.create.foundation.utility.CreateLang;
import com.simibubi.create.foundation.utility.RaycastHelper;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimEntityTypes;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.index.SimSpecialTextures;
import dev.simulated_team.simulated.mixin.aabb.AABBMixin;
import dev.simulated_team.simulated.network.packets.honey_glue.HoneyGlueChangeBoundsPacket;
import dev.simulated_team.simulated.network.packets.honey_glue.HoneyGlueSpawnPacket;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.util.SimColors;
import dev.simulated_team.simulated.util.SimDistUtil;
import dev.simulated_team.simulated.util.click_interactions.InteractCallback;
import foundry.veil.api.network.VeilPacketManager;
import java.util.List;
import java.util.Optional;
import net.createmod.catnip.data.Pair;
import net.createmod.catnip.outliner.Outliner;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_5575;
import net.minecraft.class_746;
import net.minecraft.class_8710;
import net.minecraft.class_9323;
import net.minecraft.class_9334;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class HoneyGlueClientHandler implements InteractCallback {
   private HoneyGlueClientHandler.State currentState = HoneyGlueClientHandler.State.UNBOUND;
   private class_2338 selectedPos;
   private HoneyGlueEntity hoveredGlue;
   private class_2350 hoveredFace;

   public boolean selectPos(class_2338 pos, class_1657 player, class_1799 honeyGlueStack) {
      if (this.currentState == HoneyGlueClientHandler.State.UNBOUND) {
         this.selectedPos = pos;
         this.currentState = HoneyGlueClientHandler.State.BINDING;
         SimSoundEvents.HONEY_ADDED.playAt(player.method_37908(), this.selectedPos, 0.5F, 0.95F, false);
         player.method_37908().method_8396(player, this.selectedPos, class_3417.field_14667, class_3419.field_15245, 0.75F, 1.0F);
      } else {
         if (!this.checkBBValidity(player, honeyGlueStack, pos, false)) {
            return false;
         }

         VeilPacketManager.server().sendPacket(new class_8710[]{new HoneyGlueSpawnPacket(this.selectedPos, pos)});
         SimSoundEvents.HONEY_ADDED.playAt(player.method_37908(), pos, 0.5F, 0.95F, false);
         player.method_37908().method_8396(player, pos, class_3417.field_14667, class_3419.field_15245, 0.75F, 1.0F);
         this.selectedPos = null;
         this.currentState = HoneyGlueClientHandler.State.UNBOUND;
      }

      return true;
   }

   @Override
   public InteractCallback.Result onUse(int modifiers, int action, class_304 rightKey) {
      if (action == 1) {
         class_1657 player = SimDistUtil.getClientPlayer();
         class_1268 hand = this.getHoneyGlueHand(player);
         if (hand == null) {
            return InteractCallback.Result.empty();
         }

         if (player.method_5715()) {
            this.clearAndSwing(player);
            return new InteractCallback.Result(true);
         }

         class_3965 bhr = this.getHitResult();
         if (AllKeys.altDown() && bhr.method_17783() == class_240.field_1333) {
            boolean success = this.selectPos(bhr.method_17777(), player, player.method_5998(hand));
            if (success) {
               player.method_6104(class_1268.field_5808);
               return new InteractCallback.Result(true);
            }

            return InteractCallback.Result.empty();
         }
      }

      return InteractCallback.super.onUse(modifiers, action, rightKey);
   }

   @Override
   public InteractCallback.Result onAttack(int modifiers, int action, class_304 leftKey) {
      if (action == 1) {
         class_1657 player = SimDistUtil.getClientPlayer();
         if (this.getHoneyGlueHand(player) == null) {
            return InteractCallback.Result.empty();
         }

         if (this.hoveredGlue != null) {
            VeilPacketManager.server()
               .sendPacket(new class_8710[]{new HoneyGlueChangeBoundsPacket(new class_238(0.0, 0.0, 0.0, 0.0, 0.0, 0.0), this.hoveredGlue.method_5667())});
            this.clearAndSwing(player);
            return new InteractCallback.Result(true);
         }
      }

      return InteractCallback.super.onAttack(modifiers, action, leftKey);
   }

   @Override
   public InteractCallback.Result onScroll(double deltaX, double deltaY) {
      class_1657 player = SimDistUtil.getClientPlayer();
      if (player == null) {
         return InteractCallback.Result.empty();
      } else {
         class_1268 hand = this.getHoneyGlueHand(player);
         if (hand != null && AllKeys.ctrlDown()) {
            if (this.currentState == HoneyGlueClientHandler.State.UNBOUND && this.hoveredGlue != null) {
               this.hoveredGlue.updateClientBounds();
               class_238 bb = this.hoveredGlue.method_5829();
               ClientSubLevel clientSublevel = Sable.HELPER.getContainingClient(bb.method_1005());
               class_243 eyePos = player.method_33571();
               if (clientSublevel != null) {
                  eyePos = clientSublevel.renderPose().transformPositionInverse(eyePos);
               }

               if (bb.method_1006(eyePos)) {
                  deltaY *= -1.0;
               }

               class_238 newBounds = this.extendHoneyBB(bb, (int)deltaY);
               Pair<Boolean, String> pair = HoneyGlueMaxSizing.checkBounds(newBounds);
               if ((Boolean)pair.getFirst()) {
                  this.hoveredGlue.setBounds(newBounds);
                  VeilPacketManager.server().sendPacket(new class_8710[]{new HoneyGlueChangeBoundsPacket(newBounds, this.hoveredGlue.method_5667())});
               } else {
                  SimLang.text((String)pair.getSecond() + getDimensionalText(bb)).color(SimColors.NUH_UH_RED).sendStatus(player);
               }
            }

            return new InteractCallback.Result(true);
         } else {
            return InteractCallback.Result.empty();
         }
      }
   }

   @Override
   public void clientTick(class_1937 level, class_746 player) {
      class_1268 hand = this.getHoneyGlueHand(player);
      if (hand == null) {
         this.hoveredGlue = null;
         this.selectedPos = null;
         this.currentState = HoneyGlueClientHandler.State.UNBOUND;
      } else {
         class_3965 bhr = this.getHitResult();
         this.renderSelection(bhr, player.method_5715() ? SimColors.DISCARDABLE_ORANGE : SimColors.ACTIVE_YELLOW);
         this.updateHovered();
         this.renderHoneyGlue();
         this.checkBBValidity(player, player.method_5998(hand), bhr.method_17777(), AllKeys.altDown() || bhr.method_17783() != class_240.field_1333);
      }
   }

   private void renderSelection(class_3965 bhr, int color) {
      if (AllKeys.altDown() && !AllKeys.shiftDown() && this.currentState == HoneyGlueClientHandler.State.UNBOUND) {
         Outliner.getInstance()
            .showAABB("HoneyGlue", new class_238(bhr.method_17777()))
            .colored(color)
            .withFaceTexture(SimSpecialTextures.HONEY_GLUE)
            .disableLineNormals()
            .lineWidth(0.0625F);
      } else if ((AllKeys.altDown() || bhr.method_17783() != class_240.field_1333) && this.currentState == HoneyGlueClientHandler.State.BINDING) {
         if (Sable.HELPER.getContainingClient(bhr.method_17777()) != Sable.HELPER.getContainingClient(this.selectedPos)) {
            return;
         }

         Outliner.getInstance()
            .showAABB("HoneyGlue", class_238.method_54784(bhr.method_17777(), this.selectedPos))
            .colored(color)
            .withFaceTexture(SimSpecialTextures.HONEY_GLUE)
            .disableLineNormals()
            .lineWidth(0.0625F);
      }
   }

   public void updateHovered() {
      class_1657 player = SimDistUtil.getClientPlayer();
      class_243 baseOrigin = player.method_33571();
      class_243 baseTarget = RaycastHelper.getTraceTarget(player, player.method_45325(class_5134.field_47758) * 5.0, baseOrigin);
      HoneyGlueEntity closestGlue = null;
      double distance = Double.MAX_VALUE;
      class_2350 closestDir = null;

      for (HoneyGlueEntity entity : getHoneyGlue(player)) {
         class_238 toClip = entity.method_5829();
         SubLevel subLevel = Sable.HELPER.getContainingClient(toClip.method_1005());
         class_243 subLevelOrigin = baseOrigin;
         class_243 subLevelTarget = baseTarget;
         if (subLevel != null) {
            subLevelOrigin = subLevel.logicalPose().transformPositionInverse(baseOrigin);
            subLevelTarget = subLevel.logicalPose().transformPositionInverse(baseTarget);
         }

         boolean contains = toClip.method_1006(subLevelOrigin);
         Optional<class_243> clip;
         if (contains) {
            clip = toClip.method_992(subLevelTarget, subLevelOrigin);
         } else {
            clip = toClip.method_992(subLevelOrigin, subLevelTarget);
         }

         if (clip.isPresent()) {
            double hitDist = clip.get().method_1025(subLevelOrigin);
            if (hitDist < distance) {
               distance = hitDist;
               closestGlue = entity;
               closestDir = this.getDirectionFromAABBClip(toClip, subLevelOrigin, subLevelTarget, contains);
            }
         }
      }

      this.hoveredFace = closestDir;
      this.hoveredGlue = closestGlue;
   }

   private void renderHoneyGlue() {
      if (this.currentState == HoneyGlueClientHandler.State.UNBOUND) {
         for (HoneyGlueEntity entity : getHoneyGlue(SimDistUtil.getClientPlayer())) {
            if (entity != this.hoveredGlue) {
               Outliner.getInstance()
                  .showAABB("HoneyGluePassive" + entity, entity.method_5829())
                  .colored(SimColors.PERCHANCE_ORANGE)
                  .disableLineNormals()
                  .lineWidth(0.015625F);
            }
         }

         if (this.hoveredGlue != null) {
            Outliner.getInstance()
               .chaseAABB("HoneyGlueActive" + this.hoveredGlue.method_5628(), this.hoveredGlue.method_5829())
               .colored(SimColors.ACTIVE_YELLOW)
               .withFaceTexture(SimSpecialTextures.HONEY_GLUE)
               .highlightFace(this.hoveredFace)
               .disableLineNormals()
               .lineWidth(0.0625F);
         }
      }
   }

   private boolean checkBBValidity(class_1657 player, class_1799 honeyGlueStack, class_2338 hoveredPos, boolean showText) {
      int color = SimColors.ACTIVE_YELLOW;
      if (this.currentState == HoneyGlueClientHandler.State.BINDING) {
         String key = "super_glue.click_to_confirm";
         class_9323 components = honeyGlueStack.method_57353();
         class_238 bb = class_238.method_54784(this.selectedPos, hoveredPos);
         boolean showDimensions = true;
         if (HoneyGlueMaxSizing.checkBBMax(bb)) {
            key = "super_glue.too_far";
            color = SimColors.DISCARDABLE_ORANGE;
         } else if (!components.method_57832(class_9334.field_50072)) {
            key = "super_glue.not_enough";
            showDimensions = false;
            color = SimColors.DISCARDABLE_ORANGE;
         } else if (player.method_5715()) {
            key = "super_glue.click_to_discard";
            showDimensions = false;
            color = SimColors.DISCARDABLE_ORANGE;
         }

         if (showText) {
            String dimensions = getDimensionalText(bb);
            CreateLang.translate(key, new Object[0]).text(showDimensions ? dimensions : ".").color(color).sendStatus(player);
         }
      }

      return color == SimColors.ACTIVE_YELLOW;
   }

   public class_3965 getHitResult() {
      class_1657 player = SimDistUtil.getClientPlayer();
      class_1937 level = player.method_37908();
      class_3959 clipContext = new class_3959(
         player.method_33571(),
         player.method_33571().method_1019(player.method_5828(SimDistUtil.getPartialTick()).method_1021(player.method_45325(class_5134.field_47758))),
         class_3960.field_17558,
         class_242.field_1348,
         class_3726.method_16194()
      );
      return level.method_17742(clipContext);
   }

   public class_2350 getDirectionFromAABBClip(class_238 aabb, class_243 origin, class_243 end, boolean inside) {
      if (inside) {
         class_243 temp = origin;
         origin = end;
         end = temp;
      }

      double d = end.field_1352 - origin.field_1352;
      double e = end.field_1351 - origin.field_1351;
      double f = end.field_1350 - origin.field_1350;
      return AABBMixin.invokeGetDirection(aabb, origin, new double[]{1.0}, null, d, e, f);
   }

   public class_238 extendHoneyBB(class_238 bb, int delta) {
      if (this.hoveredFace == null) {
         return bb;
      } else {
         int x = this.hoveredFace.method_10148() * delta;
         int y = this.hoveredFace.method_10164() * delta;
         int z = this.hoveredFace.method_10165() * delta;
         class_2352 axisDirection = this.hoveredFace.method_10171();
         if (axisDirection == class_2352.field_11060) {
            bb = bb.method_989(-x, -y, -z);
         }

         double maxX = Math.max(bb.field_1320 - x * axisDirection.method_10181(), bb.field_1323);
         double maxY = Math.max(bb.field_1325 - y * axisDirection.method_10181(), bb.field_1322);
         double maxZ = Math.max(bb.field_1324 - z * axisDirection.method_10181(), bb.field_1321);
         return new class_238(bb.field_1323, bb.field_1322, bb.field_1321, maxX, maxY, maxZ);
      }
   }

   @NotNull
   private static String getDimensionalText(class_238 bb) {
      return "";
   }

   @NotNull
   private static List<HoneyGlueEntity> getHoneyGlue(class_1657 player) {
      return player.method_37908()
         .method_18023(
            (class_5575)SimEntityTypes.HONEY_GLUE.get(),
            player.method_5829().method_1014(((Integer)SimConfigService.INSTANCE.server().assembly.honeyGlueRange.get()).intValue()),
            e -> true
         );
   }

   @Nullable
   public class_1268 getHoneyGlueHand(class_1657 player) {
      return player.method_5998(class_1268.field_5808).method_31574((class_1792)SimItems.HONEY_GLUE.get())
         ? class_1268.field_5808
         : (player.method_5998(class_1268.field_5810).method_31574((class_1792)SimItems.HONEY_GLUE.get()) ? class_1268.field_5810 : null);
   }

   private void clearAndSwing(class_1657 player) {
      this.selectedPos = null;
      this.currentState = HoneyGlueClientHandler.State.UNBOUND;
      player.method_6104(class_1268.field_5808);
   }

   public static enum State {
      UNBOUND,
      BINDING;
   }
}
