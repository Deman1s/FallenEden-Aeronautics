package dev.eriksonn.aeronautics.content.blocks.hot_air.lifting_gas;

import dev.eriksonn.aeronautics.config.AeroConfig;
import dev.eriksonn.aeronautics.data.AeroLang;
import net.minecraft.class_2561;

public class SteamLiftingGas implements LiftingGasType {
   @Override
   public class_2561 getName() {
      return AeroLang.translate("lifting_gas.steam").component();
   }

   @Override
   public double getFillingTime() {
      return 180.0;
   }

   @Override
   public double getEmptyingTime() {
      return 180.0;
   }

   @Override
   public double getLiftStrength() {
      return (Double)AeroConfig.server().physics.steamStrength.get();
   }

   @Override
   public double getResponsivenessAdjustmentFactor() {
      return 5.0;
   }

   @Override
   public double getResponsivenessAdjustmentRange() {
      return 0.05;
   }
}
