package dev.simulated_team.simulated.util;

import java.util.Arrays;
import net.createmod.catnip.math.VoxelShaper;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_265;

public class DirectionalAxisShaper extends VoxelShaper {
   private VoxelShaper axisFalse;
   private VoxelShaper axisTrue;

   public static DirectionalAxisShaper make(class_265 shape) {
      DirectionalAxisShaper shaper = new DirectionalAxisShaper();
      shaper.axisFalse = forDirectional(shape, class_2350.field_11036);
      shaper.axisTrue = forDirectional(rotatedCopy(shape, new class_243(0.0, 90.0, 0.0)), class_2350.field_11036);
      Arrays.asList(class_2350.field_11034, class_2350.field_11039).forEach(direction -> {
         class_265 mem = shaper.axisFalse.get(direction);
         shaper.axisFalse.withShape(shaper.axisTrue.get(direction), direction);
         shaper.axisTrue.withShape(mem, direction);
      });
      return shaper;
   }

   public class_265 get(class_2350 direction, boolean axisAlong) {
      return (axisAlong ? this.axisTrue : this.axisFalse).get(direction);
   }
}
