package dev.simulated_team.simulated.util.hold_interaction;

import dev.simulated_team.simulated.util.SimDistUtil;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_746;
import org.jetbrains.annotations.Nullable;

public class HoldInteractionManager {
   @Nullable
   private static BlockHoldInteraction active = null;
   private static int crouchBlockTicks = 0;

   public static boolean isActive() {
      return active != null;
   }

   public static boolean isActive(BlockHoldInteraction blockHoldInteraction) {
      return blockHoldInteraction == active;
   }

   public static void start(BlockHoldInteraction blockHoldInteraction) {
      if (active != null) {
         active.stop();
      }

      active = blockHoldInteraction;
      active.start();
   }

   public static void stop() {
      if (active != null) {
         active.stop();
         active = null;
      }
   }

   public static void tick(class_1937 level, class_746 player) {
      if (crouchBlockTicks > 0) {
         if (!unblockedShift()) {
            crouchBlockTicks = 0;
         }

         crouchBlockTicks--;
      }

      if (active != null && level != null) {
         crouchBlockTicks = active.getCrouchBlockingTicks();
         if (active.activeTick(level, player)) {
            active.stop();
            active = null;
         }
      }
   }

   public static void renderOverlay(class_332 graphics, int width, int height) {
      if (active != null) {
         active.renderOverlay(graphics, width, height, class_310.method_1551().field_1690.field_1842);
      }
   }

   public static boolean canCrouch() {
      return crouchBlockTicks <= 0;
   }

   public static boolean unblockedShift() {
      return ((class_746)SimDistUtil.getClientPlayer()).field_3913.field_3903;
   }
}
