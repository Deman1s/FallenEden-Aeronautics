package dev.simulated_team.simulated.content.blocks.throttle_lever;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.simulated_team.simulated.index.SimBlocks;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Collection;
import java.util.Set;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_5134;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3f;

public class ThrottleLeverClientGripHandler {
   private static final class_4587 stack = new class_4587();
   private static final Set<ThrottleLeverBlockEntity> nearbyThrottleLevers = new ObjectOpenHashSet();

   public static void tickGrip(ThrottleLeverBlockEntity blockEntity) {
      if (!isInvalid(blockEntity)) {
         nearbyThrottleLevers.add(blockEntity);
      }
   }

   private static boolean isInvalid(ThrottleLeverBlockEntity blockEntity) {
      if (blockEntity.method_11015()) {
         return true;
      } else {
         class_310 minecraft = class_310.method_1551();
         class_746 player = minecraft.field_1724;
         if (player == null) {
            return true;
         } else {
            double reach = player.method_5996(class_5134.field_47758).method_6194() + 2.0;
            class_2338 blockPos = blockEntity.method_11016();
            return player.method_5707(blockPos.method_46558()) > reach * reach;
         }
      }
   }

   public static void clearNearbyThrottleLevers() {
      nearbyThrottleLevers.removeIf(ThrottleLeverClientGripHandler::isInvalid);
   }

   public static Collection<ThrottleLeverBlockEntity> getNearbyThrottleLevers() {
      return nearbyThrottleLevers;
   }

   public static Double raycastLever(class_243 eyePosMoj, class_243 viewVectorMoj, ThrottleLeverBlockEntity lever, float partialTicks) {
      class_746 player = class_310.method_1551().field_1724;

      assert player != null;

      class_2338 leverPos = lever.method_11016();
      Vector3d eyePos = JOMLConversion.toJOML(eyePosMoj);
      Vector3d viewVector = JOMLConversion.toJOML(viewVectorMoj);
      ClientSubLevel subLevel = Sable.HELPER.getContainingClient(lever);
      if (subLevel != null) {
         Pose3dc pose = subLevel.renderPose(partialTicks);
         pose.transformPositionInverse(eyePos);
         pose.transformNormalInverse(viewVector);
      }

      stack.method_22903();
      stack.method_22904(leverPos.method_10263() - eyePos.x, leverPos.method_10264() - eyePos.y, leverPos.method_10260() - eyePos.z);
      ThrottleLeverRenderer.transformHandleExternal(lever, partialTicks, stack);
      Matrix4f pose = stack.method_23760().method_23761();
      pose.invert();
      stack.method_22909();
      Vector3f localViewPosition = pose.transformPosition(new Vector3f());
      Vector3f localViewDirection = pose.transformDirection(new Vector3f((float)viewVector.x, (float)viewVector.y, (float)viewVector.z));
      class_265 leverShape = ((ThrottleLeverBlock)SimBlocks.THROTTLE_LEVER.get()).getHandleShape(SimBlocks.THROTTLE_LEVER.getDefaultState());
      eyePos.set(localViewPosition);
      viewVector.set(localViewDirection).mul(player.method_55754()).add(eyePos);
      class_3965 hitResult = leverShape.method_1092(JOMLConversion.toMojang(eyePos), JOMLConversion.toMojang(viewVector), class_2338.field_10980);
      if (hitResult != null && hitResult.method_17783() != class_240.field_1333) {
         class_243 location = hitResult.method_17784();
         return eyePos.distanceSquared(location.field_1352, location.field_1351, location.field_1350);
      } else {
         return null;
      }
   }
}
