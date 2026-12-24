package dev.simulated_team.simulated.content.blocks.rope;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BehaviourType;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import dev.ryanhcode.sable.sublevel.system.SubLevelTrackingSystem;
import dev.simulated_team.simulated.config.server.blocks.SimBlockConfigs;
import dev.simulated_team.simulated.content.blocks.rope.strand.client.ClientLevelRopeManager;
import dev.simulated_team.simulated.content.blocks.rope.strand.client.ClientRopePoint;
import dev.simulated_team.simulated.content.blocks.rope.strand.client.ClientRopeStrand;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.RopeAttachment;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.RopeAttachmentPoint;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.ServerLevelRopeManager;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.ServerRopeStrand;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.network.packets.rope.ClientboundRopeDataPacket;
import dev.simulated_team.simulated.network.packets.rope.ClientboundRopeStoppedPacket;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import foundry.veil.api.network.VeilPacketManager;
import foundry.veil.api.network.VeilPacketManager.PacketSink;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_1923;
import net.minecraft.class_1928;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2388;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2509;
import net.minecraft.class_2520;
import net.minecraft.class_2586;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_8710;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class RopeStrandHolderBehavior extends BlockEntityBehaviour {
   public static final BehaviourType<RopeStrandHolderBehavior> TYPE = new BehaviourType("rope_strand_holder");
   @Nullable
   private UUID attachedRopeID = null;
   private boolean strandOwner = false;
   @Nullable
   private ServerRopeStrand ownedServerStrand;
   private boolean queuedLevelAddition = false;
   @Nullable
   private ClientRopeStrand ownedClientStrand;
   public boolean renderAttached;
   private UUID fe$id;
   private int fe$tick;
   private List<?> fe$points;
   private class_2338 fe$start;
   private class_2338 fe$end;

   public RopeStrandHolderBehavior(SmartBlockEntity be) {
      super(be);
   }

   public void tick() {
      super.tick();
      if (this.ownedServerStrand != null) {
         if (this.queuedLevelAddition) {
            this.addServerStrand(this.ownedServerStrand);
            this.queuedLevelAddition = false;
         }

         SubLevelPhysicsSystem system = this.getPhysicsSystem();
         class_3218 level = system.getLevel();
         boolean attachmentsLoaded = this.ownedServerStrand.areAttachmentsLoaded(level);
         if (!this.ownedServerStrand.isActive() && attachmentsLoaded && system.getTicketManager().wouldBeLoaded(level, this.ownedServerStrand)) {
            system.addObject(this.ownedServerStrand);
         }

         if (this.ownedServerStrand.isActive()) {
            this.ownedServerStrand.updatePose();
         }

         this.tickStrandTrackingPlayers();
         this.destroyRopeIfAttachmentBroken();
         this.blockEntity.method_5431();
      }

      if (this.ownedClientStrand != null) {
         ClientLevelRopeManager.getOrCreate(this.getLevel()).addStrand(this.ownedClientStrand);
      }
   }

   private void tickStrandTrackingPlayers() {
      assert this.ownedServerStrand != null;

      if (this.ownedServerStrand.isActive()) {
         Set<UUID> alreadyTrackingPlayers = this.ownedServerStrand.getTrackingPlayers();
         Iterator<UUID> iter = alreadyTrackingPlayers.iterator();
         List<class_3222> players = this.getStrandTrackingPlayers();

         while (iter.hasNext()) {
            UUID uuid = iter.next();
            class_3222 player = (class_3222)this.getLevel().method_18470(uuid);
            if (player == null || !players.contains(player)) {
               iter.remove();
            }
         }

         for (class_3222 player : players) {
            UUID uuid = player.method_5667();
            if (alreadyTrackingPlayers.add(uuid)) {
               this.ownedServerStrand.updatePose();
               VeilPacketManager.player(player).sendPacket(new class_8710[]{this.makeUpdatePacket()});
            }
         }
      }
   }

   public PacketSink getStrandPacketSink() {
      List<class_3222> players = this.getStrandTrackingPlayers();
      return packet -> {
         for (class_3222 player : players) {
            player.field_13987.method_14364(packet);
         }
      };
   }

   public List<class_3222> getStrandTrackingPlayers() {
      class_3218 level = (class_3218)this.getLevel();
      if (level == null) {
         return List.of();
      } else {
         class_1923 chunk = new class_1923(this.getPos());
         return level.method_14178().field_17254.method_17210(chunk, false);
      }
   }

   @NotNull
   public ClientboundRopeDataPacket makeUpdatePacket() {
      ServerSubLevelContainer container = (ServerSubLevelContainer)SubLevelContainer.getContainer(this.getLevel());

      assert container != null;

      SubLevelTrackingSystem trackingSystem = container.trackingSystem();
      RopeAttachment startAttachment = this.ownedServerStrand.getAttachment(RopeAttachmentPoint.START);
      RopeAttachment endAttachment = this.ownedServerStrand.getAttachment(RopeAttachmentPoint.END);
      return new ClientboundRopeDataPacket(
         trackingSystem.getInterpolationTick(),
         this.blockEntity.method_11016(),
         this.ownedServerStrand.getUUID(),
         new ObjectArrayList(this.ownedServerStrand.getPoints()),
         startAttachment != null ? startAttachment.blockAttachment() : null,
         endAttachment != null ? endAttachment.blockAttachment() : null
      );
   }

   public ClientboundRopeStoppedPacket makeStopPacket() {
      return new ClientboundRopeStoppedPacket(this.blockEntity.method_11016());
   }

   private void destroyRopeIfAttachmentBroken() {
      ServerRopeStrand strand = this.ownedServerStrand;

      assert strand != null;

      class_3218 level = (class_3218)this.getLevel();
      if (strand.areAttachmentsLoaded(level)) {
         RopeAttachment endAttachment = strand.getAttachment(RopeAttachmentPoint.END);
         boolean tileDrops = level.method_8450().method_8355(class_1928.field_19392);
         if (endAttachment == null) {
            this.destroyRope(null, this.getAttachmentPoint(), tileDrops);
         } else {
            class_2338 blockAttachment = endAttachment.blockAttachment();
            class_2586 blockEntity = level.method_8321(blockAttachment);
            if (blockEntity == null) {
               this.destroyRope(null, blockAttachment.method_46558(), tileDrops);
            } else if (blockEntity instanceof SmartBlockEntity smartBlockEntity) {
               RopeStrandHolderBehavior holderBehavior = (RopeStrandHolderBehavior)smartBlockEntity.getBehaviour(TYPE);
               if (holderBehavior == null) {
                  this.destroyRope(null, blockAttachment.method_46558(), tileDrops);
               }
            } else {
               this.destroyRope(null, blockAttachment.method_46558(), tileDrops);
            }
         }
      }
   }

   public boolean createRope(RopeStrandHolderBehavior target, boolean dropItem) {
      if (target == this) {
         return false;
      } else if (target.attachedRopeID != null) {
         return false;
      } else {
         class_3218 level = (class_3218)this.getLevel();
         class_243 localRopeStart = this.getAttachmentPoint();
         class_243 localRopeTarget = target.getAttachmentPoint();
         SubLevel subLevelStart = Sable.HELPER.getContaining(level, localRopeStart);
         SubLevel subLevelTarget = Sable.HELPER.getContaining(level, localRopeTarget);
         class_243 ropeStart = Sable.HELPER.projectOutOfSubLevel(level, localRopeStart);
         class_243 ropeTarget = Sable.HELPER.projectOutOfSubLevel(level, localRopeTarget);
         SimBlockConfigs blockConfig = SimConfigService.INSTANCE.server().blocks;
         double maxRopeRange = (Double)blockConfig.maxRopeRange.get();
         if (!ropeTarget.method_24802(ropeStart, maxRopeRange)) {
            return false;
         } else {
            this.destroyRope(null, null, dropItem && level.method_8450().method_8355(class_1928.field_19392));
            double distance = ropeTarget.method_1022(ropeStart);
            int oneLongSegments = class_3532.method_15357(distance);
            int points = Math.max(1, oneLongSegments + 1);
            class_243 diff = ropeTarget.method_1020(ropeStart).method_1029();
            List<Vector3d> pointList = new ObjectArrayList();
            pointList.add(JOMLConversion.toJOML(ropeStart));
            double shortSegmentLength = distance - oneLongSegments;

            for (int i = 0; i < points; i++) {
               pointList.add(JOMLConversion.toJOML(ropeStart.method_1019(diff.method_1021(i + shortSegmentLength))));
            }

            ServerRopeStrand strand = new ServerRopeStrand(UUID.randomUUID(), pointList);
            strand.updateFirstSegmentExtension(shortSegmentLength);
            strand.addAttachment(
               level,
               RopeAttachmentPoint.START,
               new RopeAttachment(
                  RopeAttachmentPoint.START, Optional.ofNullable(subLevelStart).<UUID>map(SubLevel::getUniqueId).orElse(null), this.blockEntity.method_11016()
               )
            );
            strand.addAttachment(
               level,
               RopeAttachmentPoint.END,
               new RopeAttachment(
                  RopeAttachmentPoint.END, Optional.ofNullable(subLevelTarget).<UUID>map(SubLevel::getUniqueId).orElse(null), target.blockEntity.method_11016()
               )
            );
            this.strandOwner = true;
            this.attachedRopeID = strand.getUUID();
            target.strandOwner = false;
            target.attachedRopeID = strand.getUUID();
            this.addServerStrand(strand);
            this.blockEntity.notifyUpdate();
            target.blockEntity.notifyUpdate();
            return true;
         }
      }
   }

   @Nullable
   private class_1937 getLevel() {
      return this.blockEntity.method_10997();
   }

   public SubLevelPhysicsSystem getPhysicsSystem() {
      return SubLevelContainer.getContainer((class_3218)this.getLevel()).physicsSystem();
   }

   public void unload() {
      class_1937 level = this.getLevel();
      if (this.ownedServerStrand != null) {
         this.removeServerStrand(level);
      }

      if (level != null && level.field_9236) {
         this.removeClientStrand();
      }
   }

   private void removeServerStrand(class_1937 level) {
      if (this.ownedServerStrand.isActive()) {
         this.ownedServerStrand.updatePose();
      }

      this.getPhysicsSystem().removeObject(this.ownedServerStrand);
      ServerLevelRopeManager.getOrCreate(level).removeStrand(this.ownedServerStrand.getUUID());
      this.ownedServerStrand = null;
   }

   private void addServerStrand(ServerRopeStrand strand) {
      this.ownedServerStrand = strand;
      ServerLevelRopeManager.getOrCreate(this.getLevel()).addStrand(this.ownedServerStrand);
   }

   public void destroyRope(@Nullable class_3222 player, @Nullable class_243 ropeDropPos, boolean returnItem) {
      if (this.strandOwner && this.ownedServerStrand != null) {
         class_1937 level = this.getLevel();
         if (level != null) {
            ServerRopeStrand strand = this.getOwnedStrand();
            if (strand != null) {
               RopeAttachment target = strand.getAttachment(RopeAttachmentPoint.END);
               if (target != null) {
                  class_2338 targetBlockPos = target.blockAttachment();
                  if (level.method_8321(targetBlockPos) instanceof SmartBlockEntity be) {
                     RopeStrandHolderBehavior behaviour = (RopeStrandHolderBehavior)be.getBehaviour(TYPE);
                     if (behaviour != null) {
                        behaviour.detachRope();
                        behaviour.blockEntity.notifyUpdate();
                     }
                  }
               }

               List<Vector3d> points = strand.getPoints();
               Vector3d middlePointPos = new Vector3d((Vector3dc)points.get(points.size() / 2));
               if (returnItem) {
                  class_1799 stack = new class_1799((class_1935)SimItems.ROPE_COUPLING.get());
                  if (player != null) {
                     if (!player.method_56992() || !player.method_31548().method_7379(stack)) {
                        player.method_31548().method_7398(stack);
                     }
                  } else {
                     if (ropeDropPos != null) {
                        middlePointPos.set(ropeDropPos.field_1352, ropeDropPos.field_1351, ropeDropPos.field_1350);
                     }

                     level.method_8649(new class_1542(level, middlePointPos.x, middlePointPos.y, middlePointPos.z, stack));
                  }
               }

               for (Vector3d position : points) {
                  level.method_43128(null, position.x, position.y, position.z, class_3417.field_14983, class_3419.field_15245, 0.5F, 1.0F);
                  if (level instanceof class_3218 serverLevel) {
                     serverLevel.method_14199(
                        new class_2388(class_2398.field_11217, AllBlocks.ROPE.getDefaultState()), position.x, position.y, position.z, 10, 0.1, 0.1, 0.1, 0.1
                     );
                  }
               }
            }

            if (this.ownedServerStrand != null) {
               this.removeServerStrand(level);
            }

            this.attachedRopeID = null;
            this.strandOwner = false;
            this.blockEntity.notifyUpdate();
         }
      }
   }

   public class_243 getAttachmentPoint() {
      SmartBlockEntity be = this.blockEntity;
      return ((RopeStrandHolderBlockEntity)be).getAttachmentPoint(be.method_11016(), be.method_11010());
   }

   public class_243 getVisualAttachmentPoint() {
      SmartBlockEntity be = this.blockEntity;
      return ((RopeStrandHolderBlockEntity)be).getVisualAttachmentPoint(be.method_11016(), be.method_11010());
   }

   public BehaviourType<?> getType() {
      return TYPE;
   }

   @Nullable
   public ServerRopeStrand getOwnedStrand() {
      return this.ownedServerStrand;
   }

   @Nullable
   public ServerRopeStrand getAttachedStrand() {
      ServerLevelRopeManager manager = ServerLevelRopeManager.getOrCreate(this.getLevel());
      return manager != null && this.attachedRopeID != null ? manager.getStrand(this.attachedRopeID) : null;
   }

   public void write(class_2487 nbt, boolean clientPacket) {
      super.write(nbt, SimRegistryAccess.of(this.getWorld()), clientPacket);
      nbt.method_10556("OwnStrand", this.strandOwner);
      if (this.attachedRopeID != null) {
         nbt.method_25927("HasRopeAttached", this.attachedRopeID);
      }

      ServerRopeStrand strand = this.getOwnedStrand();
      if (strand != null && this.strandOwner && !clientPacket) {
         nbt.method_10566("Strand", (class_2520)ServerRopeStrand.CODEC.encodeStart(class_2509.field_11560, strand).getOrThrow());
      }
   }

   public void read(class_2487 nbt, boolean clientPacket) {
      super.read(nbt, SimRegistryAccess.of(this.getWorld()), clientPacket);
      this.strandOwner = nbt.method_10577("OwnStrand");
      if (nbt.method_10545("HasRopeAttached")) {
         this.attachedRopeID = nbt.method_25926("HasRopeAttached");
      } else {
         this.attachedRopeID = null;
      }

      if (clientPacket) {
         if (!this.strandOwner) {
            this.removeClientStrand();
         }
      } else if (nbt.method_10545("Strand")) {
         class_2487 strandNBT = nbt.method_10562("Strand");
         if (this.ownedServerStrand == null) {
            this.loadServerStrand(strandNBT);
         }
      }

      this.fe$sync(clientPacket);
   }

   private void removeClientStrand() {
      if (this.ownedClientStrand != null) {
         ClientLevelRopeManager.getOrCreate(this.getLevel()).removeStrand(this.ownedClientStrand.getUuid());
         this.ownedClientStrand = null;
      }
   }

   public void fe$apply(
      int interpolationTick, List<Vector3d> incomingPoints, UUID uuid, @Nullable class_2338 startAttachmentPos, @Nullable class_2338 endAttachmentPos
   ) {
      if (this.ownedClientStrand == null) {
         this.ownedClientStrand = new ClientRopeStrand(uuid);
      }

      ClientLevelRopeManager.getOrCreate(this.getLevel()).addStrand(this.ownedClientStrand);
      class_243 startAttachmentPoint = this.getAttachmentPoint(startAttachmentPos);
      class_243 endAttachmentPoint = this.getAttachmentPoint(endAttachmentPos);
      if (startAttachmentPoint != null) {
         this.ownedClientStrand.startAttachment = startAttachmentPoint;
      }

      if (endAttachmentPoint != null) {
         this.ownedClientStrand.endAttachment = endAttachmentPoint;
      }

      ObjectArrayList<ClientRopePoint> points = this.ownedClientStrand.getPoints();
      this.ownedClientStrand.setStopped(false);

      while (points.size() < incomingPoints.size()) {
         Vector3dc position = (Vector3dc)incomingPoints.get(incomingPoints.size() - points.size() - 1);
         points.addFirst(new ClientRopePoint(new Vector3d(position), new Vector3d(position), new ObjectArrayList()));
      }

      while (points.size() > incomingPoints.size()) {
         points.removeFirst();
      }

      for (int i = 0; i < incomingPoints.size(); i++) {
         Vector3d incomingPoint = incomingPoints.get(i);
         ((ClientRopePoint)points.get(i)).snapshots().add(new ClientRopePoint.Snapshot(interpolationTick, incomingPoint));
      }
   }

   private class_243 getAttachmentPoint(@Nullable class_2338 attachment) {
      if (attachment == null) {
         return null;
      } else if (this.getLevel().method_8321(attachment) instanceof SmartBlockEntity smartBlockEntity) {
         RopeStrandHolderBehavior holder = (RopeStrandHolderBehavior)smartBlockEntity.getBehaviour(TYPE);
         return holder == null ? null : holder.getAttachmentPoint();
      } else {
         return null;
      }
   }

   private class_243 getVisualAttachmentPoint(@Nullable class_2338 attachment) {
      if (attachment == null) {
         return null;
      } else if (this.getLevel().method_8321(attachment) instanceof SmartBlockEntity smartBlockEntity) {
         RopeStrandHolderBehavior holder = (RopeStrandHolderBehavior)smartBlockEntity.getBehaviour(TYPE);
         return holder == null ? null : holder.getVisualAttachmentPoint();
      } else {
         return null;
      }
   }

   private void loadServerStrand(class_2487 tag) {
      DataResult<Pair<ServerRopeStrand, class_2520>> result = ServerRopeStrand.CODEC.decode(class_2509.field_11560, tag);
      ServerRopeStrand strand = (ServerRopeStrand)((Pair)result.getOrThrow()).getFirst();
      this.ownedServerStrand = strand;
      this.queuedLevelAddition = true;
   }

   public void destroy() {
      ServerRopeStrand attachedStrand = this.getAttachedStrand();
      class_1937 level = this.getLevel();
      if (level != null && level.field_9236) {
         this.removeClientStrand();
      }

      boolean tileDrops = level.method_8450().method_8355(class_1928.field_19392);
      if (!this.strandOwner && attachedStrand != null) {
         RopeAttachment startAttachment = attachedStrand.getAttachment(RopeAttachmentPoint.START);
         class_2338 blockAttachment = startAttachment.blockAttachment();
         if (Objects.requireNonNull(level).method_8321(blockAttachment) instanceof SmartBlockEntity smartBlockEntity) {
            RopeStrandHolderBehavior holder = (RopeStrandHolderBehavior)smartBlockEntity.getBehaviour(TYPE);
            if (holder != null) {
               holder.destroyRope(null, this.getAttachmentPoint(), tileDrops);
               return;
            }
         }
      }

      this.destroyRope(null, this.getAttachmentPoint(), tileDrops);
   }

   public boolean isAttached() {
      return this.attachedRopeID != null;
   }

   public boolean ownsRope() {
      return this.strandOwner;
   }

   @Internal
   public void detachRope() {
      this.strandOwner = false;
      this.attachedRopeID = null;
      this.ownedServerStrand = null;
   }

   public ClientRopeStrand getClientStrand() {
      return this.ownedClientStrand;
   }

   public void giveFakeClientStrand(ClientRopeStrand strand) {
      this.strandOwner = true;
      this.ownedClientStrand = strand;
      this.attachedRopeID = strand.getUuid();
   }

   public void giveFakeClientStrand(UUID ropeUUID) {
      this.attachedRopeID = ropeUUID;
   }

   public void takeOwnedStrand(ServerRopeStrand ownedStrand) {
      this.ownedServerStrand = ownedStrand;
   }

   public void receiveClientStrandStopped() {
      if (this.ownedClientStrand != null) {
         this.ownedClientStrand.setStopped(true);
      }
   }

   public void read(class_2487 var1, class_7874 var2, boolean var3) {
      this.read(var1, var3);
   }

   public void write(class_2487 var1, class_7874 var2, boolean var3) {
      this.write(var1, var3);
   }

   public void receiveClientStrand(int var1, List<?> var2, UUID var3, class_2338 var4, class_2338 var5) {
      if (this.strandOwner && var3.equals(this.attachedRopeID)) {
         if (this.ownedClientStrand != null && !var3.equals(this.ownedClientStrand.getUuid())) {
            this.removeClientStrand();
         }

         this.fe$apply(var1, var2, var3, var4, var5);
      } else {
         this.fe$id = var3;
         this.fe$tick = var1;
         this.fe$points = var2;
         this.fe$start = var4;
         this.fe$end = var5;
      }
   }

   private void fe$sync(boolean var1) {
      if (var1) {
         if (this.ownedClientStrand != null && !this.ownedClientStrand.getUuid().equals(this.attachedRopeID)) {
            this.removeClientStrand();
         }

         if (this.fe$id != null && this.strandOwner && this.fe$id.equals(this.attachedRopeID)) {
            this.receiveClientStrand(this.fe$tick, this.fe$points, this.fe$id, this.fe$start, this.fe$end);
         }

         this.fe$id = null;
         this.fe$points = null;
         this.fe$start = null;
         this.fe$end = null;
      }
   }
}
