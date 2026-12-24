package dev.simulated_team.simulated.ponder.instructions;

import dev.simulated_team.simulated.content.blocks.nav_table.NavTableBlockEntity;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.level.PonderLevel;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.TickingInstruction;
import net.minecraft.class_2338;

public class NavTableRotationInstruction extends TickingInstruction {
   protected final class_2338 location;
   protected final int ticks;
   protected final int angle;
   protected float initialAngle;
   protected int progress;
   protected WorldSectionElement element;

   public NavTableRotationInstruction(class_2338 location, int angle, int ticks) {
      super(false, ticks);
      this.location = location;
      this.angle = angle;
      this.ticks = ticks;
   }

   protected void firstTick(PonderScene scene) {
      super.firstTick(scene);
      this.progress = 0;
      if (scene.getWorld().method_8321(this.location) instanceof NavTableBlockEntity nbe) {
         this.initialAngle = nbe.lerpedAngleDegrees.getValue();
      }
   }

   public void tick(PonderScene scene) {
      super.tick(scene);
      this.progress++;
      float lerpedValue = (float)this.progress / this.ticks;
      PonderLevel level = scene.getWorld();
      if (level.method_8321(this.location) instanceof NavTableBlockEntity nbe) {
         nbe.forceCurrentAngle(this.initialAngle + this.angle * lerpedValue);
      }
   }
}
