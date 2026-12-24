package dev.eriksonn.aeronautics.registry;

import com.tterrag.registrate.util.entry.RegistryEntry;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import dev.eriksonn.aeronautics.content.blocks.hot_air.lifting_gas.LiftingGasType;
import dev.eriksonn.aeronautics.index.AeroRegistries;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import net.minecraft.class_2960;

public class AeroRegistrate extends SimulatedRegistrate {
   public AeroRegistrate(class_2960 initialSection, String modId) {
      super(initialSection, modId);
   }

   public <T extends LiftingGasType> RegistryEntry<T> liftingGasType(String name, NonNullSupplier<T> type) {
      return this.simple(this, name, AeroRegistries.Keys.LIFTING_GAS_TYPE, type).register();
   }
}
