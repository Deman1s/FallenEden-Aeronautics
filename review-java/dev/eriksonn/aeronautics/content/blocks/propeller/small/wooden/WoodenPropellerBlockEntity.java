package dev.eriksonn.aeronautics.content.blocks.propeller.small.wooden;

import dev.eriksonn.aeronautics.config.AeroConfig;
import dev.eriksonn.aeronautics.content.blocks.propeller.small.BasePropellerBlockEntity;
import net.minecraft.class_2338;
import net.minecraft.class_2591;
import net.minecraft.class_2680;

public class WoodenPropellerBlockEntity extends BasePropellerBlockEntity {
   public WoodenPropellerBlockEntity(class_2591<?> typeIn, class_2338 pos, class_2680 state) {
      super(typeIn, pos, state);
   }

   @Override
   public double getConfigThrust() {
      return (Double)AeroConfig.server().physics.woodenPropellerThrust.get();
   }

   @Override
   public double getConfigAirflow() {
      return (Double)AeroConfig.server().physics.woodenPropellerAirflow.get();
   }

   @Override
   public float getRadius() {
      return 1.5F;
   }

   @Override
   public float getOffset() {
      return 0.1875F;
   }
}
