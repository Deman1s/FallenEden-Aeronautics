package dev.simulated_team.simulated.ponder.records;

import net.minecraft.class_243;

public record PonderLineRecord(class_243 startPos, class_243 endPos) {
   public static PonderLineRecord withOffset(class_243 startPos, class_243 endPos) {
      return new PonderLineRecord(startPos.method_1031(87.0, 0.0, 0.0), endPos.method_1031(87.0, 0.0, 0.0));
   }

   public static PonderLineRecord withOffset(double startPosX, double startPosY, double endPosX, double endPosY) {
      return new PonderLineRecord(new class_243(startPosX + 87.0, startPosY, 0.0), new class_243(endPosX + 87.0, endPosY, 0.0));
   }
}
