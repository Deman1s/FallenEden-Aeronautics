package dev.simulated_team.simulated.util.placement_helpers;

import java.util.function.Predicate;
import net.createmod.catnip.placement.IPlacementHelper;
import net.minecraft.class_1799;
import net.minecraft.class_2680;

public abstract class SimplePlacementHelper implements IPlacementHelper {
   Predicate<class_1799> itemPredicate;
   Predicate<class_2680> statePredicate;

   public SimplePlacementHelper(Predicate<class_1799> itemPredicate, Predicate<class_2680> statePredicate) {
      this.itemPredicate = itemPredicate;
      this.statePredicate = statePredicate;
   }

   public Predicate<class_1799> getItemPredicate() {
      return this.itemPredicate;
   }

   public Predicate<class_2680> getStatePredicate() {
      return this.statePredicate;
   }
}
