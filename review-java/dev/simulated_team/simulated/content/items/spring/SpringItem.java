package dev.simulated_team.simulated.content.items.spring;

import dev.simulated_team.simulated.index.SimClickInteractions;
import net.minecraft.class_1269;
import net.minecraft.class_1792;
import net.minecraft.class_1838;
import net.minecraft.class_1792.class_1793;

public class SpringItem extends class_1792 {
   public SpringItem(class_1793 pProperties) {
      super(pProperties);
   }

   public class_1269 method_7884(class_1838 context) {
      return context.method_8036().method_7340() && SimClickInteractions.SPRING_INTERACTION.tryStartPlacement(context)
         ? class_1269.field_5812
         : super.method_7884(context);
   }
}
