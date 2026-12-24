package dev.simulated_team.simulated.index;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.client.BlockPropertiesTooltip;
import dev.simulated_team.simulated.content.blocks.nav_table.navigation_target.NavigationTarget;
import foundry.veil.platform.registry.RegistrationProvider;
import net.minecraft.class_2378;
import net.minecraft.class_5321;

public class SimRegistries {
   public static final class_2378<NavigationTarget> NAVIGATION_TARGET = registry(SimRegistries.Keys.NAVIGATION_TARGET);
   public static final class_2378<BlockPropertiesTooltip.Entry> PROPERTY_TOOLTIP = registry(SimRegistries.Keys.PROPERTY_TOOLTIP);

   private static <T> class_2378<T> registry(class_5321<class_2378<T>> registryKey) {
      RegistrationProvider<T> provider = RegistrationProvider.get(registryKey, "simulated");
      return provider.asVanillaRegistry();
   }

   public static void register() {
   }

   public static class Keys {
      public static final class_5321<class_2378<NavigationTarget>> NAVIGATION_TARGET = key("navigation_target");
      public static final class_5321<class_2378<BlockPropertiesTooltip.Entry>> PROPERTY_TOOLTIP = key("property_tooltip");

      private static <T> class_5321<class_2378<T>> key(String name) {
         return class_5321.method_29180(Simulated.path(name));
      }
   }
}
