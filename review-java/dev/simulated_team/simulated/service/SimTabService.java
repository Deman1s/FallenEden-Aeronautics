package dev.simulated_team.simulated.service;

import net.minecraft.class_1761;

public interface SimTabService {
   SimTabService INSTANCE = ServiceUtil.load(SimTabService.class);

   class_1761 getCreativeTab();
}
