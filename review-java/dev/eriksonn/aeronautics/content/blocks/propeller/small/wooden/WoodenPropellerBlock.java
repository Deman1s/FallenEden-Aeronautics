package dev.eriksonn.aeronautics.content.blocks.propeller.small.wooden;

import dev.eriksonn.aeronautics.content.blocks.propeller.small.BasePropellerBlock;
import dev.eriksonn.aeronautics.content.blocks.propeller.small.BasePropellerBlockEntity;
import dev.eriksonn.aeronautics.index.AeroBlockEntityTypes;
import net.minecraft.class_2591;
import net.minecraft.class_4970.class_2251;

public class WoodenPropellerBlock extends BasePropellerBlock {
   public WoodenPropellerBlock(class_2251 properties) {
      super(properties);
   }

   public class_2591<? extends BasePropellerBlockEntity> getBlockEntityType() {
      return (class_2591<? extends BasePropellerBlockEntity>)AeroBlockEntityTypes.WOODEN_PROPELLER.get();
   }
}
