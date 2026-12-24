package dev.simulated_team.simulated.ponder.instructions;

import dev.simulated_team.simulated.ponder.outliners.LerpedLineOutline;
import dev.simulated_team.simulated.ponder.records.PonderLineRecord;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.TickingInstruction;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public class WindstreamInstruction extends TickingInstruction {
   PonderLineRecord line;
   final int size;
   final PonderPalette color;
   final String slot;
   final int lerpTicks;
   final class_238 bb;
   final class_243 windDir;
   LerpedLineOutline lerpedLine;
   class_243 oldLineStart;
   class_243 oldLineEnd;

   public WindstreamInstruction(class_238 bb, class_243 windDir, int size, PonderPalette color, String slot, int lerpTicks, int holdTicks) {
      super(false, 2 * lerpTicks + holdTicks + 1);
      this.size = size;
      this.color = color;
      this.slot = slot;
      this.lerpTicks = lerpTicks;
      this.bb = bb;
      this.windDir = windDir;
   }

   protected void firstTick(PonderScene scene) {
      super.firstTick(scene);
      class_243 lineBase = new class_243(
         (this.bb.field_1320 - this.bb.field_1323) * scene.getWorld().method_8409().method_43058() + this.bb.field_1323,
         (this.bb.field_1325 - this.bb.field_1322) * scene.getWorld().method_8409().method_43058() + this.bb.field_1322,
         (this.bb.field_1324 - this.bb.field_1321) * scene.getWorld().method_8409().method_43058() + this.bb.field_1321
      );
      this.line = PonderLineRecord.withOffset(lineBase, lineBase.method_1019(this.windDir));
      class_243 offset = new class_243(87.0, 0.0, 0.0);
      this.oldLineStart = lineBase.method_1019(offset);
      this.oldLineEnd = lineBase.method_1019(offset);
      this.lerpedLine = new LerpedLineOutline(this.line);
   }

   public void tick(PonderScene scene) {
      super.tick(scene);
      float inLerp = class_3532.method_15363((float)(this.totalTicks - this.remainingTicks) / this.lerpTicks, 0.0F, 1.0F);
      float outLerp = class_3532.method_15363((float)(this.remainingTicks - 1) / this.lerpTicks, 0.0F, 1.0F);
      float percentage = Math.min(inLerp, outLerp);
      class_243 currentStartPos = this.line.startPos().method_1020(this.line.endPos()).method_1021(percentage).method_1019(this.line.endPos());
      class_243 currentEndPos = this.line.endPos().method_1020(this.line.startPos()).method_1021(percentage).method_1019(this.line.startPos());
      this.lerpedLine
         .update(
            outLerp < inLerp ? this.line.endPos() : this.oldLineEnd,
            outLerp < inLerp ? this.oldLineStart : this.line.startPos(),
            outLerp < inLerp ? this.line.endPos() : currentEndPos,
            outLerp < inLerp ? currentStartPos : this.line.startPos()
         );
      scene.getOutliner().showOutline(this.slot, this.lerpedLine).lineWidth(this.size / 16.0F).colored(this.color.getColor());
      this.oldLineStart = currentStartPos;
      this.oldLineEnd = currentEndPos;
   }
}
