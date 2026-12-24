package dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.graph;

import dev.eriksonn.aeronautics.content.blocks.hot_air.BlockEntityLiftingGasProvider;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.Balloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.ClientBalloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.ServerBalloon;
import dev.eriksonn.aeronautics.index.AeroTags;
import dev.ryanhcode.sable.util.LevelAccelerator;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_2338.class_2339;
import org.jetbrains.annotations.Nullable;

public class BalloonBuilder {
   protected static final class_2350[] HORIZONTAL_DIRECTIONS = new class_2350[]{
      class_2350.field_11043, class_2350.field_11035, class_2350.field_11039, class_2350.field_11034
   };

   public static boolean isCandidatePosition(
      class_2338 pos, class_2680 state, BalloonLayerGraph graph, BalloonLayerGraph existingGraph, BalloonLayerGraph mainGraph
   ) {
      if (containsBlockAt(pos, graph)) {
         return false;
      } else if (existingGraph != null && containsBlockAt(pos, existingGraph)) {
         return false;
      } else {
         return mainGraph != null && containsBlockAt(pos, mainGraph) ? false : state.method_26215() || !state.method_26164(AeroTags.BlockTags.AIRTIGHT);
      }
   }

   public static boolean isCandidatePosition(
      LevelAccelerator accelerator, class_2338 pos, BalloonLayerGraph graph, BalloonLayerGraph existingGraph, BalloonLayerGraph mainGraph
   ) {
      class_2680 state = accelerator.method_8320(pos);
      return isCandidatePosition(pos, state, graph, existingGraph, mainGraph);
   }

   private static boolean containsBlockAt(class_2338 pos, BalloonLayerGraph graph) {
      for (BalloonLayerData layer : graph.getLayersAtY(pos.method_10264())) {
         if (layer.getHotAirBlock(pos.method_10263(), pos.method_10260())) {
            return true;
         }
      }

      return false;
   }

   public static BalloonLayerGraph buildBalloon(class_1937 level, class_2338 startPos, @Nullable BalloonLayerGraph mainGraph) {
      LevelAccelerator accelerator = new LevelAccelerator(level);
      BalloonLayerGraph graph = new BalloonLayerGraph(startPos.method_10264());
      boolean firstSafe = upwardsBiasedFloodFill(accelerator, startPos, graph, null, mainGraph);
      if (!firstSafe) {
         return null;
      } else {
         completeBalloon(accelerator, graph, mainGraph);
         graph.rebuildConnections(startPos);
         return graph;
      }
   }

   public static void completeBalloon(LevelAccelerator accelerator, BalloonLayerGraph graph, @Nullable BalloonLayerGraph mainGraph) {
      class_2339 mutableBlockPos = new class_2339();
      boolean progressMade = true;

      while (progressMade) {
         progressMade = false;
         List<BalloonLayerData>[] layerMap = graph.getAllLayers();
         int minY = graph.getMinY();
         int maxY = minY + layerMap.length;

         for (int layerY = minY; layerY < maxY; layerY++) {
            List<BalloonLayerData> layersAtY = layerMap[layerY - minY];
            ObjectListIterator var10 = new ObjectArrayList(layersAtY).iterator();

            while (var10.hasNext()) {
               BalloonLayerData layer = (BalloonLayerData)var10.next();
               if (layer.getState() != BalloonLayerData.State.COMPLETE) {
                  LongLinkedOpenHashSet queue = new LongLinkedOpenHashSet();
                  Iterator<class_2338> candidates = layer.blockIterator();

                  while (candidates.hasNext()) {
                     queue.add(mutableBlockPos.method_10101((class_2382)candidates.next()).method_10100(0, -1, 0).method_10063());
                  }

                  while (!queue.isEmpty()) {
                     long l = queue.removeFirstLong();
                     class_2338 candidate = mutableBlockPos.method_16363(l);
                     BalloonLayerGraph newGraph = new BalloonLayerGraph(candidate.method_10264());
                     if (isCandidatePosition(accelerator, candidate, newGraph, graph, mainGraph)) {
                        boolean safe = upwardsBiasedFloodFill(accelerator, candidate, newGraph, graph, mainGraph);
                        if (!safe) {
                           removeReachable(accelerator, queue, mutableBlockPos);
                        } else {
                           List<BalloonLayerData> newLayersAtY = newGraph.getLayersAtY(candidate.method_10264());
                           queue.removeIf(x -> {
                              for (BalloonLayerData layerData : newLayersAtY) {
                                 if (layerData.getHotAirBlock(class_2338.method_10061(x), class_2338.method_10083(x))) {
                                    return true;
                                 }
                              }

                              return false;
                           });
                           graph.addAll(newGraph);
                           progressMade = true;
                        }
                     }
                  }

                  layer.setState(BalloonLayerData.State.COMPLETE);
               }
            }
         }
      }
   }

