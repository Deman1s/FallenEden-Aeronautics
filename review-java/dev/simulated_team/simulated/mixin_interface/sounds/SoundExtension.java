package dev.simulated_team.simulated.mixin_interface.sounds;

import net.minecraft.class_1113;
import net.minecraft.class_310;

public interface SoundExtension {
   boolean simulated$isSoundPlaying(class_1113 var1);

   static boolean isSoundPlaying(class_1113 sound) {
      return ((SoundExtension)class_310.method_1551().method_1483()).simulated$isSoundPlaying(sound);
   }
}
