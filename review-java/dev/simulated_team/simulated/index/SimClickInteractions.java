package dev.simulated_team.simulated.index;

import dev.simulated_team.simulated.content.blocks.handle.HandleBlockEntity;
import dev.simulated_team.simulated.content.blocks.handle.ServerHandleHoldingHandler;
import dev.simulated_team.simulated.content.blocks.steering_wheel.SteeringWheelBlockEntity;
import dev.simulated_team.simulated.util.hold_interaction.ClientHoldStarter;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.class_1657;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_5134;

public class SimClickInteractions {
   public static final Set<Object> CLICK_INTERACTION_ENTRIES = new ObjectOpenHashSet();
   public static final SimClickInteractions.HandleHandler HANDLE_HANDLER = new SimClickInteractions.HandleHandler();
   public static final SimClickInteractions.PhysicsAssemblerHandler PHYSICS_ASSEMBLER_MANAGER = new SimClickInteractions.PhysicsAssemblerHandler();
   public static final SimClickInteractions.SteeringWheelHandler STEERING_WHEEL_MANAGER = new SimClickInteractions.SteeringWheelHandler();
   public static final SimClickInteractions.ThrottleLeverHandler THROTTLE_LEVER_MANAGER = new SimClickInteractions.ThrottleLeverHandler();
   public static final SimClickInteractions.SpringHandler SPRING_INTERACTION = new SimClickInteractions.SpringHandler();

   protected SimClickInteractions() {
   }

   public static <T> T register(T interaction) {
      CLICK_INTERACTION_ENTRIES.add(interaction);
      return interaction;
   }

   public static final class HandleHandler {
      private ClientHoldStarter clientHandler;

      public void setClientHandler(ClientHoldStarter clientHandler) {
         this.clientHandler = clientHandler;
      }

      public void startHold(class_1937 level, class_1657 player, class_2338 pos) {
         if (this.clientHandler != null) {
            this.clientHandler.start(level, player, pos);
         } else {
            if (!level.field_9236 && level.method_8321(pos) instanceof HandleBlockEntity handle) {
               float range = (float)Math.min(5.0, player.method_45325(class_5134.field_47758));
               ServerHandleHoldingHandler.startHolding(player);
               handle.startGrabbingServer(player.method_5667(), range);
            }
         }
      }

      public boolean isActive() {
         return this.clientHandler != null && this.clientHandler.isActive();
      }

      public boolean isMovingSubLevel() {
         return this.clientHandler != null && this.clientHandler.isMovingSubLevel();
      }

      public void setActuallyUsedBlockCountdown(int ticks) {
         if (this.clientHandler != null) {
            this.clientHandler.setInteractionCountdown(ticks);
         }
      }

      public boolean isBlockActive(class_2338 pos) {
         return this.clientHandler != null && this.clientHandler.isBlockActive(pos);
      }
   }

   public static final class PhysicsAssemblerHandler {
      private ClientHoldStarter clientStarter;

      public void setClientStarter(ClientHoldStarter clientStarter) {
         this.clientStarter = clientStarter;
      }

      public void startHold(class_1937 level, class_1657 player, class_2338 pos) {
         if (level.field_9236 && this.clientStarter != null) {
            this.clientStarter.start(level, player, pos);
         }
      }
   }

   public static final class SpringHandler {
      private Predicate<class_1838> clientHandler;

      public void setClientHandler(Predicate<class_1838> clientHandler) {
         this.clientHandler = clientHandler;
      }

      public boolean tryStartPlacement(class_1838 context) {
         return this.clientHandler != null && this.clientHandler.test(context);
      }
   }

   public static final class SteeringWheelHandler {
      private ClientHoldStarter clientHandler;

      public void setClientHandler(ClientHoldStarter clientHandler) {
         this.clientHandler = clientHandler;
      }

      public void startHold(class_1937 level, class_1657 player, class_2338 pos) {
         if (this.clientHandler != null) {
            this.clientHandler.start(level, player, pos);
         } else {
            if (!level.field_9236 && level.method_8321(pos) instanceof SteeringWheelBlockEntity wheel) {
               wheel.startHolding();
               SimStats.INTERACT_WITH_STEERING_WHEEL.awardTo(player);
            }
         }
      }

      public boolean isBlockActive(class_2338 pos) {
         return this.clientHandler != null && this.clientHandler.isBlockActive(pos);
      }

      public boolean isActive() {
         return this.clientHandler != null && this.clientHandler.isActive();
      }
   }

   public static final class ThrottleLeverHandler {
      private ClientHoldStarter clientHandler;

      public void setClientHandler(ClientHoldStarter clientHandler) {
         this.clientHandler = clientHandler;
      }

      public boolean isActive() {
         return this.clientHandler != null && this.clientHandler.isActive();
      }

      public void startHold(class_1937 level, class_1657 player, class_2338 pos) {
         if (this.clientHandler != null) {
            this.clientHandler.start(level, player, pos);
         }
      }

      public boolean isBlockActive(class_2338 pos) {
         return this.clientHandler != null && this.clientHandler.isBlockActive(pos);
      }
   }
}
