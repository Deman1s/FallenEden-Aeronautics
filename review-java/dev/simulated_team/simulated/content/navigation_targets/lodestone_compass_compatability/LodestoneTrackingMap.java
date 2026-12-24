package dev.simulated_team.simulated.content.navigation_targets.lodestone_compass_compatability;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.storage.HoldingSubLevel;
import dev.ryanhcode.sable.sublevel.storage.holding.GlobalSavedSubLevelPointer;
import dev.ryanhcode.sable.sublevel.storage.holding.SubLevelHoldingChunkMap;
import dev.ryanhcode.sable.sublevel.storage.serialization.SubLevelData;
import dev.ryanhcode.sable.sublevel.tracking_points.SubLevelTrackingPointSavedData;
import dev.ryanhcode.sable.sublevel.tracking_points.TrackingPoint;
import dev.simulated_team.simulated.network.packets.lodestone_compass.UpdateClientLodestonePositionPacket;
import foundry.veil.api.network.VeilPacketManager;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.lang.ref.WeakReference;
import java.util.UUID;
import net.createmod.catnip.data.WorldAttached;
import net.minecraft.class_18;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2520;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_8710;
import net.minecraft.class_18.class_8645;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class LodestoneTrackingMap extends class_18 {
   public static final String FILE_ID = "simulated_lodestone_tracker";
   private static final WorldAttached<LodestoneTrackingMap> LODESTONE_MAP = new WorldAttached(
      level -> level instanceof class_3218 sl
         ? (LodestoneTrackingMap)sl.method_17983()
            .method_17924(new class_8645(() -> new LodestoneTrackingMap(sl), (tag, prov) -> load(sl, tag), null), "simulated_lodestone_tracker")
         : null
   );
   private static final Vector3dc ZERO = new Vector3d();
   private static final Vector3d DUMMY = new Vector3d();
   private static final class_2339 DUMMY_POS = new class_2339();
   private final ObjectOpenHashSet<LodestoneInformation> lodestoneInformationSet = new ObjectOpenHashSet();
   private final WeakReference<class_3218> associatedLevel;

   public static LodestoneTrackingMap getOrLoad(class_1937 level) {
      return level.field_9236 ? null : (LodestoneTrackingMap)LODESTONE_MAP.get(level);
   }

   private static LodestoneTrackingMap load(class_3218 level, class_2487 tag) {
      LodestoneTrackingMap lodestoneMap = new LodestoneTrackingMap(level);

      for (class_2520 infoInner : tag.method_10554("TrackerInformation", 10)) {
         lodestoneMap.lodestoneInformationSet.add(LodestoneInformation.loadFromCompound((class_2487)infoInner));
      }

      return lodestoneMap;
   }

   public LodestoneTrackingMap(class_3218 level) {
      this.associatedLevel = new WeakReference<>(level);
   }

   @NotNull
   public class_2487 method_75(@NotNull class_2487 compoundTag, @NotNull class_7874 provider) {
      class_2499 lodestoneInformationList = new class_2499();
      ObjectIterator var4 = this.lodestoneInformationSet.iterator();

      while (var4.hasNext()) {
         LodestoneInformation info = (LodestoneInformation)var4.next();
         lodestoneInformationList.add(info.saveAsCompound());
      }

      compoundTag.method_10566("TrackerInformation", lodestoneInformationList);
      return compoundTag;
   }

   public void tick() {
      if (!this.checkLevel()) {
         class_3218 serverLevel = this.associatedLevel.get();
         SubLevelTrackingPointSavedData data = SubLevelTrackingPointSavedData.getOrLoad(serverLevel);
         int before = this.lodestoneInformationSet.size();
         this.checkLoadedLodestonePositions(data, serverLevel);
         if (before != this.lodestoneInformationSet.size()) {
            this.method_80();
         }

         this.updateProjectedPositions(data, serverLevel);
      }
   }

   private void checkLoadedLodestonePositions(SubLevelTrackingPointSavedData data, class_3218 serverLevel) {
      ObjectIterator<LodestoneInformation> lodestoneIter = this.lodestoneInformationSet.iterator();

      while (lodestoneIter.hasNext()) {
         LodestoneInformation info = (LodestoneInformation)lodestoneIter.next();
         TrackingPoint point = data.getTrackingPoint(info.id());
         if (point == null) {
            lodestoneIter.remove();
         } else {
            Vector3d lodestonePoint = point.point();
            if ((!point.inSubLevel() || Sable.HELPER.getContaining(serverLevel, point.point()) != null)
               && serverLevel.method_8477(DUMMY_POS.method_10102(lodestonePoint.x, lodestonePoint.y, lodestonePoint.z))) {
               class_2680 state = serverLevel.method_8320(DUMMY_POS);
               if (!state.method_27852(class_2246.field_23261)) {
                  data.removeTrackingPoint(info.id());
                  lodestoneIter.remove();
               }
            }
         }
      }
   }

   private void updateProjectedPositions(SubLevelTrackingPointSavedData data, class_3218 serverLevel) {
      ObjectIterator var3 = this.lodestoneInformationSet.iterator();

      while (var3.hasNext()) {
         LodestoneInformation info = (LodestoneInformation)var3.next();
         TrackingPoint point = data.getTrackingPoint(info.id());
         if (point != null) {
            if (point.inSubLevel()) {
               SubLevel existing = Sable.HELPER.getContaining(serverLevel, point.point());
               if (existing != null) {
                  existing.logicalPose().transformPosition(point.point(), info.projectedPos());
               } else if (point.subLevelID() != null) {
                  SubLevelHoldingChunkMap holdingMap = ServerSubLevelContainer.getContainer(serverLevel).getHoldingChunkMap();
                  HoldingSubLevel holdingSubLevel = holdingMap.getHoldingSubLevel(point.subLevelID());
                  if (holdingSubLevel != null) {
                     holdingSubLevel.data().pose().transformPosition(point.point(), info.projectedPos());
                  } else if (info.projectedPos().equals(ZERO)) {
                     GlobalSavedSubLevelPointer lastPointer = point.lastSavedSubLevelPointer();
                     if (lastPointer != null) {
                        SubLevelData subLevelData = holdingMap.getStorage().attemptLoadSubLevel(lastPointer.chunkPos(), lastPointer.local());
                        if (subLevelData != null) {
                           subLevelData.pose().transformPosition(point.point(), info.projectedPos());
                        }
                     }
                  }
               }
            } else {
               info.projectedPos().set(point.point());
            }
         }
      }
   }

   public LodestoneInformation getInformation(UUID id) {
      ObjectIterator var2 = this.lodestoneInformationSet.iterator();

      while (var2.hasNext()) {
         LodestoneInformation info = (LodestoneInformation)var2.next();
         if (info.id().equals(id)) {
            return info;
         }
      }

      return null;
   }

   @Nullable
   public UUID addOrGetLodestoneTrackingPoint(class_2338 pos) {
      if (this.checkLevel()) {
         return null;
      } else {
         class_3218 sl = this.associatedLevel.get();
         SubLevelTrackingPointSavedData savedData = SubLevelTrackingPointSavedData.getOrLoad(sl);
         UUID lodestoneID = null;
         ObjectIterator var5 = this.lodestoneInformationSet.iterator();

         while (var5.hasNext()) {
            LodestoneInformation info = (LodestoneInformation)var5.next();
            TrackingPoint point = savedData.getTrackingPoint(info.id());
            if (point != null && point.point().sub(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5, DUMMY).length() <= 0.1) {
               lodestoneID = info.id();
               break;
            }
         }

         return lodestoneID != null ? lodestoneID : this.generateTrackingPoint(pos, sl, savedData);
      }
   }

   @NotNull
   private UUID generateTrackingPoint(class_2338 pos, class_3218 sl, SubLevelTrackingPointSavedData savedData) {
      LodestoneInformation newInfo = new LodestoneInformation(UUID.randomUUID(), new Vector3d());
      ServerSubLevel containing = (ServerSubLevel)Sable.HELPER.getContaining(sl, pos);
      boolean sublevelExists = containing != null;
      TrackingPoint trackingPoint = new TrackingPoint(
         sublevelExists,
         sublevelExists ? containing.getUniqueId() : null,
         sublevelExists ? containing.getLastSerializationPointer() : null,
         new Vector3d(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5),
         null
      );
      savedData.setTrackingPoint(newInfo.id(), trackingPoint);
      this.lodestoneInformationSet.add(newInfo);
      this.method_80();
      return newInfo.id();
   }

   private boolean checkLevel() {
      return this.associatedLevel.get() == null;
   }

   public void sendUpdateForPlayer(UUID trackerID, class_3222 sp) {
      ObjectIterator var3 = this.lodestoneInformationSet.iterator();

      while (var3.hasNext()) {
         LodestoneInformation info = (LodestoneInformation)var3.next();
         if (info.id().equals(trackerID)) {
            VeilPacketManager.player(sp).sendPacket(new class_8710[]{new UpdateClientLodestonePositionPacket(info.id(), info.projectedPos())});
            break;
         }
      }
   }
}
