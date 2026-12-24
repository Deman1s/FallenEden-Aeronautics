package dev.ryanhcode.offroad.content.items.tire;

import dev.simulated_team.simulated.util.SimColors;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1838;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_1792.class_1793;
import org.jetbrains.annotations.NotNull;

public class TireItem extends class_1792 {
   public TireItem(class_1793 properties) {
      super(properties);
   }

   public class_1269 method_7884(@NotNull class_1838 context) {
      class_1657 player = context.method_8036();
      if (player != null && player.method_37908().field_9236) {
         player.method_7353(
            class_2561.method_43471("item.offroad.tire.placement_error").method_10862(class_2583.field_24360.method_36139(SimColors.NUH_UH_RED)), true
         );
      }

      return super.method_7884(context);
   }
}
