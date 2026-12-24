package dev.simulated_team.simulated.content.blocks.velocity_sensor;

import dev.simulated_team.simulated.index.SimBlockShapes;
import java.util.Arrays;
import net.createmod.catnip.math.VoxelShaper;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_265;

public class VelocitySensorShaper extends VoxelShaper {
   private VoxelShaper axisFalse;
   private VoxelShaper axisTrue;

   static VelocitySensorShaper make() {
      VelocitySensorShaper shaper = new VelocitySensorShaper();
      shaper.axisFalse = forDirectional(SimBlockShapes.VELOCITY_SENSOR, class_2350.field_11036);
      shaper.axisTrue = forDirectional(rotatedCopy(SimBlockShapes.VELOCITY_SENSOR, new class_243(0.0, 90.0, 0.0)), class_2350.field_11036);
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
