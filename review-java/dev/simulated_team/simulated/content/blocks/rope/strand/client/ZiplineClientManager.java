package dev.simulated_team.simulated.content.blocks.rope.strand.client;

import com.simibubi.create.AllTags.AllItemTags;
import com.simibubi.create.foundation.utility.RaycastHelper;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.math.OrientedBoundingBox3d;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.network.packets.RopeBreakPacket;
import dev.simulated_team.simulated.network.packets.RopeRidingPacket;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.util.SimColors;
import dev.simulated_team.simulated.util.SimMathUtils;
import dev.simulated_team.simulated.util.click_interactions.InteractCallback;
import foundry.veil.api.network.VeilPacketManager;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Optional;
import java.util.UUID;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.minecraft.class_1109;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_8710;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class ZiplineClientManager implements InteractCallback {
   private static final double CONTINUOUS_STEP_SIZE = 0.25;
   private static final double HALF_THICKNESS = 0.25;
   public static UUID ridingRope = null;
   public static UUID hoveringRope = null;
   private static int groundedTimer = 0;

   public static void tick() {
      if (ridingRope != null) {
         ridingTick();
      } else {
         groundedTimer = 0;
      }

      class_310 mc = class_310.method_1551();
      if (!isRopeInteractable(mc.field_1724.method_6047())) {
         hoveringRope = null;
      } else {
         double maxRange = mc.field_1724.method_45325(class_5134.field_47758) + 1.0;
         class_239 hitResult = mc.field_1765;
         ClientLevelRopeManager ropeManager = ClientLevelRopeManager.getOrCreate(mc.field_1687);
         Vector3d from = JOMLConversion.toJOML(mc.field_1724.method_33571());
         Vector3d to = JOMLConversion.toJOML(RaycastHelper.getTraceTarget(mc.field_1724, maxRange, JOMLConversion.toMojang(from)));
         double bestDiffSqr = hitResult == null
            ? Float.MAX_VALUE
            : Sable.HELPER.projectOutOfSubLevel(mc.field_1687, hitResult.method_17784()).method_1028(from.x, from.y, from.z);
         hoveringRope = raycastRope(ropeManager, from, to, bestDiffSqr, 0.25);
         if (ridingRope == null && hoveringRope == null && mc.field_1690.field_1904.method_1434() && !mc.field_1724.method_5715()) {
            holdUseSearch(ropeManager, mc.field_1724, from, to, bestDiffSqr);
         }
      }
   }

   @Nullable
   public static UUID raycastRope(ClientLevelRopeManager ropeManager, Vector3dc from, Vector3dc to, double bestDiffSqr, double halfThickness) {
      Vector3d localFrom = new Vector3d();
      Vector3d localTo = new Vector3d();
      Vector3d normal = new Vector3d();
      UUID bestHovering = null;

      for (ClientRopeStrand strand : ropeManager.getAllStrands()) {
         ObjectArrayList<ClientRopePoint> points = strand.getPoints();

         for (int i = 0; i < points.size() - 1; i++) {
            ClientRopePoint point0 = (ClientRopePoint)points.get(i);
            ClientRopePoint point1 = (ClientRopePoint)points.get(i + 1);
            point1.position().sub(point0.position(), normal).normalize();
            class_238 bounds = new class_238(-halfThickness, 0.0, -halfThickness, halfThickness, point0.position().distance(point1.position()), halfThickness);
            Quaternionf rot = SimMathUtils.getQuaternionfFromVectorRotation(OrientedBoundingBox3d.UP, normal);
            rot.transformInverse(localFrom.set(from).sub(point0.position()));
            rot.transformInverse(localTo.set(to).sub(point0.position()));
            Optional<class_243> clip = bounds.method_992(JOMLConversion.toMojang(localFrom), JOMLConversion.toMojang(localTo));
            if (!clip.isEmpty()) {
               double distanceToSqr = clip.get().method_1028(localFrom.x, localFrom.y, localFrom.z);
               if (!(distanceToSqr > bestDiffSqr)) {
                  bestDiffSqr = distanceToSqr;
                  bestHovering = strand.getUuid();
               }
            }
         }
      }

      return bestHovering;
   }

   private static void holdUseSearch(ClientLevelRopeManager ropeManager, class_1657 player, Vector3d from, Vector3d to, double bestDiffSqr) {
      class_243 oldPlayerPosition = new class_243(player.field_6014, player.field_6036, player.field_5969);
      class_243 playerMovement = player.method_19538().method_1020(oldPlayerPosition);
      double length = Math.min(playerMovement.method_1033(), 15.0);
      if (length > 1.0E-4) {
         playerMovement = playerMovement.method_1029();
      }

      Vector3d offsetFrom = new Vector3d();
      Vector3d offsetTo = new Vector3d();
      Vector3d offset = new Vector3d();

      for (double i = 0.0; i < Math.max(length, 0.01); i += 0.25) {
         JOMLConversion.toJOML(playerMovement, offset).mul(-i);
         offsetFrom.set(from).add(offset);
         offsetTo.set(to).add(offset);
         UUID foundStrand = raycastRope(ropeManager, offsetFrom, offsetTo, bestDiffSqr, 0.25);
         if (foundStrand != null) {
            ClientRopeStrand strand = ropeManager.getStrand(foundStrand);
            if (strand != null) {
               ZiplineClientManager.ClosestQuery query = getClosestPointOnStrand(strand, player);
               if (canStartRiding(query, player, true)) {
                  embark(foundStrand);
                  player.method_6104(class_1268.field_5808);
                  return;
               }
            }
         }
      }
   }

   private static void ridingTick() {
      class_310 mc = class_310.method_1551();
      if (!mc.method_1493()) {
         if (!AllItemTags.CHAIN_RIDEABLE.matches(mc.field_1724.method_6047())) {
            disembark();
         } else {
            ClientLevelRopeManager ropeHandler = ClientLevelRopeManager.getOrCreate(mc.field_1687);
            ClientRopeStrand strand = ropeHandler.getStrand(ridingRope);
            if (mc.field_1724.method_24828()) {
               groundedTimer++;
            } else {
               groundedTimer = 0;
            }

            if (groundedTimer <= 5 && !mc.field_1724.method_5715() && !mc.field_1724.method_31549().field_7479 && strand != null) {
               float chainYOffset = 0.5F * mc.field_1724.method_55693();
               class_243 playerPosition = mc.field_1724.method_19538().method_1031(0.0, mc.field_1724.method_5829().method_17940() + chainYOffset, 0.0);
               ZiplineClientManager.ClosestQuery query = getClosestPointOnStrand(strand, playerPosition);
               boolean isEnd = query.position().distanceSquared(((ClientRopePoint)strand.getPoints().getLast()).position()) < 0.25;
               boolean isStart = query.position().distanceSquared(((ClientRopePoint)strand.getPoints().getFirst()).position()) < 0.25;
               class_243 mojNormal = new class_243(query.normal.x, query.normal.y, query.normal.z);
               double exitThreshold = 0.6;
               class_243 exitingMovement = mc.field_1724.method_18798();
               if (!(exitingMovement.method_1027() > 1.0E-8)
                  || (!isEnd || !(exitingMovement.method_1029().method_1026(mojNormal) > 0.6))
                     && (!isStart || !(exitingMovement.method_1029().method_1026(mojNormal) < -0.6))) {
                  class_243 target = JOMLConversion.toMojang(query.position());
                  class_243 diff = target.method_1020(playerPosition);
                  class_243 normal = JOMLConversion.toMojang(query.normal());
                  class_243 assistanceForce = normal.method_1021(mc.field_1724.method_18798().method_1026(normal)).method_1021(0.04);
                  double reach = mc.field_1724.method_45325(class_5134.field_47758) + 1.0;
                  if (diff.method_1027() > reach * reach) {
                     disembark();
                  } else {
                     class_243 dampingForce = mc.field_1724.method_18798().method_1021(-0.6);
                     dampingForce = dampingForce.method_1020(normal.method_1021(normal.method_1026(dampingForce)));
                     float diffLength = diff.method_1027() > 0.0 ? class_3532.method_15355((float)diff.method_1033()) : 0.0F;
                     mc.field_1724
                        .method_18799(
                           mc.field_1724.method_18798().method_1019(dampingForce).method_1019(assistanceForce).method_1019(diff.method_1021(diffLength * 0.3))
                        );
                     mc.field_1724.field_6017 = 0.0F;
                     if (AnimationTickHolder.getTicks() % 10 == 0) {
                        VeilPacketManager.server().sendPacket(new class_8710[]{new RopeRidingPacket(ridingRope, false)});
                     }
                  }
               } else {
                  disembark();
               }
            } else {
               disembark();
            }
         }
      }
   }

   public static boolean canStartRidingDistance(ZiplineClientManager.ClosestQuery query, class_1657 player) {
      double reach = player.method_45325(class_5134.field_47758) + 1.0;
      return query.position.distanceSquared(JOMLConversion.toJOML(player.method_19538())) <= reach * reach;
   }

   public static boolean canStartRidingSteepness(ZiplineClientManager.ClosestQuery query, class_1657 player) {
      double verticalDot = query.normal.dot(new Vector3d(0.0, 1.0, 0.0));
      return Math.abs(verticalDot) <= Math.sin(Math.toRadians(SimConfigService.INSTANCE.server().blocks.maxRopeZiplineAngle.getF()));
   }

   public static boolean canStartRiding(ZiplineClientManager.ClosestQuery query, class_1657 player, boolean sendMessage) {
      if (!canStartRidingDistance(query, player)) {
         if (sendMessage) {
            player.method_7353(SimLang.translate("zipline.too_far").color(SimColors.NUH_UH_RED).component(), true);
         }

         return false;
      } else if (!canStartRidingSteepness(query, player)) {
         if (sendMessage) {
            player.method_7353(SimLang.translate("zipline.too_steep").color(SimColors.NUH_UH_RED).component(), true);
         }

         return false;
      } else {
         return true;
      }
   }

   public static ZiplineClientManager.ClosestQuery getClosestPointOnStrand(ClientRopeStrand strand, class_243 playerPosition) {
      ObjectArrayList<ClientRopePoint> points = strand.getPoints();
      double minDistanceSquared = Double.MAX_VALUE;
      Vector3d minPoint = new Vector3d();
      Vector3d minNormal = new Vector3d();
      Vector3d point = new Vector3d();
      Vector3d diff = new Vector3d();
      Vector3d normalizedDiff = new Vector3d();

      for (int i = 0; i < points.size() - 1; i++) {
         Vector3dc pointA = ((ClientRopePoint)points.get(i)).position();
         Vector3dc pointB = ((ClientRopePoint)points.get(i + 1)).position();
         pointB.sub(pointA, diff);
         diff.normalize(normalizedDiff);
         point.set(playerPosition.field_1352, playerPosition.field_1351, playerPosition.field_1350).sub(pointA);
         double along = point.dot(normalizedDiff);
         along = class_3532.method_15350(along, 0.0, diff.length());
         point.set(pointA).fma(along, normalizedDiff);
         double distance = point.distanceSquared(playerPosition.field_1352, playerPosition.field_1351, playerPosition.field_1350);
         if (distance < minDistanceSquared) {
            minPoint.set(point);
            minNormal.set(normalizedDiff);
            minDistanceSquared = distance;
         }
      }

      return new ZiplineClientManager.ClosestQuery(minPoint, minNormal);
   }

   public static ZiplineClientManager.ClosestQuery getClosestPointOnStrand(ClientRopeStrand strand, class_1657 player) {
      float chainYOffset = 0.5F * player.method_55693();
      class_243 playerPosition = player.method_19538().method_1031(0.0, player.method_5829().method_17940() + chainYOffset, 0.0);
      return getClosestPointOnStrand(strand, playerPosition);
   }

   public static boolean isRopeInteractable(class_1799 stack) {
      return AllItemTags.CHAIN_RIDEABLE.matches(stack) || stack.method_31573(SimTags.Items.DESTROYS_ROPE);
   }

   public static void embark(UUID rope) {
      class_310 mc = class_310.method_1551();
      class_2561 component = class_2561.method_43469("mount.onboard", new Object[]{mc.field_1690.field_1832.method_16007()});
      mc.field_1705.method_1758(component, false);
      mc.method_1483().method_4873(class_1109.method_4757(class_3417.field_14628, 1.0F, 0.5F));
      ridingRope = rope;
      mc.field_1724.method_31549().field_7479 = false;
      mc.field_1724.method_23670();
      VeilPacketManager.server().sendPacket(new class_8710[]{new RopeRidingPacket(ridingRope, false)});
   }

   public static void disembark() {
      if (ridingRope != null) {
         VeilPacketManager.server().sendPacket(new class_8710[]{new RopeRidingPacket(ridingRope, true)});
      }

      ridingRope = null;
      class_310.method_1551().method_1483().method_4873(class_1109.method_4757(class_3417.field_14628, 0.75F, 0.35F));
   }

   @Override
   public InteractCallback.Result onUse(int modifiers, int action, class_304 rightKey) {
      if (action != 0 && hoveringRope != null && ridingRope != hoveringRope) {
         class_310 mc = class_310.method_1551();
         class_1799 mainHandItem = mc.field_1724.method_6047();
         boolean isWrench = AllItemTags.CHAIN_RIDEABLE.matches(mainHandItem);
         boolean isDestroyer = mainHandItem.method_31573(SimTags.Items.DESTROYS_ROPE);
         if (isWrench && !mc.field_1724.method_5715()) {
            ClientLevelRopeManager ropeManager = ClientLevelRopeManager.getOrCreate(mc.field_1724.method_37908());
            ClientRopeStrand strand = ropeManager.getStrand(hoveringRope);
            if (strand == null) {
               return InteractCallback.Result.empty();
            } else {
               ZiplineClientManager.ClosestQuery query = getClosestPointOnStrand(strand, mc.field_1724);
               if (!canStartRiding(query, mc.field_1724, true)) {
                  return InteractCallback.Result.empty();
               } else {
                  embark(hoveringRope);
                  mc.field_1724.method_6104(class_1268.field_5808);
                  return new InteractCallback.Result(true);
               }
            }
         } else if (isDestroyer || isWrench && mc.field_1724.method_5715()) {
            VeilPacketManager.server().sendPacket(new class_8710[]{new RopeBreakPacket(hoveringRope)});
            mc.field_1724.method_6104(class_1268.field_5808);
            return new InteractCallback.Result(true);
         } else {
            return InteractCallback.Result.empty();
         }
      } else {
         return InteractCallback.Result.empty();
      }
   }

   public record ClosestQuery(Vector3d position, Vector3d normal) {
   }
}
