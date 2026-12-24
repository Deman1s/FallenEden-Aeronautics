package dev.simulated_team.simulated.util.placement_helpers;

import com.simibubi.create.content.kinetics.simpleRelays.CogWheelBlock;
import com.simibubi.create.content.kinetics.simpleRelays.ICogWheel;
import java.util.function.Predicate;
import net.createmod.catnip.placement.IPlacementHelper;
import net.createmod.catnip.placement.PlacementOffset;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3965;
import net.minecraft.class_2350.class_2351;

public class CogwheelPlacementExtension extends SimplePlacementHelper {
   public CogwheelPlacementExtension(Predicate<class_1799> itemPredicate, Predicate<class_2680> statePredicate) {
      super(itemPredicate, statePredicate);
   }

   public PlacementOffset getOffset(class_1657 player, class_1937 world, class_2680 state, class_2338 pos, class_3965 ray) {
      class_1799 heldItem = player.method_5998(class_1268.field_5808);
      if (heldItem.method_7960()) {
         heldItem = player.method_5998(class_1268.field_5810);
      }

      class_2351 facingAxis;
      if (state.method_28498(class_2741.field_12496)) {
         facingAxis = (class_2351)state.method_11654(class_2741.field_12496);
      } else {
         if (!state.method_28498(class_2741.field_12525)) {
            return PlacementOffset.fail();
         }

         facingAxis = ((class_2350)state.method_11654(class_2741.field_12525)).method_10166();
      }

      if (ICogWheel.isSmallCogItem(heldItem)) {
         for (class_2350 dir : IPlacementHelper.orderedByDistanceExceptAxis(pos, ray.method_17784(), facingAxis)) {
            class_2338 newPos = pos.method_10093(dir);
            if (CogWheelBlock.isValidCogwheelPosition(false, world, newPos, facingAxis) && world.method_8320(newPos).method_45474()) {
               return PlacementOffset.success(newPos, s -> (class_2680)s.method_11657(CogWheelBlock.AXIS, facingAxis));
            }
         }
      } else {
         class_2350 closest = (class_2350)IPlacementHelper.orderedByDistanceExceptAxis(pos, ray.method_17784(), facingAxis).get(0);

         for (class_2350 dirx : IPlacementHelper.orderedByDistanceExceptAxis(
            pos, ray.method_17784(), facingAxis, d -> d.method_10166() != closest.method_10166()
         )) {
            class_2338 newPos = pos.method_10093(dirx).method_10093(closest);
            if (world.method_8320(newPos).method_45474() && CogWheelBlock.isValidCogwheelPosition(ICogWheel.isLargeCog(state), world, newPos, facingAxis)) {
               return PlacementOffset.success(newPos, s -> (class_2680)s.method_11657(CogWheelBlock.AXIS, facingAxis));
            }
         }
      }

      return PlacementOffset.fail();
   }
}
