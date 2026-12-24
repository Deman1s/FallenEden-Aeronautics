package dev.simulated_team.simulated.mixin.extendo_grip;

import com.simibubi.create.content.equipment.extendoGrip.ExtendoGripItem;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_1792.class_1793;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ExtendoGripItem.class})
public abstract class ExtendoGripItemMixin extends class_1792 {
   public ExtendoGripItemMixin(class_1793 properties) {
      super(properties);
   }

   public boolean method_7885(class_2680 state, class_1937 level, class_2338 pos, class_1657 player) {
      return !player.method_7337();
   }
}
