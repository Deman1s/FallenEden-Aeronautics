package dev.simulated_team.simulated.ponder.instructions;

import dev.simulated_team.simulated.ponder.elements.rope.RopeStrandElement;
import net.createmod.ponder.foundation.instruction.FadeIntoSceneInstruction;
import net.minecraft.class_2350;

public class CreateRopeStrandInstruction extends FadeIntoSceneInstruction<RopeStrandElement> {
   public CreateRopeStrandInstruction(int fadeInTicks, class_2350 fadeInFrom, RopeStrandElement element) {
      super(fadeInTicks, fadeInFrom, element);
   }

   public CreateRopeStrandInstruction(RopeStrandElement element) {
      super(0, class_2350.field_11033, element);
   }

   protected Class<RopeStrandElement> getElementClass() {
      return RopeStrandElement.class;
   }
}
