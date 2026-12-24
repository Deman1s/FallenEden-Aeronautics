package dev.simulated_team.simulated.ponder.instructions;

import net.createmod.catnip.math.VecHelper;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.PonderInstruction;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;

public class ColoredValueSlotInstruction extends PonderInstruction {
   public ColoredValueSlotInstruction(SceneBuilder scene, class_243 location, class_2350 side, class_243 rotation, PonderPalette color, int duration) {
      class_243 vec = location.method_1019(class_243.method_24954(side.method_10163()).method_1021(-0.0234375));
      class_243 expands = VecHelper.axisAlingedPlaneOf(side).method_1021(0.0859375);
      class_238 point = new class_238(vec, vec);
      class_238 expanded = point.method_1009(expands.field_1352, expands.field_1351, expands.field_1350);
      scene.addInstruction(new OBBOutlineInstruction(expanded, rotation, false, color, expanded.toString(), duration));
   }

   public boolean isComplete() {
      return true;
   }

   public void tick(PonderScene scene) {
   }
}
