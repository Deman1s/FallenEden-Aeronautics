package dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.map;

import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.Balloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.ServerBalloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.graph.BalloonBuilder;
import dev.eriksonn.aeronautics.index.AeroTags;
import dev.ryanhcode.sable.api.sublevel.SubLevelObserver;
import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import dev.ryanhcode.sable.sublevel.storage.SubLevelRemovalReason;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.createmod.catnip.data.WorldAttached;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import org.jetbrains.annotations.Nullable;

public class BalloonMap {
   public static WorldAttached<BalloonMap> MAP = new WorldAttached(level -> new BalloonMap(level));
   private final class_1937 level;
   private final ObjectSet<Balloon> balloons = new ObjectOpenHashSet();
   private final ObjectSet<SavedBalloon> unloadedBalloons = new ObjectOpenHashSet();
   private boolean initialized;
   private int fe$count;
   private List<Object> fe$unloaded;

   public BalloonMap(class_1936 level) {
      this.level = (class_1937)level;
   }

   public static void tick(class_1937 level) {
      ((BalloonMap)MAP.get(level)).tick();
   }

   public static void physicsTick(class_3218 level, double timeStep) {
      BalloonMap handler = (BalloonMap)MAP.get(level);
      ObjectIterator var4 = handler.balloons.iterator();

      while (var4.hasNext()) {
         Balloon balloon = (Balloon)var4.next();
         if (balloon instanceof ServerBalloon serverBalloon) {
            serverBalloon.applyForces(timeStep);
         }
      }
   }

   public static SavedBalloon saveBalloon(ServerBalloon balloon) {
      return new SavedBalloon(new BoundingBox3i(balloon.getBounds()), balloon.getControllerPos(), balloon.getLiftingGasHolders());
   }

   public void addBalloon(Balloon balloon) {
      this.balloons.add(balloon);
   }

   public void markDirty() {
      if (this.level instanceof class_3218 serverLevel) {
         BalloonLevelSavedData.get(serverLevel).method_80();
      }
   }

   public void updateNearbyBalloons(class_2338 blockPos, class_2680 oldState, class_2680 newState) {
      boolean oldAirtight = oldState.method_26164(AeroTags.BlockTags.AIRTIGHT);
      boolean newAirtight = newState.method_26164(AeroTags.BlockTags.AIRTIGHT);
      if (oldAirtight != newAirtight) {
         for (Balloon balloon : this.getBalloonsNear(blockPos)) {
            if (newAirtight) {
               balloon.onAirtightBlockAdded(blockPos);
            } else {
               balloon.onAirtightBlockRemoved(blockPos);
            }
         }
      } else {
         boolean oldSolid = BalloonBuilder.isSolid(oldState);
         boolean newSolid = BalloonBuilder.isSolid(newState);
         if (oldSolid != newSolid) {
            for (Balloon balloonx : this.getBalloonsNear(blockPos)) {
               if (newSolid) {
                  balloonx.onSolidBlockAdded(blockPos);
               } else {
                  balloonx.onSolidBlockRemoved(blockPos);
               }
            }
         }
      }
   }

   public void tick() {
      if (!this.initialized) {
         if (this.level instanceof class_3218 serverLevel) {
            BalloonLevelSavedData.get(serverLevel);
         }

         this.initialized = true;
      }

      this.balloons.forEach(Balloon::tick);
      this.removeBalloons();
      this.mergeBalloons();
      this.fe$dirty();
   }

   private void removeBalloons() {
      ObjectIterator<Balloon> iter = this.balloons.iterator();

      while (iter.hasNext()) {
         Balloon balloon = (Balloon)iter.next();
         if (!balloon.isValid()) {
            iter.remove();
            balloon.onRemoved();
         }
      }
   }

   public void removeBalloon(Balloon balloon) {
      balloon.onRemoved();
   }

   @Nullable
   public Balloon getBalloon(class_2338 blockPos) {
      ObjectIterator var2 = this.balloons.iterator();

      while (var2.hasNext()) {
         Balloon balloon = (Balloon)var2.next();
         BoundingBox3ic bounds = balloon.getBounds();
         if (bounds.contains(blockPos.method_10263(), blockPos.method_10264(), blockPos.method_10260()) && balloon.getGraph().hasBlockAt(blockPos)) {
            return balloon;
         }
      }

      return null;
   }

   private Iterable<Balloon> getBalloonsNear(class_2338 blockPos) {
      ObjectList<Balloon> balloons = null;
      int padding = 24;
      ObjectIterator var4 = this.balloons.iterator();

      while (var4.hasNext()) {
         Balloon balloon = (Balloon)var4.next();
         BoundingBox3ic bounds = balloon.getBounds();
         if (blockPos.method_10263() > bounds.minX() - 24
            && blockPos.method_10264() > bounds.minY() - 24
            && blockPos.method_10260() > bounds.minZ() - 24
            && blockPos.method_10263() < bounds.maxX() + 24
            && blockPos.method_10264() < bounds.maxY() + 24
            && blockPos.method_10260() < bounds.maxZ() + 24) {
            if (balloons == null) {
               balloons = new ObjectArrayList();
            }

            balloons.add(balloon);
         }
      }

      return (Iterable<Balloon>)(balloons != null ? balloons : List.of());
   }

