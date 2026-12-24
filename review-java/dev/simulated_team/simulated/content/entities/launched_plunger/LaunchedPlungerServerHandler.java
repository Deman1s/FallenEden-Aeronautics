package dev.simulated_team.simulated.content.entities.launched_plunger;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.createmod.catnip.data.WorldAttached;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_3218;

public class LaunchedPlungerServerHandler {
   private static final WorldAttached<Collection<LaunchedPlungerEntity>> LEVEL_PLUNGERS = new WorldAttached(x -> new ObjectOpenHashSet());

   public static void addLaunchedPlunger(class_1937 level, LaunchedPlungerEntity toAdd) {
      ((Collection)LEVEL_PLUNGERS.get(level)).add(toAdd);
   }

   public static void removeLaunchedPlunger(class_1937 level, LaunchedPlungerEntity toRemove) {
      Collection<LaunchedPlungerEntity> launchedPlungers = (Collection<LaunchedPlungerEntity>)LEVEL_PLUNGERS.get(level);
      launchedPlungers.remove(toRemove);
   }

   public static void removePlayerPlungers(class_1657 player) {
      List<LaunchedPlungerEntity> plungersForRemoval = new ArrayList<>();

      for (LaunchedPlungerEntity launchedPlungerEntity : (Collection)LEVEL_PLUNGERS.get(player.method_37908())) {
         if (launchedPlungerEntity.method_24921() == player) {
            plungersForRemoval.add(launchedPlungerEntity);
         }
      }

      for (LaunchedPlungerEntity launchedPlungerEntityx : plungersForRemoval) {
         launchedPlungerEntityx.method_31472();
         LaunchedPlungerEntity other = launchedPlungerEntityx.getOther();
         if (other != null) {
            other.method_31472();
         }
      }
   }

   public static void physicsTickAllPlungers(SubLevelPhysicsSystem physicsSystem, double timeStep) {
      class_3218 level = physicsSystem.getLevel();

      for (LaunchedPlungerEntity launchedPlunger : (Collection)LEVEL_PLUNGERS.get(level)) {
         ServerSubLevel sublevel = (ServerSubLevel)Sable.HELPER.getContaining(launchedPlunger);
         if (sublevel != null) {
            launchedPlunger.physicsTick(sublevel, physicsSystem.getPhysicsHandle(sublevel), timeStep);
         }
      }
   }
}
