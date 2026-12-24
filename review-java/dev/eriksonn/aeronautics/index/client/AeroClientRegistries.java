package dev.eriksonn.aeronautics.index.client;

import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.api.CustomSituationalMusic;
import foundry.veil.platform.registry.RegistrationProvider;
import net.minecraft.class_2378;
import net.minecraft.class_5321;

public class AeroClientRegistries {
   public static RegistrationProvider<CustomSituationalMusic> CUSTOM_SITUATIONAL_MUSIC = registry(AeroClientRegistries.Keys.CUSTOM_SITUATIONAL_MUSIC);

   private static <T> RegistrationProvider<T> registry(class_5321<class_2378<T>> registryKey) {
      return RegistrationProvider.get(registryKey, "aeronautics");
   }

   public static void init() {
   }

   public static class Keys {
      public static final class_5321<class_2378<CustomSituationalMusic>> CUSTOM_SITUATIONAL_MUSIC = key("custom_situational_music");

      private static <T> class_5321<class_2378<T>> key(String name) {
         return class_5321.method_29180(Aeronautics.path(name));
      }
   }
}
