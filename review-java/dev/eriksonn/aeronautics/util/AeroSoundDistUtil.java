package dev.eriksonn.aeronautics.util;

import dev.eriksonn.aeronautics.content.blocks.hot_air.sound.BalloonBurnerSoundInstance;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.propeller_bearing.PropellerBearingBlockEntity;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.sound.PropellerBearingSoundHolder;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.sound.PropellerBearingSoundInstance;
import dev.simulated_team.simulated.mixin_interface.sounds.SoundExtension;
import net.minecraft.class_1144;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_638;
import org.jetbrains.annotations.Nullable;

public class AeroSoundDistUtil {
   @Nullable
   public static Object tickPropellerSounds(PropellerBearingBlockEntity be, @Nullable Object soundInstance) {
      class_1144 soundManager = class_310.method_1551().method_1483();
      boolean needsNewSounds = false;
      if (soundInstance instanceof PropellerBearingSoundHolder(PropellerBearingSoundInstance var7, PropellerBearingSoundInstance var15)) {
         PropellerBearingSoundInstance var12 = var15;
         if (var7.method_4793() || var12.method_4793()) {
            soundManager.method_4870(var7);
            soundManager.method_4870(var12);
            needsNewSounds = true;
         }
      }

      if (soundInstance == null) {
         needsNewSounds = true;
      }

      if (needsNewSounds) {
         PropellerBearingSoundInstance smallSound = new PropellerBearingSoundInstance(be, false);
         PropellerBearingSoundInstance largeSound = new PropellerBearingSoundInstance(be, true);
         soundManager.method_22140(smallSound);
         soundManager.method_22140(largeSound);
         soundInstance = new PropellerBearingSoundHolder(smallSound, largeSound);
      }

      return soundInstance;
   }

   public static void tickGlobalBurnerSound() {
      class_310 minecraft = class_310.method_1551();
      class_638 level = minecraft.field_1687;
      class_1144 soundManager = minecraft.method_1483();
      if (level != null && !minecraft.method_1493()) {
         if (BalloonBurnerSoundInstance.GLOBAL_HOT_AIR_BURNER_SOUND.method_26273()
            && !SoundExtension.isSoundPlaying(BalloonBurnerSoundInstance.GLOBAL_HOT_AIR_BURNER_SOUND)) {
            soundManager.method_22140(BalloonBurnerSoundInstance.GLOBAL_HOT_AIR_BURNER_SOUND);
         }

         if (BalloonBurnerSoundInstance.GLOBAL_STEAM_VENT_AIR_BURNER_SOUND.method_26273()
            && !SoundExtension.isSoundPlaying(BalloonBurnerSoundInstance.GLOBAL_STEAM_VENT_AIR_BURNER_SOUND)) {
            soundManager.method_22140(BalloonBurnerSoundInstance.GLOBAL_STEAM_VENT_AIR_BURNER_SOUND);
         }
      }
   }

   public static void addPosHotAirBurnerSound(class_2338 pos) {
      BalloonBurnerSoundInstance.GLOBAL_HOT_AIR_BURNER_SOUND.addPos(pos);
   }

   public static void removePosHotAirBurnerSound(class_2338 pos) {
      BalloonBurnerSoundInstance.GLOBAL_HOT_AIR_BURNER_SOUND.removePos(pos);
   }

   public static void addPosSteamVentSound(class_2338 pos) {
      BalloonBurnerSoundInstance.GLOBAL_STEAM_VENT_AIR_BURNER_SOUND.addPos(pos);
   }

   public static void removePosSteamVentSound(class_2338 pos) {
      BalloonBurnerSoundInstance.GLOBAL_STEAM_VENT_AIR_BURNER_SOUND.removePos(pos);
   }
}
