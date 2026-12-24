package dev.simulated_team.simulated.fabric.service;

import dev.simulated_team.simulated.service.SimEntityDataSerialization;
import net.minecraft.class_2941;
import net.minecraft.class_2943;

public class FabricSimEntityDataSerialization implements SimEntityDataSerialization {
   @Override
   public <A, T extends class_2941<A>> void registerDataSerializer(String name, T serializer) {
      class_2943.method_12720(serializer);
   }
}
