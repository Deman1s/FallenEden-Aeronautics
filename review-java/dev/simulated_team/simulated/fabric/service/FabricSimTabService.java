package dev.simulated_team.simulated.fabric.service;

import dev.simulated_team.simulated.fabric.SimulatedFabric;
import dev.simulated_team.simulated.service.SimTabService;
import net.minecraft.class_1761;

public class FabricSimTabService implements SimTabService {
   @Override
   public class_1761 getCreativeTab() {
      return SimulatedFabric.TAB;
   }
}
