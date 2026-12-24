package dev.eriksonn.aeronautics.content.blocks.propeller.small.andesite;

import dev.eriksonn.aeronautics.config.AeroConfig;
import dev.eriksonn.aeronautics.content.blocks.propeller.small.BasePropellerBlockEntity;
import net.minecraft.class_2338;
import net.minecraft.class_2591;
import net.minecraft.class_2680;

public class AndesitePropellerBlockEntity extends BasePropellerBlockEntity {
   public AndesitePropellerBlockEntity(class_2591<?> typeIn, class_2338 pos, class_2680 state) {
      super(typeIn, pos, state);
   }

   @Override
   public double getConfigThrust() {
      return (Double)AeroConfig.server().physics.andesitePropellerThrust.get();
   }

   @Override
   public double getConfigAirflow() {
      return (Double)AeroConfig.server().physics.andesitePropellerAirflow.get();
   }

   @Override
   public float getRadius() {
      return 1.0F;
   }

   @Override
   public float getOffset() {
      return 0.1875F;
   }
}
