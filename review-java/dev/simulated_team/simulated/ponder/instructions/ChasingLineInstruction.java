package dev.simulated_team.simulated.ponder.instructions;

import dev.simulated_team.simulated.ponder.outliners.LerpedLineOutline;
import dev.simulated_team.simulated.ponder.records.PonderLineRecord;
import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.TickingInstruction;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public class ChasingLineInstruction extends TickingInstruction {
   final PonderLineRecord startLine;
   final PonderLineRecord endLine;
   final int size;
   final int color;
   final String slot;
   final FloatUnaryOperator smoothing;
   final int lerpTicks;
   LerpedLineOutline lerpedLine;
   class_243 oldLineStart;
   class_243 oldLineEnd;

   public ChasingLineInstruction(
      PonderLineRecord startLine, PonderLineRecord endLine, int size, int color, String slot, int lerpTicks, int holdTicks, FloatUnaryOperator smoothing
   ) {
      super(false, lerpTicks + holdTicks);
      this.startLine = startLine;
      this.endLine = endLine;
      this.size = size;
      this.color = color;
      this.slot = slot;
      this.smoothing = smoothing;
      this.lerpTicks = lerpTicks;
   }

   public ChasingLineInstruction(PonderLineRecord line, int size, int color, String slot, int lerpTicks, int holdTicks, FloatUnaryOperator smoothing) {
      super(false, lerpTicks + holdTicks);
      this.startLine = new PonderLineRecord(line.startPos(), line.startPos());
      this.endLine = line;
      this.size = size;
      this.color = color;
      this.slot = slot;
      this.smoothing = smoothing;
      this.lerpTicks = lerpTicks;
   }

   public ChasingLineInstruction(class_243 startPos, class_243 endPos, int size, int color, int lerpTicks, int holdTicks, FloatUnaryOperator smoothing) {
      super(false, lerpTicks + holdTicks);
      this.startLine = new PonderLineRecord(startPos, startPos);
      this.endLine = new PonderLineRecord(startPos, endPos);
      this.size = size;
      this.color = color;
      this.slot = startPos.toString();
      this.smoothing = smoothing;
      this.lerpTicks = lerpTicks;
   }

   public ChasingLineInstruction(
      class_243 startPos, class_243 endPos, int size, int color, String slot, int lerpTicks, int holdTicks, FloatUnaryOperator smoothing
   ) {
      super(false, lerpTicks + holdTicks);
      this.startLine = new PonderLineRecord(startPos, startPos);
      this.endLine = new PonderLineRecord(startPos, endPos);
      this.size = size;
      this.color = color;
      this.slot = slot;
      this.smoothing = smoothing;
      this.lerpTicks = lerpTicks;
   }

   protected void firstTick(PonderScene scene) {
      super.firstTick(scene);
      this.oldLineStart = this.startLine.startPos();
      this.oldLineEnd = this.startLine.endPos();
      this.lerpedLine = new LerpedLineOutline(this.startLine);
   }

   public void tick(PonderScene scene) {
      super.tick(scene);
      float percentage = class_3532.method_15363((float)(this.totalTicks - this.remainingTicks) / this.lerpTicks, 0.0F, 1.0F);
      percentage = this.smoothing.apply(percentage);
      class_243 currentStartPos = this.endLine.startPos().method_1020(this.startLine.startPos()).method_1021(percentage).method_1019(this.startLine.startPos());
      class_243 currentEndPos = this.endLine.endPos().method_1020(this.startLine.endPos()).method_1021(percentage).method_1019(this.startLine.endPos());
      this.lerpedLine.update(this.oldLineStart, this.oldLineEnd, currentStartPos, currentEndPos);
      scene.getOutliner().showOutline(this.slot, this.lerpedLine).lineWidth(this.size / 16.0F).colored(this.color);
      this.oldLineStart = currentStartPos;
      this.oldLineEnd = currentEndPos;
   }
}
