package dev.simulated_team.simulated.service;

import net.minecraft.class_1799;
import net.minecraft.class_3611;

public interface SimFluidService {
   SimFluidService INSTANCE = ServiceUtil.load(SimFluidService.class);

   long mbToLoaderUnits(long var1);

   class_3611 getFluidInItem(class_1799 var1);
}
