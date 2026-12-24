package dev.eriksonn.aeronautics.index;

import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.api.levitite_blend_crystallization.CrystalPropagationContext;
import dev.eriksonn.aeronautics.content.blocks.hot_air.lifting_gas.LiftingGasType;
import foundry.veil.platform.registry.RegistrationProvider;
import net.minecraft.class_2378;
import net.minecraft.class_5321;

public class AeroRegistries {
   public static final RegistrationProvider<LiftingGasType> LIFTING_GAS_TYPE = registry(AeroRegistries.Keys.LIFTING_GAS_TYPE);
   public static final RegistrationProvider<CrystalPropagationContext> LEVITITE_CRYSTAL_PROPAGATION_CONTEXT = registry(
      AeroRegistries.Keys.LEVITITE_CRYSTAL_PROPAGATION_CONTEXT
   );

   private static <T> RegistrationProvider<T> registry(class_5321<class_2378<T>> registryKey) {
      return RegistrationProvider.get(registryKey, "aeronautics");
   }

   public static void init() {
   }

   public static class Keys {
      public static final class_5321<class_2378<LiftingGasType>> LIFTING_GAS_TYPE = key("lifting_gas_type");
      public static final class_5321<class_2378<CrystalPropagationContext>> LEVITITE_CRYSTAL_PROPAGATION_CONTEXT = key("levitite_crystal_propagation_context");

      private static <T> class_5321<class_2378<T>> key(String name) {
         return class_5321.method_29180(Aeronautics.path(name));
      }
   }
}
