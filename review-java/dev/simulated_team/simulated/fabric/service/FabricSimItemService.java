package dev.simulated_team.simulated.fabric.service;

import com.simibubi.create.AllTags.AllItemTags;
import dev.simulated_team.simulated.service.SimItemService;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.class_1799;

public class FabricSimItemService implements SimItemService {
   private static final int SPECIAL_BURN_TIME = 3200;

   @Override
   public int getBurnTime(class_1799 stack) {
      if (stack.method_7960()) {
         return 0;
      } else {
         Integer burnTime = (Integer)FuelRegistry.INSTANCE.get(stack.method_7909());
         return burnTime == null ? 0 : burnTime;
      }
   }

   @Override
   public int getSuperheatedBurnTime(class_1799 stack) {
      if (stack.method_7960()) {
         return 0;
      } else {
         return AllItemTags.BLAZE_BURNER_FUEL_SPECIAL.matches(stack) ? 3200 : 0;
      }
   }
}
