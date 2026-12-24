package dev.simulated_team.simulated.mixin.new_ponder;

import net.createmod.ponder.foundation.PonderTooltipHandler;
import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({PonderTooltipHandler.class})
public interface PonderTooltipHandlerAccessor {
   @Accessor("trackingStack")
   static class_1799 getTrackingStack() {
      return null;
   }
}
