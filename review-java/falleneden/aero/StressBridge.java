package falleneden.aero;

import com.simibubi.create.api.stress.BlockStressValues;
import com.simibubi.create.infrastructure.config.CStress;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.util.nullness.NonNullUnaryOperator;
import net.minecraft.class_2248;

public final class StressBridge {
   public static void register(String var0, CStress var1) {
      BlockStressValues.IMPACTS.registerProvider(var1::getImpact);
      BlockStressValues.CAPACITIES.registerProvider(var1::getCapacity);
   }

   public static <B extends class_2248, P> NonNullUnaryOperator<BlockBuilder<B, P>> speed(int var0) {
      return var1 -> {
         var1.onRegister(BlockStressValues.setGeneratorSpeed(var0));
         return var1;
      };
   }
}
