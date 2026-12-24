package dev.simulated_team.simulated.mixin.sounds;

import dev.simulated_team.simulated.mixin_interface.sounds.SoundExtension;
import java.util.Map;
import net.minecraft.class_1113;
import net.minecraft.class_1140;
import net.minecraft.class_4235.class_4236;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({class_1140.class})
public class SoundEngineMixin implements SoundExtension {
   @Shadow
   @Final
   private Map<class_1113, class_4236> field_18950;

   @Override
   public boolean simulated$isSoundPlaying(class_1113 sound) {
      return this.field_18950.containsKey(sound);
   }
}
