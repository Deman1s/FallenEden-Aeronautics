package dev.simulated_team.simulated.content.blocks.handle;

import dev.simulated_team.simulated.index.SimBlockShapes;
import java.util.Arrays;
import net.createmod.catnip.math.VoxelShaper;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_265;

public class HandleShaper extends VoxelShaper {
   private VoxelShaper axisFalse;
   private VoxelShaper axisTrue;

   public static HandleShaper make() {
      HandleShaper shaper = new HandleShaper();
      shaper.axisFalse = forDirectional(SimBlockShapes.HANDLE, class_2350.field_11036);
      shaper.axisTrue = forDirectional(rotatedCopy(SimBlockShapes.HANDLE, new class_243(0.0, 90.0, 0.0)), class_2350.field_11036);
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
