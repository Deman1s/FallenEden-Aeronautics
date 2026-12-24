package dev.eriksonn.aeronautics.content.blocks.hot_air.balloon;

import dev.eriksonn.aeronautics.content.blocks.hot_air.BlockEntityLiftingGasProvider;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.graph.BalloonBuilder;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.graph.BalloonLayerData;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.graph.BalloonLayerGraph;
import dev.eriksonn.aeronautics.content.blocks.hot_air.gust.GustEntity;
import dev.eriksonn.aeronautics.index.AeroTags;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.SubLevelAssemblyHelper.AssemblyTransform;
import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.util.LevelAccelerator;
import dev.simulated_team.simulated.util.SimDirectionUtil;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2338.class_2339;

public abstract class Balloon {
   protected final class_1937 level;
   protected final Set<BlockEntityLiftingGasProvider> heaters;
   protected final BoundingBox3i bounds = new BoundingBox3i();
   protected final LevelAccelerator accelerator;
   protected BalloonLayerGraph graph;
   protected class_2338 controllerPos;
   protected int capacity;
   private boolean assembling;

   protected Balloon(
      class_1937 level, LevelAccelerator accelerator, class_2338 controllerPos, BalloonLayerGraph graph, ObjectArrayList<BlockEntityLiftingGasProvider> heaters
   ) {
      this.level = level;
      this.accelerator = accelerator;
      this.controllerPos = controllerPos;
      this.graph = graph;
      this.heaters = new ObjectOpenHashSet(heaters);
      this.recomputeBalloonData();
   }

   public void tick() {
      if (this.assembling) {
         this.rebuildBalloonFromController();
         this.assembling = false;
      }

      this.checkHeaters();
   }

   protected void checkHeaters() {
      Iterator<BlockEntityLiftingGasProvider> iterator = this.heaters.iterator();
      class_2338 highestPos = null;
      SubLevel balloonSubLevel = Sable.HELPER.getContaining(this.level, this.controllerPos);

      while (iterator.hasNext()) {
         BlockEntityLiftingGasProvider heater = iterator.next();
         class_2338 heaterPos = heater.getCastPosition();
         if (heater.canOutputGas() && heaterPos != null && Sable.HELPER.getContaining(this.level, heaterPos) == balloonSubLevel) {
            if (highestPos == null) {
               highestPos = heaterPos;
            }

            if (heaterPos.method_10264() > highestPos.method_10264()) {
               highestPos = heaterPos;
            }
         } else {
            heater.setBalloon(null);
            iterator.remove();
         }
      }

      if (highestPos != null) {
         this.moveController(highestPos);
      }

      this.splitHeaters();
   }

   private void splitHeaters() {
      Iterator<BlockEntityLiftingGasProvider> iterator = this.heaters.iterator();

      while (iterator.hasNext()) {
         BlockEntityLiftingGasProvider heater = iterator.next();
         class_2338 heaterPos = heater.getCastPosition();

         assert heaterPos != null;

         if (!this.graph.hasBlockAt(heaterPos)) {
            heater.setBalloon(null);
            iterator.remove();
         }
      }
   }

   public void onSolidBlockAdded(class_2338 pos) {
      if (!this.assembling) {
         BalloonLayerData layer = this.graph.getLayerAt(pos);
         if (layer != null) {
            int x = pos.method_10263();
            int z = pos.method_10260();
            if (!layer.getSolidBlock(x, z)) {
               layer.addSolidBlock(x, z);
               layer.solidCount++;
               this.capacity--;
               this.onHotAirRemoved(pos);
            }
         }
      }
   }

   public void onSolidBlockRemoved(class_2338 pos) {
      BalloonLayerData layer = this.graph.getLayerAt(pos);
      if (layer != null) {
         int x = pos.method_10263();
         int z = pos.method_10260();
         if (layer.getSolidBlock(x, z)) {
            layer.removeSolidBlock(x, z);
            layer.solidCount--;
            this.capacity++;
            this.onHotAirAdded(pos);
         }
      }
   }

   public void onAirtightBlockRemoved(class_2338 pos) {
      if (!this.assembling) {
         class_2339 adjacentPos = new class_2339();
         boolean shouldSpawnGust = this.shouldSpawnGust(pos);
         boolean gusted = false;

         for (class_2350 dir : SimDirectionUtil.VALUES) {
            adjacentPos.method_25505(pos, dir);
            BalloonLayerData layer = this.graph.getLayerAt(adjacentPos);
            if (layer != null) {
               layer.removeHotAirBlock(adjacentPos.method_10263(), adjacentPos.method_10260());
               BalloonLayerGraph result = BalloonBuilder.buildBalloon(this.level, adjacentPos, this.graph);
               layer.addHotAirBlock(adjacentPos.method_10263(), adjacentPos.method_10260());
               if (result != null) {
                  this.rebuildBalloonFromController();
                  return;
               }

               Iterable<class_2350> gustDirs = shouldSpawnGust ? this.findGustDirections(pos) : null;
               if (layer.inwardConnections.isEmpty()) {
                  if (shouldSpawnGust && !gusted) {
                     for (class_2350 gustDir : gustDirs) {
                        this.spawnGust(this.level, pos.method_10093(gustDir), gustDir);
                     }
                  }

                  this.setLeaking();
                  return;
               }

               int beforeCapacity = this.capacity;

               for (BalloonLayerData removedLayer : this.graph.propagateRemoval(layer)) {
                  this.onHotAirRemoved(removedLayer::nonSolidBlockIterator);
               }

               int lostHotAir = beforeCapacity - this.capacity;
               if (lostHotAir > 0 && shouldSpawnGust && !gusted) {
                  for (class_2350 gustDir : gustDirs) {
                     this.spawnGust(this.level, pos.method_10093(gustDir), gustDir);
                  }

                  gusted = true;
               }

               this.graph.rebuildConnections(this.controllerPos);
               this.recomputeBalloonData();
            }
         }
      }
   }

