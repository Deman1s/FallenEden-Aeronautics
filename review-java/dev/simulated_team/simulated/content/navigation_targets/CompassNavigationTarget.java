package dev.simulated_team.simulated.content.navigation_targets;

import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.content.blocks.nav_table.NavTableBlockEntity;
import dev.simulated_team.simulated.content.blocks.nav_table.navigation_target.NavigationTarget;
import dev.simulated_team.simulated.content.navigation_targets.lodestone_compass_compatability.LodestoneInformation;
import dev.simulated_team.simulated.content.navigation_targets.lodestone_compass_compatability.LodestoneTrackingMap;
import dev.simulated_team.simulated.index.SimDataComponents;
import java.util.UUID;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import org.jetbrains.annotations.Nullable;

public class CompassNavigationTarget implements NavigationTarget {
   @Nullable
   @Override
   public class_243 getTarget(NavTableBlockEntity navBE, class_1799 self) {
      class_1937 level = navBE.method_10997();
      if (self.method_57826(SimDataComponents.LODESTONE_COMPASS_SUBLEVEL_TRACKER)) {
         LodestoneTrackingMap map = LodestoneTrackingMap.getOrLoad(level);
         if (map != null) {
            LodestoneInformation information = map.getInformation((UUID)self.method_57824(SimDataComponents.LODESTONE_COMPASS_SUBLEVEL_TRACKER));
            if (information != null) {
               return JOMLConversion.toMojang(information.projectedPos());
            }
         }
      }

      return level.method_43126().method_46558();
   }
}
