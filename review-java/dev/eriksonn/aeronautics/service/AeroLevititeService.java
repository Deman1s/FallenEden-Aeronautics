package dev.eriksonn.aeronautics.service;

import dev.simulated_team.simulated.service.ServiceUtil;
import net.minecraft.class_1792;
import net.minecraft.class_3611;

public interface AeroLevititeService {
   AeroLevititeService INSTANCE = ServiceUtil.load(AeroLevititeService.class);

   class_1792 getBucket();

   class_3611 getFluid();
}
