package dev.simulated_team.simulated.content.entities.diagram;

import com.simibubi.create.api.schematic.requirement.SpecialEntityItemRequirement;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import com.simibubi.create.content.schematics.requirement.ItemRequirement.ItemUseType;
import com.simibubi.create.foundation.entity.IEntityWithComplexSpawn;
import com.simibubi.create.foundation.networking.ISyncPersistentData;
import com.simibubi.create.foundation.utility.IInteractionChecker;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.physics.force.ForceGroup;
import dev.ryanhcode.sable.api.physics.force.ForceGroups;
import dev.ryanhcode.sable.api.physics.force.QueuedForceGroup;
import dev.ryanhcode.sable.api.physics.force.QueuedForceGroup.PointForce;
import dev.ryanhcode.sable.api.physics.mass.MassData;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.index.SimEntityTypes;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.index.SimStats;
import dev.simulated_team.simulated.network.packets.contraption_diagram.DiagramDataPacket;
import dev.simulated_team.simulated.network.packets.contraption_diagram.DiagramOpenPacket;
import dev.simulated_team.simulated.util.SimColors;
import foundry.veil.api.network.VeilPacketManager;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import javax.annotation.Nullable;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1530;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1928;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2312;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2509;
import net.minecraft.class_2520;
import net.minecraft.class_2540;
import net.minecraft.class_2596;
import net.minecraft.class_2602;
import net.minecraft.class_2604;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3231;
import net.minecraft.class_3417;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import net.minecraft.class_5321;
import net.minecraft.class_8710;
import net.minecraft.class_9129;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2945.class_9222;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class DiagramEntity extends class_1530 implements ISyncPersistentData, IInteractionChecker, SpecialEntityItemRequirement, IEntityWithComplexSpawn {
   private static final Map<class_5321<class_1937>, Map<ServerSubLevel, DiagramRecordingTicket>> queuedDiagramRecordings = new WeakHashMap<>();
   protected int size;
   protected class_2350 verticalOrientation;
   protected DiagramConfig config;

   public static DiagramEntity create(class_1299<? extends class_1530> entityType, class_1937 world) {
      return new DiagramEntity(entityType, world);
   }

   public DiagramEntity(class_1299<? extends class_1530> entityType, class_1937 level) {
      super(entityType, level);
      this.size = 1;
      this.config = DiagramConfig.makeDefault(this);
   }

   public DiagramEntity(class_1937 world, class_2338 pos, class_2350 facing, class_2350 verticalOrientation) {
      super((class_1299)SimEntityTypes.CONTRAPTION_DIAGRAM.get(), world, pos);

      for (int size = 3; size > 0; size--) {
         this.size = size;
         this.updateFacingWithBoundingBox(facing, verticalOrientation);
         if (this.method_6888()) {
            break;
         }
      }

      this.config = DiagramConfig.makeDefault(this);
   }

   public static void queueDiagramDataFor(SubLevel subLevel, class_3222 player) {
      if (subLevel instanceof ServerSubLevel serverSubLevel) {
         serverSubLevel.enableIndividualQueuedForcesTracking(true);
         Map<ServerSubLevel, DiagramRecordingTicket> map = queuedDiagramRecordings.get(serverSubLevel.getLevel().method_27983());
         DiagramRecordingTicket ticket = map != null ? map.get(serverSubLevel) : null;
         if (ticket != null && !ticket.isValid()) {
            queuedDiagramRecordings.remove(serverSubLevel);
            ticket = null;
         }

         if (ticket == null) {
            List<class_3222> players = new ObjectArrayList();
            ticket = new DiagramRecordingTicket(serverSubLevel, players);
            queuedDiagramRecordings.computeIfAbsent(serverSubLevel.getLevel().method_27983(), x -> new Object2ObjectOpenHashMap()).put(serverSubLevel, ticket);
         }

         List<class_3222> players = ticket.players();
         if (!players.contains(player)) {
            players.add(player);
         }
      }
   }

   public static void postPhysicsTick(class_1937 level) {
      Map<ServerSubLevel, DiagramRecordingTicket> map = queuedDiagramRecordings.get(level.method_27983());
      if (map != null) {
         Iterator<Entry<ServerSubLevel, DiagramRecordingTicket>> iter = map.entrySet().iterator();

         while (iter.hasNext()) {
            Entry<ServerSubLevel, DiagramRecordingTicket> entry = iter.next();
            ServerSubLevel subLevel = entry.getKey();
            DiagramRecordingTicket ticket = entry.getValue();
            if (!ticket.isValid()) {
               iter.remove();
               subLevel.enableIndividualQueuedForcesTracking(false);
            } else {
               DiagramDataPacket dataPacket = makeDiagramDataPacket(ticket.subLevel());

               for (class_3222 player : ticket.players()) {
                  VeilPacketManager.player(player).sendPacket(new class_8710[]{dataPacket});
               }

               subLevel.enableIndividualQueuedForcesTracking(false);
               iter.remove();
            }
         }
      }
   }

   private static DiagramDataPacket makeDiagramDataPacket(ServerSubLevel serverSubLevel) {
      MassData massTracker = serverSubLevel.getMassTracker();
      Object2ObjectMap<ForceGroup, List<PointForce>> sentForces = new Object2ObjectOpenHashMap();
      Object2ObjectMap<ForceGroup, QueuedForceGroup> queuedForceGroups = serverSubLevel.getQueuedForceGroups();
      class_3218 level = serverSubLevel.getLevel();
      SubLevelPhysicsSystem physicsSystem = SubLevelPhysicsSystem.get(level);
      double timeStep = 0.05 / physicsSystem.getConfig().substepsPerTick;
      if (queuedForceGroups != null) {
         ObjectIterator centerOfMass = queuedForceGroups.entrySet().iterator();

         while (centerOfMass.hasNext()) {
            Entry<ForceGroup, QueuedForceGroup> entry = (Entry<ForceGroup, QueuedForceGroup>)centerOfMass.next();
            ForceGroup key = entry.getKey();
            QueuedForceGroup value = entry.getValue();
            List<PointForce> pointForces = new ObjectArrayList();

            for (PointForce pointForce : value.getRecordedPointForces()) {
               Vector3dc force = new Vector3d(pointForce.force()).div(timeStep);
               pointForces.add(new PointForce(pointForce.point(), force));
            }

            if (!pointForces.isEmpty()) {
               sentForces.put(key, pointForces);
            }
         }
      }

      Vector3dc centerOfMass = serverSubLevel.getMassTracker().getCenterOfMass();
      Pose3d pose = serverSubLevel.logicalPose();
      Vector3d localGravity = pose.transformNormalInverse(DimensionPhysicsData.getGravity(level)).mul(serverSubLevel.getMassTracker().getMass());
      sentForces.put((ForceGroup)ForceGroups.GRAVITY.get(), List.of(new PointForce(new Vector3d(centerOfMass), localGravity)));
      return new DiagramDataPacket(sentForces, massTracker.getMass());
   }

   public void method_5650(class_5529 reason) {
      super.method_5650(reason);
   }

   public void method_5652(class_2487 tag) {
      tag.method_10567("Facing", (byte)this.field_7099.method_10146());
      tag.method_10567("Orientation", (byte)this.verticalOrientation.method_10146());
      tag.method_10569("Size", this.size);
      if (this.config != null) {
         tag.method_10566("Config", (class_2520)DiagramConfig.CODEC.encodeStart(class_2509.field_11560, this.config).getOrThrow());
      }

      super.method_5652(tag);
   }

   public void method_5749(class_2487 tag) {
      if (tag.method_10573("Facing", 99)) {
         this.field_7099 = class_2350.method_10143(tag.method_10571("Facing"));
         this.verticalOrientation = class_2350.method_10143(tag.method_10571("Orientation"));
         this.size = tag.method_10550("Size");
      } else {
         this.field_7099 = class_2350.field_11035;
         this.verticalOrientation = class_2350.field_11033;
         this.size = 1;
      }

      if (tag.method_10573("Config", 10)) {
         class_2487 configTag = tag.method_10562("Config");
         this.config = (DiagramConfig)DiagramConfig.CODEC.parse(class_2509.field_11560, configTag).getOrThrow();
      } else {
         this.config = DiagramConfig.makeDefault(this);
      }

      super.method_5749(tag);
      this.updateFacingWithBoundingBox(this.field_7099, this.verticalOrientation);
   }

   protected void updateFacingWithBoundingBox(class_2350 facing, class_2350 verticalOrientation) {
      Objects.requireNonNull(facing);
      this.field_7099 = facing;
      this.verticalOrientation = verticalOrientation;
      if (facing.method_10166().method_10179()) {
         this.method_36457(0.0F);
         this.method_36456(this.field_7099.method_10161() * 90);
      } else {
         this.method_36457(-90 * facing.method_10171().method_10181());
         this.method_36456(verticalOrientation.method_10166().method_10179() ? 180.0F + verticalOrientation.method_10144() : 0.0F);
      }

      this.field_6004 = this.method_36455();
      this.field_5982 = this.method_36454();
      this.method_6895();
   }

   public class_4048 method_18377(class_4050 pose) {
      return super.method_18377(pose).method_55685(0.0F);
   }

   protected class_238 method_59943(class_2338 blockPos, class_2350 direction) {
      class_243 pos = class_243.method_24954(this.method_59940())
         .method_1031(0.5, 0.5, 0.5)
         .method_1020(class_243.method_24954(direction.method_10163()).method_1021(0.46875));
      double d1 = pos.field_1352;
      double d2 = pos.field_1351;
      double d3 = pos.field_1350;
      this.method_23327(d1, d2, d3);
      class_2351 axis = direction.method_10166();
      if (this.size == 2) {
         pos = pos.method_1019(
               class_243.method_24954(axis.method_10179() ? direction.method_10160().method_10163() : this.verticalOrientation.method_10170().method_10163())
                  .method_1021(0.5)
            )
            .method_1019(
               class_243.method_24954(
                     axis.method_10179()
                        ? class_2350.field_11036.method_10163()
                        : (
                           direction == class_2350.field_11036
                              ? this.verticalOrientation.method_10163()
                              : this.verticalOrientation.method_10153().method_10163()
                        )
                  )
                  .method_1021(0.5)
            );
      }

      d1 = pos.field_1352;
      d2 = pos.field_1351;
      d3 = pos.field_1350;
      double d4 = this.getWidth();
      double d5 = this.getHeight();
      double d6 = this.getWidth();
      class_2351 direction$axis = this.field_7099.method_10166();
      switch (direction$axis) {
         case field_11048:
            d4 = 1.0;
            break;
         case field_11052:
            d5 = 1.0;
            break;
         case field_11051:
            d6 = 1.0;
      }

      d4 /= 32.0;
      d5 /= 32.0;
      d6 /= 32.0;
      return new class_238(d1 - d4, d2 - d5, d3 - d6, d1 + d4, d2 + d5, d3 + d6);
   }

   public void method_6895() {
      if (this.field_7099 != null && this.verticalOrientation != null) {
         this.method_5857(this.method_59943(this.field_51589, this.field_7099));
      }
   }

   public class_243 method_31166(float partialTicks) {
      return this.method_19538();
   }

   public boolean method_6888() {
      if (!this.method_37908().method_17892(this)) {
         return false;
      } else {
         int i = Math.max(1, this.getWidth() / 16);
         int j = Math.max(1, this.getHeight() / 16);
         class_2338 blockpos = this.field_51589.method_10093(this.field_7099.method_10153());
         class_2350 upDirection = this.field_7099.method_10166().method_10179()
            ? class_2350.field_11036
            : (this.field_7099 == class_2350.field_11036 ? this.verticalOrientation : this.verticalOrientation.method_10153());
         class_2350 newDirection = this.field_7099.method_10166().method_10178() ? this.verticalOrientation.method_10170() : this.field_7099.method_10160();
         class_2339 blockpos$mutable = new class_2339();

         for (int k = 0; k < i; k++) {
            for (int l = 0; l < j; l++) {
               int i1 = (i - 1) / -2;
               int j1 = (j - 1) / -2;
               blockpos$mutable.method_10101(blockpos).method_10104(newDirection, k + i1).method_10104(upDirection, l + j1);
               class_2680 blockstate = this.method_37908().method_8320(blockpos$mutable);
               if (!class_2248.method_20044(this.method_37908(), blockpos$mutable, this.field_7099)
                  && !blockstate.method_51367()
                  && !class_2312.method_9999(blockstate)) {
                  return false;
               }
            }
         }

         return this.method_37908().method_8333(this, this.method_5829(), field_7098).isEmpty();
      }
   }

   public int getWidth() {
      return 16 * this.size;
   }

   public int getHeight() {
      return 16 * this.size;
   }

   public void method_6889(@Nullable class_1297 p_110128_1_) {
      if (this.method_37908().method_8450().method_8355(class_1928.field_19393)) {
         this.method_5783(class_3417.field_14809, 1.0F, 1.0F);
         if (!(p_110128_1_ instanceof class_1657 playerentity && playerentity.method_31549().field_7477)) {
            this.method_5775(SimItems.CONTRAPTION_DIAGRAM.asStack());
         }
      }
   }

   public class_1799 method_31480() {
      return SimItems.CONTRAPTION_DIAGRAM.asStack();
   }

   public void method_6894() {
      this.method_5783(class_3417.field_14875, 1.0F, 1.0F);
   }

   protected void method_5693(class_9222 builder) {
   }

   public void method_5808(double x, double y, double z, float p_70012_7_, float p_70012_8_) {
      this.method_5814(x, y, z);
   }

   @Environment(EnvType.CLIENT)
   public void method_5759(double pX, double pY, double pZ, float pYRot, float pXRot, int pSteps) {
      class_2338 blockpos = this.field_51589
         .method_10081(class_2338.method_49637(pX - this.method_23317(), pY - this.method_23318(), pZ - this.method_23321()));
      this.method_5814(blockpos.method_10263(), blockpos.method_10264(), blockpos.method_10260());
   }

   public void method_5814(double pX, double pY, double pZ) {
      this.method_23327(pX, pY, pZ);
      super.method_5814(pX, pY, pZ);
   }

   public class_1269 method_5664(class_1657 player, class_243 vec, class_1268 hand) {
      if (this.method_37908().field_9236) {
         SubLevel subLevel = Sable.HELPER.getContaining(this);
         if (subLevel == null) {
            player.method_7353(SimLang.translate("contraption_diagram.cannot_use").color(SimColors.NUH_UH_RED).component(), true);
         }
      } else {
         SubLevel subLevel = Sable.HELPER.getContaining(this);
         if (subLevel != null) {
            queueDiagramDataFor(subLevel, (class_3222)player);
            VeilPacketManager.player((class_3222)player).sendPacket(new class_8710[]{new DiagramOpenPacket(this.method_5628(), this.config)});
            SimStats.INTERACT_WITH_CONTRAPTION_DIAGRAM.awardTo(player);
            SimAdvancements.MEASURE_ONCE_BUILD_TWICE.awardTo(player);
         }
      }

      return class_1269.field_5812;
   }

   public void onPersistentDataUpdated() {
   }

   public boolean canPlayerUse(class_1657 player) {
      class_238 box = this.method_5829();
      double dx = 0.0;
      if (box.field_1323 > player.method_23317()) {
         dx = box.field_1323 - player.method_23317();
      } else if (player.method_23317() > box.field_1320) {
         dx = player.method_23317() - box.field_1320;
      }

      double dy = 0.0;
      if (box.field_1322 > player.method_23318()) {
         dy = box.field_1322 - player.method_23318();
      } else if (player.method_23318() > box.field_1325) {
         dy = player.method_23318() - box.field_1325;
      }

      double dz = 0.0;
      if (box.field_1321 > player.method_23321()) {
         dz = box.field_1321 - player.method_23321();
      } else if (player.method_23321() > box.field_1324) {
         dz = player.method_23321() - box.field_1324;
      }

      return dx * dx + dy * dy + dz * dz <= 64.0;
   }

   public ItemRequirement getRequiredItems() {
      return new ItemRequirement(ItemUseType.CONSUME, (class_1792)SimItems.CONTRAPTION_DIAGRAM.get());
   }

   public void setConfig(DiagramConfig config) {
      this.config = config;
   }

   public class_2596<class_2602> method_18002(class_3231 serverEntity) {
      return new class_2604(this, serverEntity);
   }

   public void writeSpawnData(class_2540 buffer) {
      class_2487 compound = new class_2487();
      this.method_5652(compound);
      buffer.method_10794(compound);
   }

   public void readSpawnData(class_2540 buffer) {
      this.method_5749(buffer.method_10798());
   }

   public void writeSpawnData(class_9129 var1) {
      this.writeSpawnData((class_2540)var1);
   }

   public void readSpawnData(class_9129 var1) {
      this.readSpawnData((class_2540)var1);
   }
}
