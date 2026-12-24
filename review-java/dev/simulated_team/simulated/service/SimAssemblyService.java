package dev.simulated_team.simulated.service;

import net.minecraft.class_2680;

public interface SimAssemblyService {
   SimAssemblyService INSTANCE = ServiceUtil.load(SimAssemblyService.class);

   boolean canStickTo(class_2680 var1, class_2680 var2);
}
