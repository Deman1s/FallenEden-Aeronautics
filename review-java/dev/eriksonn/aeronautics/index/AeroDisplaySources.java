package dev.eriksonn.aeronautics.index;

import com.simibubi.create.api.behaviour.display.DisplaySource;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.content.display_sources.GasDisplaySource;
import falleneden.aero.RegistryBridge;
import java.util.function.Supplier;

public class AeroDisplaySources {
   public static final GasDisplaySource GAS_DISPLAY = simple("gas_display", GasDisplaySource::new);

   private static <T extends DisplaySource> T simple(String name, Supplier<T> supplier) {
      T source = (T)supplier.get();
      RegistryBridge.register(Aeronautics.path(name), source);
      return source;
   }
}