   public Iterable<Balloon> getBalloons() {
      return this.balloons;
   }

   public boolean isEmpty() {
      return this.balloons.isEmpty();
   }

   public void unloadBalloon(ServerBalloon balloon) {
      SavedBalloon unloadedBalloon = saveBalloon(balloon);
      this.balloons.remove(balloon);
      this.unloadedBalloons.add(unloadedBalloon);
      this.markDirty();
   }

   public Collection<SavedBalloon> getUnloadedBalloons() {
      return this.unloadedBalloons;
   }

   private void fe$dirty() {
      boolean var1 = false;
      int var2 = 0;

      for (Balloon var4 : this.getBalloons()) {
         if (var4 instanceof ServerBalloon var5) {
            var2++;
            var1 |= var5.fe$changed();
         }
      }

      Collection var8 = this.getUnloadedBalloons();
      boolean var9 = this.fe$unloaded == null ? !var8.isEmpty() : var8.size() != this.fe$unloaded.size();
      if (!var9 && !var8.isEmpty()) {
         int var10 = 0;

         for (Object var7 : var8) {
            if (this.fe$unloaded.get(var10++) != var7) {
               var9 = true;
               break;
            }
         }
      }

      if (var9) {
         this.fe$unloaded = new ArrayList<>(var8);
      }

      if (var9 || var1 || var2 != this.fe$count) {
         this.markDirty();
      }

      this.fe$count = var2;
   }

   private static boolean fe$large(BoundingBox3i var0) {
      long var1 = (var0.maxX >> 5) - (var0.minX >> 5) + 1L;
      long var3 = (var0.maxZ >> 5) - (var0.minZ >> 5) + 1L;
      return var1 <= 0L || var3 <= 0L || var1 * var3 > 64L;
   }

   private static long fe$key(int var0, int var1) {
      return (long)var0 << 32 ^ var1 & 4294967295L;
   }

   private void mergeBalloons() {
      Collection var1 = (Collection)this.getBalloons();
      int var2 = var1.size();
      if (var2 >= 2) {
         Balloon[] var3 = var1.toArray(new Balloon[var2]);
         boolean var4 = var2 < 12;
         HashMap var5 = var4 ? null : new HashMap();
         BitSet var6 = var4 ? null : new BitSet(var2);
         if (!var4) {
            for (int var7 = 0; var7 < var2; var7++) {
               BoundingBox3i var8 = var3[var7].fe$box();
               if (fe$large(var8)) {
                  var4 = true;
                  break;
               }

               for (int var9 = var8.minX >> 5; var9 <= var8.maxX >> 5; var9++) {
                  for (int var10 = var8.minZ >> 5; var10 <= var8.maxZ >> 5; var10++) {
                     Long var11 = fe$key(var9, var10);
                     Object var12 = (List)var5.get(var11);
                     if (var12 == null) {
                        var12 = new ArrayList();
                        var5.put(var11, var12);
                     }

                     var12.add(var7);
                  }
               }
            }
         }

         Iterator var14 = var1.iterator();

         while (var14.hasNext()) {
            Balloon var15 = (Balloon)var14.next();
            if (!var4) {
               var6.clear();
               BoundingBox3i var16 = var15.fe$box();

               for (int var18 = var16.minX >> 5; var18 <= var16.maxX >> 5; var18++) {
                  for (int var20 = var16.minZ >> 5; var20 <= var16.maxZ >> 5; var20++) {
                     for (int var13 : (List)var5.get(fe$key(var18, var20))) {
                        var6.set(var13);
                     }
                  }
               }
            }

            for (int var17 = var4 ? 0 : var6.nextSetBit(0); var17 >= 0 && var17 < var2; var17 = var4 ? var17 + 1 : var6.nextSetBit(var17 + 1)) {
               Balloon var19 = var3[var17];
               if (var19 != var15
                  && (!var4 || var1.contains(var19))
                  && var15.getBounds().intersects(var19.getBounds())
                  && var15.getGraph().getLayerAt(var19.getControllerPos()) != null) {
                  var15.onRemoved();
                  var19.merge(var15);
                  var14.remove();
                  var4 = true;
                  break;
               }
            }
         }
      }
   }

   public static class BalloonSubLevelObserver implements SubLevelObserver {
      private final class_1937 level;

      public BalloonSubLevelObserver(class_1937 level) {
         this.level = level;
      }

      public void onSubLevelRemoved(SubLevel subLevel, SubLevelRemovalReason reason) {
         if (reason == SubLevelRemovalReason.REMOVED) {
            LevelPlot plot = subLevel.getPlot();
            BalloonMap map = (BalloonMap)BalloonMap.MAP.get(this.level);
            Iterator<Balloon> iter = map.getBalloons().iterator();

            while (iter.hasNext()) {
               Balloon balloon = iter.next();
               if (!balloon.isAssembling()) {
                  class_2338 controllerPos = balloon.getControllerPos();
                  if (plot.contains(controllerPos.method_10263(), controllerPos.method_10260())) {
                     balloon.onRemoved();
                     iter.remove();
                  }
               }
            }
         }
      }
   }
}
