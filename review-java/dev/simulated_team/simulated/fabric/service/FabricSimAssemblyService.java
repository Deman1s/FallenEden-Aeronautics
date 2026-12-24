package dev.simulated_team.simulated.fabric.service;

import dev.simulated_team.simulated.service.SimAssemblyService;
import net.minecraft.class_2246;
import net.minecraft.class_2680;

public class FabricSimAssemblyService implements SimAssemblyService {
   @Override
   public boolean canStickTo(class_2680 stateA, class_2680 stateB) {
      if (stateA.method_27852(class_2246.field_10030)) {
         return !stateB.method_27852(class_2246.field_21211);
      } else {
         return stateA.method_27852(class_2246.field_21211)
            ? !stateB.method_27852(class_2246.field_10030)
            : stateB.method_27852(class_2246.field_10030) || stateB.method_27852(class_2246.field_21211);
      }
   }
}
