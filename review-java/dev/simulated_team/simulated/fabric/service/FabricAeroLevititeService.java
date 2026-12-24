package dev.simulated_team.simulated.fabric.service;

import dev.eriksonn.aeronautics.index.AeroFluids;
import dev.eriksonn.aeronautics.service.AeroLevititeService;
import net.minecraft.class_1792;
import net.minecraft.class_3611;

public class FabricAeroLevititeService implements AeroLevititeService {
   @Override
   public class_1792 getBucket() {
      return (class_1792)AeroFluids.LEVITITE_BLEND.getBucket().orElseThrow();
   }

   @Override
   public class_3611 getFluid() {
      return AeroFluids.LEVITITE_BLEND.getSource();
   }
}
