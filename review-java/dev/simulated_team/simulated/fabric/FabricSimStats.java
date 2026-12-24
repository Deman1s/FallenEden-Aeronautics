package dev.simulated_team.simulated.fabric;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.index.SimStats;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_3446;
import net.minecraft.class_3468;
import net.minecraft.class_7923;

public final class FabricSimStats extends SimStats {
   private static final List<SimStats.Stat> PENDING = new ArrayList<>();

   private FabricSimStats() {
   }

   public static void register() {
      new FabricSimStats().init();

      for (SimStats.Stat stat : PENDING) {
         class_2960 id = stat.identifier().get();
         if (!class_7923.field_41183.method_10250(id)) {
            class_2378.method_10230(class_7923.field_41183, id, id);
         }

         class_3468.field_15419.method_14955(id, stat.formatter());
      }

      PENDING.clear();
   }

   @Override
   protected SimStats.Stat makeCustomStat(String key, class_3446 formatter) {
      class_2960 id = Simulated.path(key);
      SimStats.Stat stat = new SimStats.Stat(() -> id, formatter);
      PENDING.add(stat);
      return stat;
   }
}
