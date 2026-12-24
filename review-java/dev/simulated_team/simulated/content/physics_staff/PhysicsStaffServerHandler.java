package dev.simulated_team.simulated.content.physics_staff;

import dev.ryanhcode.sable.api.physics.PhysicsPipeline;
import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.FixedConstraintConfiguration;
import dev.ryanhcode.sable.api.physics.constraint.FixedConstraintHandle;
import dev.ryanhcode.sable.api.physics.constraint.FreeConstraintConfiguration;
import dev.ryanhcode.sable.api.physics.constraint.PhysicsConstraintHandle;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import dev.simulated_team.simulated.config.server.physics.SimPhysics;
import dev.simulated_team.simulated.network.packets.physics_staff.PhysicsStaffDragSessionsPacket;
import dev.simulated_team.simulated.network.packets.physics_staff.PhysicsStaffLocksPacket;
import dev.simulated_team.simulated.service.SimConfigService;
import foundry.veil.api.network.VeilPacketManager;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.createmod.catnip.data.Pair;
import net.minecraft.class_1657;
import net.minecraft.class_18;
import net.minecraft.class_1936;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2512;
import net.minecraft.class_2520;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import net.minecraft.class_8710;
import net.minecraft.class_18.class_8645;
import net.minecraft.class_7225.class_7874;
import net.minecraft.server.MinecraftServer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class PhysicsStaffServerHandler extends class_18 {
   public static final String ID = "simulated_physics_staff_lock_data";
   private final Map<UUID, PhysicsStaffServerHandler.Lock> locks = new Object2ObjectOpenHashMap();
   private final Map<UUID, PhysicsStaffServerHandler.DragSession> draggingSessions = new Object2ObjectOpenHashMap();
   private class_3218 level;
   private boolean draggingSessionsDirty = false;

   public PhysicsStaffServerHandler() {
      this(null);
   }

   public PhysicsStaffServerHandler(class_1936 level) {
      this.level = (class_3218)level;
   }

   public static void sendAllData(class_1657 player) {
      MinecraftServer server = player.method_5682();

      assert server != null;

      for (class_3218 level : server.method_3738()) {
         PhysicsStaffServerHandler handler = get(level);
         VeilPacketManager.player((class_3222)player)
            .sendPacket(new class_8710[]{new PhysicsStaffLocksPacket(level.method_27983(), handler.locks.keySet()), makeSessionsPacket(level, handler)});
      }
   }

   @NotNull
   private static PhysicsStaffDragSessionsPacket makeSessionsPacket(class_3218 level, PhysicsStaffServerHandler handler) {
      List<Pair<UUID, Vector3d>> sessions = new ObjectArrayList(handler.draggingSessions.size());

      for (Entry<UUID, PhysicsStaffServerHandler.DragSession> entry : handler.draggingSessions.entrySet()) {
         sessions.add(Pair.of(entry.getKey(), entry.getValue().plotAnchor));
      }

      return new PhysicsStaffDragSessionsPacket(level.method_27983(), sessions);
   }

   private static FixedConstraintHandle addConstraint(ServerSubLevelContainer container, ServerSubLevel subLevel) {
      SubLevelPhysicsSystem physicsSystem = container.physicsSystem();
      PhysicsPipeline pipeline = physicsSystem.getPipeline();
      return (FixedConstraintHandle)pipeline.addConstraint(
         null,
         subLevel,
         new FixedConstraintConfiguration(subLevel.logicalPose().position(), subLevel.logicalPose().rotationPoint(), subLevel.logicalPose().orientation())
      );
   }

   private static PhysicsStaffServerHandler create(class_3218 level, class_2487 nbt, class_7874 registries) {
      PhysicsStaffServerHandler sd = new PhysicsStaffServerHandler(level);
      sd.loadLocks(nbt.method_10554("simulated_physics_staff_lock_data", 11));
      return sd;
   }

   public static PhysicsStaffServerHandler get(class_3218 level) {
      PhysicsStaffServerHandler data = (PhysicsStaffServerHandler)level.method_14178()
         .method_17981()
         .method_17924(new class_8645(PhysicsStaffServerHandler::new, (nbt, lookup) -> create(level, nbt, lookup), null), "simulated_physics_staff_lock_data");
      data.level = level;
      return data;
   }

   public void tick() {
      Iterator<Entry<UUID, PhysicsStaffServerHandler.DragSession>> iter = this.draggingSessions.entrySet().iterator();

      while (iter.hasNext()) {
         Entry<UUID, PhysicsStaffServerHandler.DragSession> entry = iter.next();
         PhysicsStaffServerHandler.DragSession session = entry.getValue();
         class_1657 player = this.level.method_18470(entry.getKey());
         if (player != null && PhysicsStaffItem.isHolding(player)) {
            session.tick();
            if (session.isMarkedForRemoval()) {
               session.onRemoved();
               iter.remove();
               this.markDraggingSessionsDirty();
            }
         } else {
            session.onRemoved();
            iter.remove();
            this.markDraggingSessionsDirty();
         }
      }

      if (this.draggingSessionsDirty) {
         this.sendDragSessionsToClients();
         this.draggingSessionsDirty = false;
      }
   }

   private void markDraggingSessionsDirty() {
      this.draggingSessionsDirty = true;
   }

   public void physicsTick(SubLevelPhysicsSystem physicsSystem) {
      for (PhysicsStaffServerHandler.DragSession session : this.draggingSessions.values()) {
         session.physicsTick(physicsSystem);
      }
   }

   public void toggleLock(UUID uuid) {
      ServerSubLevelContainer container = SubLevelContainer.getContainer(this.level);
      ServerSubLevel subLevel = (ServerSubLevel)container.getSubLevel(uuid);
      if (subLevel != null) {
         PhysicsStaffServerHandler.Lock existingLock = this.locks.get(uuid);
         if (existingLock != null) {
            this.locks.remove(uuid);
            existingLock.remove();
            this.setLocksDirty();
         } else {
            FixedConstraintHandle handle = addConstraint(container, subLevel);
            this.locks.put(uuid, new PhysicsStaffServerHandler.Lock(uuid, handle));
            this.setLocksDirty();
         }
      }
   }

   private void setLocksDirty() {
      this.method_78(true);
      this.sendLocksToClients();
   }

   private void sendLocksToClients() {
      VeilPacketManager.all(this.level.method_8503()).sendPacket(new class_8710[]{new PhysicsStaffLocksPacket(this.level.method_27983(), this.locks.keySet())});
   }

   private void sendDragSessionsToClients() {
      VeilPacketManager.all(this.level.method_8503()).sendPacket(new class_8710[]{makeSessionsPacket(this.level, this)});
   }

   @NotNull
   public class_2487 method_75(class_2487 tag, @NotNull class_7874 provider) {
      class_2499 tags = new class_2499();
      this.saveLocks(tags);
      tag.method_10566("simulated_physics_staff_lock_data", tags);
      return tag;
   }

   private void loadLocks(class_2499 list) {
      for (class_2520 tag : list) {
         UUID uuid = class_2512.method_25930(tag);
         this.locks.put(uuid, new PhysicsStaffServerHandler.Lock(uuid, null));
      }
   }

   private void saveLocks(class_2499 list) {
      list.addAll(this.locks.keySet().stream().map(class_2512::method_25929).toList());
   }

   public boolean isLocked(SubLevel subLevel) {
      PhysicsStaffServerHandler.Lock lock = this.locks.get(subLevel.getUniqueId());
      return lock != null && lock.handle != null && lock.handle.isValid();
   }

   @Internal
   public void applyLockIfNeeded(SubLevel subLevel) {
      PhysicsStaffServerHandler.Lock lock = this.locks.get(subLevel.getUniqueId());
      if (lock != null && (lock.handle == null || !lock.handle.isValid())) {
         ServerSubLevelContainer container = SubLevelContainer.getContainer(this.level);

         assert container != null;

         FixedConstraintHandle handle = addConstraint(container, (ServerSubLevel)subLevel);
         this.locks.put(lock.subLevel(), new PhysicsStaffServerHandler.Lock(lock.subLevel(), handle));
      }
   }

   public void removeLock(SubLevel subLevel) {
      PhysicsStaffServerHandler.Lock removedLock = this.locks.remove(subLevel.getUniqueId());
      if (removedLock != null) {
         removedLock.remove();
         this.setLocksDirty();
      }
   }

   public void drag(UUID playerUUID, UUID subLevelUUID, Vector3dc globalAnchor, Vector3dc localAnchor, Quaterniondc orientation) {
      class_1657 player = this.level.method_18470(playerUUID);
      if (player != null && PhysicsStaffItem.isHolding(player)) {
         if (isFinite(globalAnchor) && isFinite(localAnchor) && isFinite(orientation)) {
            double maxDistance = PhysicsStaffItem.RANGE + 1.0;
            if (!(globalAnchor.lengthSquared() > maxDistance * maxDistance)) {
               ServerSubLevelContainer container = SubLevelContainer.getContainer(this.level);
               SubLevel subLevel = container.getSubLevel(subLevelUUID);
               if (subLevel != null) {
                  if (subLevel.boundingBox().toMojang().method_49271(player.method_33571()) > maxDistance * maxDistance) {
                     this.stopDragging(playerUUID);
                     return;
                  }

                  this.removeLock(subLevel);
                  PhysicsStaffServerHandler.DragSession session = this.draggingSessions.get(playerUUID);
                  if (session == null) {
                     this.draggingSessions.put(playerUUID, session = new PhysicsStaffServerHandler.DragSession(playerUUID, (ServerSubLevel)subLevel));
                     this.markDraggingSessionsDirty();
                  }

                  session.playerRelativeGoal.set(globalAnchor);
                  session.plotAnchor.set(localAnchor);
                  session.orientation.set(orientation);
               }
            }
         }
      }
   }

   private static boolean isFinite(Vector3dc vector) {
      return Double.isFinite(vector.x()) && Double.isFinite(vector.y()) && Double.isFinite(vector.z());
   }

   private static boolean isFinite(Quaterniondc quaternion) {
      return Double.isFinite(quaternion.x()) && Double.isFinite(quaternion.y()) && Double.isFinite(quaternion.z()) && Double.isFinite(quaternion.w());
   }

   public void stopDragging(UUID playerUUID) {
      PhysicsStaffServerHandler.DragSession session = this.draggingSessions.remove(playerUUID);
      if (session != null) {
         this.markDraggingSessionsDirty();
         session.onRemoved();
      }
   }

   private static class DragSession {
      private final UUID playerUUID;
      private final Vector3d plotAnchor = new Vector3d();
      private final Vector3d playerRelativeGoal = new Vector3d();
      private final Vector3d localGoal = new Vector3d();
      private final Quaterniond orientation = new Quaterniond();
      private final ServerSubLevel subLevel;
      private boolean markedForRemoval = false;
      private PhysicsConstraintHandle constraint = null;

      private DragSession(UUID playerUUID, ServerSubLevel subLevel) {
         this.playerUUID = playerUUID;
         this.subLevel = subLevel;
      }

      private void tick() {
         if (this.subLevel.isRemoved()) {
            this.markForRemoval();
         }
      }

      private void physicsTick(SubLevelPhysicsSystem physicsSystem) {
         if (!this.subLevel.isRemoved()) {
            if (this.constraint != null) {
               this.constraint.remove();
               this.constraint = null;
            }

            this.attachConstraint(physicsSystem);
            class_1657 player = this.subLevel.getLevel().method_18470(this.playerUUID);
            SimPhysics config = SimConfigService.INSTANCE.server().physics;
            if (player != null && this.constraint != null) {
               float angularStiffness = config.physicsStaffAngularStiffness.getF();
               float angularDamping = config.physicsStaffAngularDamping.getF();
               float linearStiffness = config.physicsStaffLinearStiffness.getF();
               float linearDamping = config.physicsStaffLinearDamping.getF();

               for (ConstraintJointAxis angularAxis : ConstraintJointAxis.ANGULAR) {
                  this.constraint.setMotor(angularAxis, 0.0, angularStiffness, angularDamping, false, 0.0);
               }

               double partialTick = physicsSystem.getPartialPhysicsTick();
               double eyePosX = class_3532.method_16436(partialTick, player.field_6038, player.method_23317());
               double eyePosY = class_3532.method_16436(partialTick, player.field_5971, player.method_23318()) + player.method_5751();
               double eyePosZ = class_3532.method_16436(partialTick, player.field_5989, player.method_23321());
               this.localGoal.set(this.playerRelativeGoal).add(eyePosX, eyePosY, eyePosZ);
               this.orientation.transformInverse(this.localGoal);
               this.constraint.setMotor(ConstraintJointAxis.LINEAR_X, this.localGoal.x(), linearStiffness, linearDamping, false, 0.0);
               this.constraint.setMotor(ConstraintJointAxis.LINEAR_Y, this.localGoal.y(), linearStiffness, linearDamping, false, 0.0);
               this.constraint.setMotor(ConstraintJointAxis.LINEAR_Z, this.localGoal.z(), linearStiffness, linearDamping, false, 0.0);
            }
         }
      }

      private void attachConstraint(SubLevelPhysicsSystem physicsSystem) {
         PhysicsPipeline pipeline = physicsSystem.getPipeline();
         FreeConstraintConfiguration config = new FreeConstraintConfiguration(JOMLConversion.ZERO, this.plotAnchor, this.orientation);
         this.constraint = pipeline.addConstraint(null, this.subLevel, config);
      }

      public boolean isMarkedForRemoval() {
         return this.markedForRemoval;
      }

      public void markForRemoval() {
         this.markedForRemoval = true;
      }

      public void onRemoved() {
         if (this.constraint != null) {
            this.constraint.remove();
         }

         this.constraint = null;
      }
   }

   private record Lock(@NotNull UUID subLevel, @Nullable PhysicsConstraintHandle handle) {
      private void remove() {
         if (this.handle != null) {
            this.handle.remove();
         }
      }
   }
}
