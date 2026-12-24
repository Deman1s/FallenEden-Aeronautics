package dev.eriksonn.aeronautics.events;

import dev.eriksonn.aeronautics.api.levitite_blend_crystallization.LevititeCrystallizerManager;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.map.BalloonMap;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.server.MinecraftServer;

public class AeronauticsCommonEvents {
   public static void onServerTickEnd(class_3218 level) {
      LevititeCrystallizerManager.tick(level);
      BalloonMap.tick(level);
   }

   public static void onBlockModifiedEvent(class_1936 level, class_2338 blockPos, class_2680 oldState, class_2680 newState) {
      ((BalloonMap)BalloonMap.MAP.get(level)).updateNearbyBalloons(blockPos, oldState, newState);
   }

   public static void onSubLevelContainerReady(class_1937 level, SubLevelContainer subLevelContainer) {
      if (subLevelContainer instanceof ServerSubLevelContainer serverContainer) {
         serverContainer.addObserver(new BalloonMap.BalloonSubLevelObserver(level));
      }
   }

   public static void onServerStopped(MinecraftServer server) {
      for (class_3218 level : server.method_3738()) {
         LevititeCrystallizerManager.clearLevel(level);
      }
   }

   public static void physicsTick(SubLevelPhysicsSystem physicsSystem, double timeStep) {
      class_3218 level = physicsSystem.getLevel();
      BalloonMap.physicsTick(level, timeStep);
   }
}
