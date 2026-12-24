package dev.simulated_team.simulated.content.blocks.redstone_magnet;

import dev.simulated_team.simulated.util.SimMovementContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_4076;
import org.jetbrains.annotations.Nullable;

public class MagnetMap<T extends class_2586 & SimMagnet> {
   public final Map<class_1936, Map<class_4076, HashSet<class_2338>>> magnetMap = new WeakHashMap<>();
   public final Map<class_1936, Map<MagnetPairIdentifier, MagnetPair<T>>> pairMap = new WeakHashMap<>();

   public void addMagnet(class_1936 level, class_4076 sectionPos, class_2338 pos) {
      this.magnetMap.putIfAbsent(level, new HashMap<>());
      Map<class_4076, HashSet<class_2338>> levelMap = this.magnetMap.get(level);
      levelMap.putIfAbsent(sectionPos, new HashSet<>());
      HashSet<class_2338> posSet = levelMap.get(sectionPos);
      posSet.add(pos);
   }

   public void removeMagnet(class_1936 level, class_4076 sectionPos, class_2338 pos) {
      Map<class_4076, HashSet<class_2338>> levelMap = this.magnetMap.get(level);
      if (levelMap != null) {
         HashSet<class_2338> posSet = levelMap.get(sectionPos);
         if (posSet != null) {
            posSet.remove(pos);
            if (posSet.isEmpty()) {
               levelMap.remove(sectionPos);
               if (levelMap.isEmpty()) {
                  this.magnetMap.remove(level);
               }
            }
         }
      }
   }

   public List<SimMovementContext> findNearby(SimMovementContext context) {
      Map<class_4076, HashSet<class_2338>> sectionMap = this.magnetMap.get(context.level());
      if (sectionMap == null) {
         return List.of();
      } else {
         int minX = Math.floorDiv((int)context.globalPosition().field_1352 - 8, 16);
         int minY = Math.floorDiv((int)context.globalPosition().field_1351 - 8, 16);
         int minZ = Math.floorDiv((int)context.globalPosition().field_1350 - 8, 16);
         List<SimMovementContext> contexts = new ArrayList<>();

         for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
               for (int k = 0; k < 2; k++) {
                  class_4076 section = class_4076.method_18676(minX + i, minY + j, minZ + k);
                  HashSet<class_2338> posSet = sectionMap.get(section);
                  if (posSet != null) {
                     for (class_2338 blockPos : posSet) {
                        if (!blockPos.equals(context.localBlockPos())) {
                           SimMovementContext otherContext = SimMovementContext.getMovementContext(context.level(), class_243.method_24953(blockPos));
                           contexts.add(otherContext);
                        }
                     }
                  }
               }
            }
         }

         return contexts;
      }
   }

   @Nullable
   public MagnetPair<T> tryAddPair(class_1937 level, class_2338 pos1, class_2338 pos2, MagnetConsumer<T> consumer) {
      this.pairMap.putIfAbsent(level, new HashMap<>());
      Map<MagnetPairIdentifier, MagnetPair<T>> levelMap = this.pairMap.get(level);
      MagnetPairIdentifier id = new MagnetPairIdentifier(pos1, pos2);
      MagnetPair<T> currentPair = levelMap.get(id);
      if (currentPair == null) {
         levelMap.put(id, consumer.apply(level, pos1, pos2));
      } else {
         currentPair.alive = true;
      }

      return currentPair;
   }

   @Nullable
   public MagnetPair<T> getPair(class_1937 level, class_2338 pos1, class_2338 pos2) {
      Map<MagnetPairIdentifier, MagnetPair<T>> levelMap = this.pairMap.get(level);
      return levelMap == null ? null : levelMap.get(new MagnetPairIdentifier(pos1, pos2));
   }

   public void tick(class_1937 level) {
      Map<MagnetPairIdentifier, MagnetPair<T>> map = this.pairMap.get(level);
      if (map != null) {
         map.entrySet().removeIf(x -> !x.getValue().alive);

         for (MagnetPair<?> pair : map.values()) {
            pair.tick();
         }
      }
   }

   public void physicsTick(double substepTimeStep, class_1937 level) {
      Map<MagnetPairIdentifier, MagnetPair<T>> pairs = this.pairMap.get(level);
      if (pairs != null) {
         for (MagnetPair<T> pair : pairs.values()) {
            pair.physicsTick(substepTimeStep);
         }
      }
   }
}
