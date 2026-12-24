package dev.simulated_team.simulated.mixin.player;

import dev.simulated_team.simulated.content.entities.launched_plunger.LaunchedPlungerEntity;
import dev.simulated_team.simulated.mixin_interface.PlayerLaunchedPlungerExtension;
import dev.simulated_team.simulated.mixin_interface.PlayerTypewriterExtension;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({class_1657.class})
public class PlayerMixin implements PlayerTypewriterExtension, PlayerLaunchedPlungerExtension {
   @Unique
   class_2338 simulated$currentTypeWriter = null;
   @Unique
   LaunchedPlungerEntity simulated$launchedPlunger = null;

   @Override
   public class_2338 simulated$getCurrentTypewriter() {
      return this.simulated$currentTypeWriter;
   }

   @Override
   public void simulated$setCurrentTypewriter(class_2338 pos) {
      this.simulated$currentTypeWriter = pos;
   }

   @Override
   public void simulated$setLaunchedPlunger(LaunchedPlungerEntity plunger) {
      this.simulated$launchedPlunger = plunger;
   }

   @Override
   public LaunchedPlungerEntity simulated$getLaunchedPlunger() {
      return this.simulated$launchedPlunger;
   }
}
