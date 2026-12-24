package dev.eriksonn.aeronautics.content.blocks.hot_air.lifting_gas;

import net.minecraft.class_2561;

public interface LiftingGasType {
   class_2561 getName();

   double getFillingTime();

   double getEmptyingTime();

   double getLiftStrength();

   double getResponsivenessAdjustmentFactor();

   double getResponsivenessAdjustmentRange();
}
