package dev.simulated_team.simulated.util.hold_interaction;

import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;

@FunctionalInterface
public interface ClientHoldStarter {
   void start(class_1937 var1, class_1657 var2, class_2338 var3);

   default boolean isActive() {
      return false;
   }

   default boolean isBlockActive(class_2338 pos) {
      return false;
   }

   default boolean isMovingSubLevel() {
      return false;
   }

   default void setInteractionCountdown(int ticks) {
   }
}
