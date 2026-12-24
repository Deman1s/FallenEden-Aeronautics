package dev.simulated_team.simulated.content.navigation_targets;

import dev.simulated_team.simulated.content.blocks.nav_table.NavTableBlockEntity;
import dev.simulated_team.simulated.content.blocks.nav_table.navigation_target.NavigationTarget;
import net.minecraft.class_1799;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import org.jetbrains.annotations.Nullable;

public class MagnetNavigationTarget implements NavigationTarget {
   @Nullable
   @Override
   public class_243 getTarget(NavTableBlockEntity navBE, class_1799 self) {
      class_2382 normal = class_2350.field_11043.method_10163().method_35862(10);
      return navBE.getProjectedSelfPos().method_1031(normal.method_10263(), normal.method_10264(), normal.method_10260());
   }
}
