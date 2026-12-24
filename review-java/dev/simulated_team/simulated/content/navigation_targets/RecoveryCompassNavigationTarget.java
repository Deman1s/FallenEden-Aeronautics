package dev.simulated_team.simulated.content.navigation_targets;

import dev.simulated_team.simulated.content.blocks.nav_table.NavTableBlockEntity;
import dev.simulated_team.simulated.content.blocks.nav_table.navigation_target.NavigationTarget;
import dev.simulated_team.simulated.index.SimDataComponents;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_4208;
import net.minecraft.class_5321;
import net.minecraft.class_9323;
import net.minecraft.class_9323.class_9324;
import org.jetbrains.annotations.Nullable;

public class RecoveryCompassNavigationTarget implements NavigationTarget {
   @Nullable
   @Override
   public class_243 getTarget(NavTableBlockEntity navBE, class_1799 self) {
      UUID lastPlayer = (UUID)self.method_57824(SimDataComponents.COMPASS_PLACER_UUID);
      if (lastPlayer != null) {
         class_1657 player = navBE.method_10997().method_18470(lastPlayer);
         class_4208 lastDeathLocation;
         if (player != null) {
            Optional<class_4208> lastDeathLocationOptional = player.method_43122();
            if (lastDeathLocationOptional.isEmpty()) {
               self.method_57381(SimDataComponents.LAST_PLAYER_DEATH_LOCATION);
               return null;
            }

            lastDeathLocation = lastDeathLocationOptional.get();
            self.method_57379(SimDataComponents.LAST_PLAYER_DEATH_LOCATION, lastDeathLocation);
         } else {
            lastDeathLocation = (class_4208)self.method_57824(SimDataComponents.LAST_PLAYER_DEATH_LOCATION);
         }

         if (lastDeathLocation == null) {
            return null;
         } else {
            class_5321<class_1937> dimension = navBE.method_10997().method_27983();
            return !lastDeathLocation.comp_2207().equals(dimension) ? null : lastDeathLocation.comp_2208().method_46558();
         }
      } else {
         return null;
      }
   }

   @Override
   public void onInsert(class_1799 itemStack, NavTableBlockEntity be, @Nullable class_1657 player) {
      if (player != null) {
         class_9324 builder = class_9323.method_57827().method_57840(SimDataComponents.COMPASS_PLACER_UUID, player.method_5667());
         player.method_43122().ifPresent(globalPos -> builder.method_57840(SimDataComponents.LAST_PLAYER_DEATH_LOCATION, globalPos));
         itemStack.method_57365(builder.method_57838());
      }
   }

   @Override
   public void onExtract(class_1799 itemStack, NavTableBlockEntity be, @Nullable class_1657 player) {
      itemStack.method_57381(SimDataComponents.COMPASS_PLACER_UUID);
      itemStack.method_57381(SimDataComponents.LAST_PLAYER_DEATH_LOCATION);
   }
}
