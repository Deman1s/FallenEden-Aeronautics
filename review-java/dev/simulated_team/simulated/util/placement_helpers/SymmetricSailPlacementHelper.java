package dev.simulated_team.simulated.util.placement_helpers;

import java.util.function.Predicate;
import net.createmod.catnip.placement.IPlacementHelper;
import net.createmod.catnip.placement.PlacementOffset;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3965;
import net.minecraft.class_2350.class_2351;

public class SymmetricSailPlacementHelper extends SimplePlacementHelper {
   public SymmetricSailPlacementHelper(Predicate<class_1799> itemPredicate, Predicate<class_2680> statePredicate) {
      super(itemPredicate, statePredicate);
   }

   public PlacementOffset getOffset(class_1657 player, class_1937 world, class_2680 state, class_2338 pos, class_3965 ray) {
      if (state.method_28498(class_2741.field_12496)) {
         class_2351 axis = (class_2351)state.method_11654(class_2741.field_12496);

         for (class_2350 dir : IPlacementHelper.orderedByDistanceExceptAxis(pos, ray.method_17784(), axis)) {
            if (world.method_8320(pos.method_10093(dir)).method_45474()) {
               return PlacementOffset.success(pos.method_10093(dir), s -> (class_2680)s.method_11657(class_2741.field_12496, axis));
            }
         }

         return PlacementOffset.fail();
      } else {
         return PlacementOffset.fail();
      }
   }
}
