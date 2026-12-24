package dev.eriksonn.aeronautics.content.blocks.levitite;

import com.simibubi.create.foundation.transfer.fluid.BaseFlowingFluid.Properties;
import com.simibubi.create.foundation.transfer.fluid.BaseFlowingFluid.Source;
import dev.eriksonn.aeronautics.api.levitite_blend_crystallization.LevititeBlendDummyInterface;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_3610;

public class LevititeBlendSource extends Source implements LevititeBlendDummyInterface {
   public LevititeBlendSource(Properties properties) {
      super(properties);
   }

   public void method_15778(class_1937 level, class_2338 pos, class_3610 state) {
      super.method_15778(level, pos, state);
      LevititeBlendDummyInterface.super.levititeBlendTick(level, pos, state);
   }
}
