package dev.simulated_team.simulated.ponder.instructions;

import java.util.Objects;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.TickingInstruction;
import net.minecraft.class_238;
import net.minecraft.class_243;

public class ChaseAABBWithLinkInstruction extends TickingInstruction {
   protected final ElementLink<WorldSectionElement> elementLink;
   protected WorldSectionElement element;
   protected final class_238 bb;
   protected final Object slot;
   protected final PonderPalette color;
   protected double timeShift;
   protected class_243 previousOffset;

   public ChaseAABBWithLinkInstruction(
      ElementLink<WorldSectionElement> elementLink, PonderPalette color, Object slot, class_238 bb, int ticks, double timeShift
   ) {
      super(false, ticks);
      this.elementLink = elementLink;
      this.color = color;
      this.slot = slot;
      this.bb = bb;
      this.timeShift = timeShift;
   }

   protected final void firstTick(PonderScene scene) {
      super.firstTick(scene);
      this.element = Objects.requireNonNull((WorldSectionElement)scene.resolve(this.elementLink), "elementLink");
      this.previousOffset = this.element.getAnimatedOffset();
   }

   public void tick(PonderScene scene) {
      super.tick(scene);
      class_243 offset = this.element.getAnimatedOffset();
      class_243 shiftedOffset = this.previousOffset.method_35590(offset, this.timeShift);
      this.previousOffset = offset;
      class_238 offsetBB = this.bb.method_997(shiftedOffset);
      scene.getOutliner().chaseAABB(this.slot, offsetBB).lineWidth(0.0625F).colored(this.color.getColor());
   }
}
