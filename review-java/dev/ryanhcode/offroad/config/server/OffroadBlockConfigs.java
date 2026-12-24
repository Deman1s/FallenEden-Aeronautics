package dev.ryanhcode.offroad.config.server;

import net.createmod.catnip.config.ConfigBase;
import net.createmod.catnip.config.ConfigBase.ConfigBool;
import net.createmod.catnip.config.ConfigBase.ConfigFloat;
import net.createmod.catnip.config.ConfigBase.ConfigInt;

public class OffroadBlockConfigs extends ConfigBase {
   public final ConfigFloat boreheadBearingSearchRadius = this.f(
      1.5F, 0.0F, 10.0F, "borehead_bearing_search_radius", new String[]{"The block gathering search radius of the borehead bearing"}
   );
   public final ConfigInt boreheadBearingStallRecoveryTicks = this.i(
      10, 0, "borehead_bearing_stall_recovery_ticks", new String[]{"The amount of ticks it takes for the borehead bearing to recover from an item stall"}
   );
   public final ConfigBool boreheadBearingStallingEnabled = this.b(
      true,
      "borehead_bearing_stalling_enabled",
      new String[]{"Whether the borehead bearing should stall when it doesn't have enough room to accept a mined block"}
   );
   public final ConfigFloat boreheadBearingRotationDivisor = this.f(
      4.0F,
      1.0F,
      "borehead_bearing_rotation_divisor",
      new String[]{"The divisor used to determine the max speed of the attached borehead contraption contraption"}
   );

   public String getName() {
      return "blocks";
   }
}
