package dev.eriksonn.aeronautics.events;

import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.map.BalloonMap;
import dev.eriksonn.aeronautics.content.blocks.levitite.LevititeShaderManager;
import dev.eriksonn.aeronautics.util.AeroSoundDistUtil;
import net.minecraft.class_310;
import net.minecraft.class_638;

public class AeronauticsClientEvents {
   public static void clientLevelTick(boolean post) {
      if (post) {
         class_638 level = class_310.method_1551().field_1687;
         AeroSoundDistUtil.tickGlobalBurnerSound();
         LevititeShaderManager.tick();
         if (level != null) {
            BalloonMap.tick(level);
         }
      }
   }
}
