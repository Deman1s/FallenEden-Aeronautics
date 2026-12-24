package dev.simulated_team.simulated.content.physics_staff;

import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_1792.class_1793;

public class PhysicsStaffItem extends class_1792 {
   public static float RANGE = 128.0F;

   public PhysicsStaffItem(class_1793 properties) {
      super(properties);
   }

   public static boolean isHolding(class_1657 player) {
      return player.method_6047().method_7909() instanceof PhysicsStaffItem || player.method_6079().method_7909() instanceof PhysicsStaffItem;
   }

   public boolean method_7885(class_2680 state, class_1937 world, class_2338 pos, class_1657 player) {
      return false;
   }
}
