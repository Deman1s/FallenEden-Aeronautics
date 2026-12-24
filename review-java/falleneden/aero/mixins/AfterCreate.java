package falleneden.aero.mixins;

import dev.simulated_team.simulated.fabric.SimulatedFabric;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   targets = {"com.simibubi.create.Create"},
   remap = false
)
abstract class AfterCreate {
   @Inject(
      method = {"onInitialize()V"},
      at = {@At("RETURN")},
      remap = false,
      require = 1
   )
   private void falleneden$afterCreate(CallbackInfo var1) {
      new SimulatedFabric().onInitialize();
   }
}