   private Iterable<class_2350> findGustDirections(class_2338 pos) {
      List<class_2350> directions = new ObjectArrayList();

      for (class_2350 dir : SimDirectionUtil.VALUES) {
         class_2350 oppositeDir = dir.method_10153();
         class_2680 state = this.accelerator.method_8320(pos.method_10093(oppositeDir));
         if ((state.method_26215() || !state.method_26164(AeroTags.BlockTags.AIRTIGHT)) && this.graph.hasBlockAt(pos.method_10093(dir))) {
            directions.add(oppositeDir);
         }
      }

      return directions;
   }

   public void onAirtightBlockAdded(class_2338 pos) {
      if (!this.assembling) {
         this.rebuildBalloonFromController();
      }
   }

   public abstract boolean shouldSpawnGust(class_2338 var1);

   public void spawnGust(class_1937 level, class_2338 pos, class_2350 dir) {
      GustEntity.addGust(level, pos, dir);
   }

   public void setLeaking() {
   }

   protected void onRebuilt() {
   }

   protected void onHotAirAdded(class_2338 blockPos) {
   }

   protected void onHotAirRemoved(class_2338 blockPos) {
   }

   protected void onHotAirRemoved(Iterable<class_2338> blockPos) {
   }

   protected void onHotAirAdded(Iterable<class_2338> hotAir) {
   }

   public void moveController(class_2338 newControllerPos) {
      if (!this.controllerPos.equals(newControllerPos)) {
         boolean needsRebuild = !Objects.equals(this.graph.getLayerAt(newControllerPos), this.graph.getLayerAt(this.controllerPos));
         this.controllerPos = newControllerPos;
         if (needsRebuild) {
            this.rebuildBalloonFromController();
         }
      }
   }

   protected void rebuildBalloonFromController() {
      BalloonLayerGraph result = BalloonBuilder.buildBalloon(this.level, this.controllerPos, null);
      if (result == null) {
         this.setLeaking();
      } else {
         this.graph = result;
         this.recomputeBalloonData();
         this.onRebuilt();
      }
   }

   private void recomputeBalloonData() {
      assert this.graph != null;

      this.bounds.minY = this.graph.getMinY();
      this.bounds.maxY = this.graph.getMaxY();
      this.bounds.minX = this.controllerPos.method_10263();
      this.bounds.maxX = this.controllerPos.method_10263();
      this.bounds.minZ = this.controllerPos.method_10260();
      this.bounds.maxZ = this.controllerPos.method_10260();
      this.capacity = 0;

      for (int y = this.graph.getMinY(); y <= this.graph.getMaxY(); y++) {
         for (BalloonLayerData layer : this.graph.getLayersAtY(y)) {
            this.capacity = this.capacity + layer.hotAirCount;
            this.capacity = this.capacity - layer.solidCount;
            LongIterator var5 = layer.getChunks().keySet().iterator();

            while (var5.hasNext()) {
               long chunkLong = var5.next();
               int chunkOriginX = BalloonLayerData.getChunkX(chunkLong) << 3;
               int chunkOriginZ = BalloonLayerData.getChunkZ(chunkLong) << 3;
               this.bounds.expandTo(chunkOriginX, y, chunkOriginZ);
               this.bounds.expandTo(chunkOriginX + 7, y, chunkOriginZ + 7);
            }
         }
      }
   }

   public int getCapacity() {
      return this.capacity;
   }

   public void addHeater(BlockEntityLiftingGasProvider heater) {
      this.heaters.add(heater);
   }

   public void removeHeater(BlockEntityLiftingGasProvider heater) {
      this.heaters.remove(heater);
   }

   public Collection<BlockEntityLiftingGasProvider> getHeaters() {
      return this.heaters;
   }

   public float getHeight() {
      return this.bounds.maxY - this.bounds.minY + 1;
   }

   public abstract boolean isValid();

   public void onRemoved() {
      for (BlockEntityLiftingGasProvider heater : this.heaters) {
         heater.setBalloon(null);
      }
   }

   public void merge(Balloon other) {
      this.heaters.addAll(other.heaters);

      for (BlockEntityLiftingGasProvider heater : other.heaters) {
         heater.setBalloon(this);
      }
   }

   public BalloonLayerGraph getGraph() {
      return this.graph;
   }

   public class_2338 getControllerPos() {
      return this.controllerPos;
   }

   public BoundingBox3ic getBounds() {
      return this.bounds;
   }

   public void setAssembling(AssemblyTransform transform) {
      this.assembling = true;
      this.controllerPos = transform.apply(this.controllerPos);

      for (BlockEntityLiftingGasProvider heater : this.heaters) {
         heater.setBalloon(null);
      }

      this.heaters.clear();
      class_2338 minPos = transform.apply(new class_2338(this.bounds.minX(), this.bounds.minY(), this.bounds.minZ()));
      class_2338 maxPos = transform.apply(new class_2338(this.bounds.maxX(), this.bounds.maxY(), this.bounds.maxZ()));
      this.bounds.set(minPos.method_10263(), minPos.method_10264(), minPos.method_10260(), maxPos.method_10263(), maxPos.method_10264(), maxPos.method_10260());
   }

   public boolean isAssembling() {
      return this.assembling;
   }

   public BoundingBox3i fe$box() {
      return this.bounds;
   }
}