   private static void removeReachable(LevelAccelerator accelerator, LongLinkedOpenHashSet queue, class_2338 floodfillOrigin) {
      LongLinkedOpenHashSet visited = new LongLinkedOpenHashSet();
      LongLinkedOpenHashSet frontier = new LongLinkedOpenHashSet();
      long startLong = floodfillOrigin.method_10063();
      frontier.add(startLong);
      visited.add(startLong);
      queue.remove(startLong);
      class_2339 currentPos = new class_2339();
      class_2339 adjacentPos = new class_2339();

      while (!frontier.isEmpty()) {
         long current = frontier.removeFirstLong();
         currentPos.method_16363(current);

         for (class_2350 dir : HORIZONTAL_DIRECTIONS) {
            adjacentPos.method_25505(currentPos, dir);
            long neighborLong = adjacentPos.method_10063();
            if (queue.contains(neighborLong) && !visited.contains(neighborLong)) {
               class_2680 neighborState = accelerator.method_8320(adjacentPos);
               if (neighborState.method_26215() || !neighborState.method_26164(AeroTags.BlockTags.AIRTIGHT)) {
                  queue.remove(neighborLong);
                  frontier.add(neighborLong);
                  visited.add(neighborLong);
               }
            }
         }
      }
   }

   public static boolean upwardsBiasedFloodFill(
      LevelAccelerator accelerator, class_2338 startPos, BalloonLayerGraph outputGraph, BalloonLayerGraph existingGraph, BalloonLayerGraph mainGraph
   ) {
      if (accelerator.method_31606(startPos)) {
         return false;
      } else {
         long startPosLong = startPos.method_10063();
         if (!isCandidatePosition(accelerator, startPos, outputGraph, existingGraph, mainGraph)) {
            return false;
         } else {
            LongArrayFIFOQueue queue = new LongArrayFIFOQueue();
            LongSet visited = new LongOpenHashSet();
            queue.enqueue(startPosLong);
            visited.add(startPosLong);
            class_2339 currentPos = new class_2339();
            BalloonLayerData newLayer = new BalloonLayerData(startPos.method_10264());
            int yLevel = startPos.method_10264();

            while (!queue.isEmpty()) {
               long currentPosLong = queue.dequeueLastLong();
               currentPos.method_16363(currentPosLong);
               class_2680 state = accelerator.method_8320(currentPos);
               if (isCandidatePosition(currentPos, state, outputGraph, existingGraph, mainGraph)) {
                  newLayer.hotAirCount++;
                  newLayer.addHotAirBlock(currentPos.method_10263(), currentPos.method_10260());
                  if (isSolid(state)) {
                     newLayer.solidCount++;
                     newLayer.addSolidBlock(currentPos.method_10263(), currentPos.method_10260());
                  }

                  class_2338 posAbove = currentPos.method_10084();
                  long posAboveLong = currentPosLong + 1L;
                  if (!visited.contains(posAboveLong)
                     && isCandidatePosition(accelerator, posAbove, outputGraph, existingGraph, mainGraph)
                     && !upwardsBiasedFloodFill(accelerator, posAbove, outputGraph, existingGraph, mainGraph)) {
                     return false;
                  }

                  for (class_2350 direction : HORIZONTAL_DIRECTIONS) {
                     class_2338 neighborPos = currentPos.method_10093(direction);
                     long neighborPosLong = neighborPos.method_10063();
                     if (!visited.contains(neighborPosLong)) {
                        visited.add(neighborPosLong);
                        queue.enqueue(neighborPosLong);
                     }
                  }
               }
            }

            outputGraph.addLayer(yLevel, newLayer);
            return true;
         }
      }
   }

   public static Balloon attemptBuildBalloon(BlockEntityLiftingGasProvider heater, class_2338 startPos) {
      class_1937 level = heater.getLevel();
      LevelAccelerator accelerator = new LevelAccelerator(level);
      ObjectArrayList<BlockEntityLiftingGasProvider> heaters = new ObjectArrayList();
      heaters.add(heater);
      BalloonLayerGraph graph = buildBalloon(level, startPos, null);
      if (graph == null) {
         return null;
      } else {
         return (Balloon)(level instanceof class_3218
            ? new ServerBalloon(level, accelerator, startPos, graph, heaters)
            : new ClientBalloon(level, accelerator, startPos, graph, heaters));
      }
   }

   public static boolean isSolid(class_2680 state) {
      return !state.method_26215();
   }
}
