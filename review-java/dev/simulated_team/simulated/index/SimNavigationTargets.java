package dev.simulated_team.simulated.index;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.navigation_targets.CompassNavigationTarget;
import dev.simulated_team.simulated.content.navigation_targets.MagnetNavigationTarget;
import dev.simulated_team.simulated.content.navigation_targets.MapNavigationTarget;
import dev.simulated_team.simulated.content.navigation_targets.RecoveryCompassNavigationTarget;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import net.minecraft.class_1802;

public class SimNavigationTargets {
   private static final SimulatedRegistrate REGISTRATE = Simulated.getRegistrate();
   public static final CompassNavigationTarget COMPASS = REGISTRATE.navTarget("compass", CompassNavigationTarget::new, class_1802.field_8251);
   public static final RecoveryCompassNavigationTarget RECOVERY_COMPASS = REGISTRATE.navTarget(
      "recovery_compass", RecoveryCompassNavigationTarget::new, class_1802.field_38747
   );
   public static final MapNavigationTarget MAP = REGISTRATE.navTarget("map", MapNavigationTarget::new, class_1802.field_8204);
   public static final MagnetNavigationTarget MAGNET = REGISTRATE.navTarget("magnet", MagnetNavigationTarget::new, SimBlocks.REDSTONE_MAGNET);

   public static void register() {
   }
}
