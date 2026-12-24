package dev.simulated_team.simulated.mixin.sounds;

import dev.simulated_team.simulated.mixin_interface.sounds.SoundExtension;
import net.minecraft.class_1113;
import net.minecraft.class_1140;
import net.minecraft.class_1144;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({class_1144.class})
public class SoundManagerMixin implements SoundExtension {
   @Shadow
   @Final
   private class_1140 field_5590;

   @Override
   public boolean simulated$isSoundPlaying(class_1113 sound) {
      return ((SoundExtension)this.field_5590).simulated$isSoundPlaying(sound);
   }
}
