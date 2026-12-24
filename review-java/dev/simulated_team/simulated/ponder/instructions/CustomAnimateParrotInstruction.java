package dev.simulated_team.simulated.ponder.instructions;

import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.ParrotElement;
import net.minecraft.class_243;

public class CustomAnimateParrotInstruction extends CustomAnimateElementInstruction<ParrotElement> {
   protected CustomAnimateParrotInstruction(
      ElementLink<ParrotElement> link,
      class_243 totalDelta,
      int ticks,
      BiConsumer<ParrotElement, class_243> setter,
      Function<ParrotElement, class_243> getter,
      FloatUnaryOperator positionFunc
   ) {
      super(link, totalDelta, ticks, setter, getter, positionFunc);
   }

   public static CustomAnimateParrotInstruction move(ElementLink<ParrotElement> link, class_243 offset, int ticks, FloatUnaryOperator positionFunc) {
      return new CustomAnimateParrotInstruction(
         link, offset, ticks, (wse, v) -> wse.setPositionOffset(v, ticks == 0), ParrotElement::getPositionOffset, positionFunc
      );
   }
}
