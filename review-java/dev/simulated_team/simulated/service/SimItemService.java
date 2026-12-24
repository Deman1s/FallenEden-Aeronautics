package dev.simulated_team.simulated.service;

import net.minecraft.class_1767;
import net.minecraft.class_1769;
import net.minecraft.class_1799;

public interface SimItemService {
   SimItemService INSTANCE = ServiceUtil.load(SimItemService.class);

   static class_1767 getDyeColor(class_1799 itemStack) {
      return itemStack.method_7909() instanceof class_1769 dyeItem ? dyeItem.method_7802() : null;
   }

   int getBurnTime(class_1799 var1);

   int getSuperheatedBurnTime(class_1799 var1);
}
