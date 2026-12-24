package dev.simulated_team.simulated.util.click_interactions;

import net.minecraft.class_1937;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_746;
import org.jetbrains.annotations.NotNull;

public interface InteractCallback {
   @NotNull
   static InteractCallback.Result filterInteract(
      InteractCallback clickInteraction, InteractCallback.Input input, int modifiers, int action, InteractCallback.KeyMappings associatedMappings
   ) {
      if (input.matches(associatedMappings.attack)) {
         return clickInteraction.onAttack(modifiers, action, associatedMappings.attack);
      } else if (input.matches(associatedMappings.middle)) {
         return clickInteraction.onPick(modifiers, action, associatedMappings.middle);
      } else {
         return input.matches(associatedMappings.use) ? clickInteraction.onUse(modifiers, action, associatedMappings.use) : InteractCallback.Result.empty();
      }
   }

   default InteractCallback.Result onPick(int modifiers, int action, class_304 middleKey) {
      return InteractCallback.Result.empty();
   }

   default InteractCallback.Result onAttack(int modifiers, int action, class_304 leftKey) {
      return InteractCallback.Result.empty();
   }

   default InteractCallback.Result onUse(int modifiers, int action, class_304 rightKey) {
      return InteractCallback.Result.empty();
   }

   default InteractCallback.Result onScroll(double deltaX, double deltaY) {
      return InteractCallback.Result.empty();
   }

   default InteractCallback.Result onMouseMove(double yaw, double pitch) {
      return InteractCallback.Result.empty();
   }

   default void clientTick(class_1937 level, class_746 player) {
   }

   public record Input(boolean mouse, int key, int scanCode) {
      public static InteractCallback.Input mouse(int key) {
         return new InteractCallback.Input(true, key, -1);
      }

      public static InteractCallback.Input key(int key, int scanCode) {
         return new InteractCallback.Input(false, key, scanCode);
      }

      public boolean matches(class_304 mapping) {
         return this.mouse ? mapping.method_1433(this.key) : mapping.method_1417(this.key, this.scanCode);
      }
   }

   public record KeyMappings(class_304 use, class_304 attack, class_304 middle) {
      private static final InteractCallback.KeyMappings MAPPINGS = populateMappings();

      public static InteractCallback.KeyMappings getMappings() {
         return MAPPINGS;
      }

      private static InteractCallback.KeyMappings populateMappings() {
         class_315 options = class_310.method_1551().field_1690;
         return new InteractCallback.KeyMappings(options.field_1904, options.field_1886, options.field_1871);
      }
   }

   public record Result(boolean cancelled) {
      private static final InteractCallback.Result EMPTY = new InteractCallback.Result(false);

      public static InteractCallback.Result empty() {
         return EMPTY;
      }

      @Override
      public boolean equals(Object obj) {
         if (obj.getClass() != this.getClass()) {
            return false;
         } else {
            InteractCallback.Result otherEvent = (InteractCallback.Result)obj;
            return otherEvent.cancelled == this.cancelled;
         }
      }
   }
}
