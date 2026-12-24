package dev.simulated_team.simulated.ponder.instructions;

import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import dev.simulated_team.simulated.ponder.elements.rope.RopeStrandElement;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.foundation.element.ElementLinkImpl;
import net.createmod.ponder.foundation.instruction.FadeOutOfSceneInstruction;
import net.minecraft.class_2350;

public class RemoveRopeStrandInstruction extends FadeOutOfSceneInstruction<RopeStrandElement> {
   public RemoveRopeStrandInstruction(int fadeInTicks, class_2350 fadeInFrom, RopeStrandElement element, CreateSceneBuilder scene) {
      super(fadeInTicks, fadeInFrom, createLink(element, scene));
   }

   public RemoveRopeStrandInstruction(RopeStrandElement element, CreateSceneBuilder scene) {
      super(0, class_2350.field_11033, createLink(element, scene));
   }

   private static ElementLink<RopeStrandElement> createLink(RopeStrandElement element, CreateSceneBuilder scene) {
      ElementLink<RopeStrandElement> link = new ElementLinkImpl(RopeStrandElement.class);
      scene.addInstruction(ponderScene -> ponderScene.linkElement(element, link));
      return link;
   }
}
