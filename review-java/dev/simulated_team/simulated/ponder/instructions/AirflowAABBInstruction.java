package dev.simulated_team.simulated.ponder.instructions;

import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.TickingInstruction;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;

public class AirflowAABBInstruction extends TickingInstruction {
   protected class_238 bb;
   protected PonderPalette color;
   protected int hash;
   protected class_2350 direction;
   protected float speed;
   protected float spacing;
   protected boolean easeIn;
   protected boolean easeOut;

   public AirflowAABBInstruction(PonderPalette color, class_238 bb, int ticks, class_2350 direction, float speed, float spacing) {
      this(color, bb, ticks, direction, speed, spacing, true, false);
   }

   public AirflowAABBInstruction(
      PonderPalette color, class_238 bb, int ticks, class_2350 direction, float speed, float spacing, boolean easeIn, boolean easeOut
   ) {
      super(false, ticks);
      this.bb = bb;
      this.color = color;
      this.speed = speed / 20.0F;
      this.spacing = spacing;
      this.direction = direction;
      this.easeIn = easeIn;
      this.easeOut = easeOut;
   }

   protected final void firstTick(PonderScene scene) {
      super.firstTick(scene);
      this.hash = scene.getWorld().field_9229.method_43054();
   }

   public void tick(PonderScene scene) {
      super.tick(scene);
      int age = this.totalTicks - this.remainingTicks;
      float offset = this.speed * age;
      float totalOffset = this.totalTicks * this.speed;
      double length = class_243.method_24954(this.direction.method_10163())
         .method_1026(new class_243(this.bb.method_17939(), this.bb.method_17940(), this.bb.method_17941()));
      length = Math.abs(length);
      class_238 commonBB = this.bb
         .method_1002(this.direction.method_10148() * length, this.direction.method_10164() * length, this.direction.method_10165() * length);
      int startIndex = (int)Math.ceil((this.easeIn ? Math.max(offset - length, 0.0) : offset - length) / this.spacing);
      int endIndex = (int)Math.floor((this.easeOut ? Math.min((double)offset, totalOffset - length) : offset) / this.spacing);

      for (int i = startIndex; i <= endIndex; i++) {
         double position = offset - i * this.spacing;
         class_238 currentBB = commonBB.method_997(class_243.method_24954(this.direction.method_10163()).method_1021(position));
         scene.getOutliner().chaseAABB(this.hash + i, currentBB).lineWidth(0.03125F).colored(this.color.getColor());
      }
   }
}
