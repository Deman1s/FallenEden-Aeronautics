package dev.simulated_team.simulated.index;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.worldgen.AirshipReadyPreset;
import dev.simulated_team.simulated.content.worldgen.EndSeaPreset;
import dev.simulated_team.simulated.content.worldgen.SimulatedWorldPreset;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import org.jetbrains.annotations.Nullable;

public class SimWorldPresets {
   public static final Map<class_2960, SimulatedWorldPreset> PRESETS = new HashMap<>();
   public static final SimulatedWorldPreset AIRSHIP_READY = create(
      AirshipReadyPreset::new, "airship_ready", class_2561.method_43471("generator.simulated.airship_ready.info")
   );
   public static final SimulatedWorldPreset END_SEA = create(EndSeaPreset::new, "end_sea", null);

   private static <T extends SimulatedWorldPreset> T create(BiFunction<class_2960, class_2561, T> constructor, String name, @Nullable class_2561 description) {
      class_2960 id = Simulated.path(name);
      T preset = (T)constructor.apply(id, description);
      PRESETS.put(id, preset);
      return preset;
   }
}
