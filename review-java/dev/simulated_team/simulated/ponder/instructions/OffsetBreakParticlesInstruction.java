package dev.simulated_team.simulated.ponder.instructions;

import net.createmod.ponder.api.level.PonderLevel;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.PonderInstruction;
import net.minecraft.class_238;
import net.minecraft.class_2388;
import net.minecraft.class_2398;
import net.minecraft.class_2680;
import net.minecraft.class_3532;

public class OffsetBreakParticlesInstruction extends PonderInstruction {
   class_238 bb;
   class_2680 state;

   public boolean isComplete() {
      return true;
   }

   public void addBlockDestroyEffects(PonderLevel level, class_238 bb, class_2680 state) {
      double d1 = Math.min(1.0, bb.field_1320 - bb.field_1323);
      double d2 = Math.min(1.0, bb.field_1325 - bb.field_1322);
      double d3 = Math.min(1.0, bb.field_1324 - bb.field_1321);
      int i = Math.max(2, class_3532.method_15384(d1 / 0.25));
      int j = Math.max(2, class_3532.method_15384(d2 / 0.25));
      int k = Math.max(2, class_3532.method_15384(d3 / 0.25));

      for (int l = 0; l < i; l++) {
         for (int i1 = 0; i1 < j; i1++) {
            for (int j1 = 0; j1 < k; j1++) {
               double subPosX = (l + 0.5) / i;
               double subPosY = (i1 + 0.5) / j;
               double subPosZ = (j1 + 0.5) / k;
               double posX = subPosX * d1 + bb.field_1323;
               double posY = subPosY * d2 + bb.field_1322;
               double posZ = subPosZ * d3 + bb.field_1321;
               level.method_8406(new class_2388(class_2398.field_11217, state), posX, posY, posZ, subPosX - 0.5, subPosY - 0.5, subPosZ - 0.5);
            }
         }
      }
   }

   public OffsetBreakParticlesInstruction(class_238 bb, class_2680 state) {
      this.bb = bb;
      this.state = state;
   }

   public void tick(PonderScene scene) {
      PonderLevel level = scene.getWorld();
      this.addBlockDestroyEffects(level, this.bb, this.state);
   }
}
