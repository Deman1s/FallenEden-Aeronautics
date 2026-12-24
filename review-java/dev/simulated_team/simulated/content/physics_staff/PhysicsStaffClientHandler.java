package dev.simulated_team.simulated.content.physics_staff;

import com.mojang.blaze3d.systems.RenderSystem;
import com.simibubi.create.CreateClient;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.SimulatedClient;
import dev.simulated_team.simulated.config.client.items.SimItemConfigs;
import dev.simulated_team.simulated.index.SimKeys;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.network.packets.physics_staff.PhysicsStaffActionPacket;
import dev.simulated_team.simulated.network.packets.physics_staff.PhysicsStaffDragPacket;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.util.SimDistUtil;
import dev.simulated_team.simulated.util.click_interactions.InteractCallback;
import foundry.veil.api.network.VeilPacketManager;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.data.Pair;
import net.createmod.catnip.outliner.LineOutline;
import net.createmod.catnip.render.DefaultSuperRenderTypeBuffer;
import net.createmod.catnip.render.SuperRenderTypeBuffer;
import net.minecraft.class_1101;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_5321;
import net.minecraft.class_5819;
import net.minecraft.class_746;
import net.minecraft.class_8710;
import net.minecraft.class_239.class_240;
import org.jetbrains.annotations.Nullable;
import org.joml.AxisAngle4d;
import org.joml.Quaterniond;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class PhysicsStaffClientHandler {
   protected final Object2ObjectMap<UUID, PhysicsStaffClientHandler.PhysicsBeam> beams = new Object2ObjectOpenHashMap();
   private final Map<class_5321<class_1937>, List<UUID>> locks = new Object2ObjectOpenHashMap();
   private final Map<class_5321<class_1937>, Object2ObjectOpenHashMap<UUID, Vector3dc>> serverDragSessions = new Object2ObjectOpenHashMap();
   public float tilt = 0.0F;
   public float previousTilt = 0.0F;
   public float extension = 0.0F;
   public float previousExtension = 0.0F;
   public float targetExtension = 0.0F;
   public float cubeScale = 0.0F;
   public float previousCubeScale = 0.0F;
   public Quaternionf lastCubeOrientation = new Quaternionf();
   private PhysicsStaffClientHandler.State state = PhysicsStaffClientHandler.State.PASSIVE;
   private boolean holdingStaff;
   @Nullable
   private PhysicsStaffClientHandler.ClientDragSession dragSession;
   @Nullable
   private PhysicsStaffClientHandler.LoopingSoundInstance sound;

   public static class_243 getStaffFocusPos(class_1657 player, boolean mainHand, float pt) {
      class_310 minecraft = class_310.method_1551();
      class_4184 camera = minecraft.field_1773.method_19418();
      if (player.method_7340() && !camera.method_19333()) {
         return PhysicsStaffItemRenderer.getFirstPersonFocusPos(pt)
            .method_1019(player.method_30950(pt))
            .method_1031(0.0, class_3532.method_16439(pt, camera.field_18722, camera.field_18721), 0.0);
      } else {
         class_243 viewDirection = player.method_5631(0.0F, player.method_60951(pt));
         class_243 handDirection = player.method_5631(0.0F, player.method_60951(pt) + 90.0F);
         return player.method_30950(pt)
            .method_1031(0.0, 1.28, 0.0)
            .method_1019(viewDirection.method_1021(1.275))
            .method_1019(handDirection.method_1021(0.325 * (mainHand ? 1 : -1)));
      }
   }

   private static void spawnParticles(class_1268 hand, SubLevel subLevel, class_243 hitLocation, class_1937 level) {
      CreateClient.ZAPPER_RENDER_HANDLER.shoot(hand, subLevel.logicalPose().transformPosition(hitLocation));
      class_5819 random = level.method_8409();
      Supplier<Double> randomSpeed = () -> (random.method_43058() - 0.5) * 0.2F;

      for (int i = 0; i < 10; i++) {
         level.method_8406(
            class_2398.field_11207,
            hitLocation.field_1352,
            hitLocation.field_1351,
            hitLocation.field_1350,
            randomSpeed.get(),
            randomSpeed.get(),
            randomSpeed.get()
         );
      }
   }

   public void onItemPunched() {
      this.onItemUsed(PhysicsStaffAction.LOCK);
   }

   public void onItemUsed(PhysicsStaffAction action) {
      if (this.holdingStaff) {
         class_310 minecraft = class_310.method_1551();
         class_746 player = minecraft.field_1724;
         if (action == PhysicsStaffAction.START_DRAG && this.state == PhysicsStaffClientHandler.State.DRAGGING) {
            if (player != null) {
               player.method_43077(SimSoundEvents.STAFF_EXTINGUISH.event());
            }

            this.stopDragging();
         } else {
            class_1937 level = player.method_37908();
            class_1268 hand = class_1268.field_5808;
            if (this.dragSession != null && action == PhysicsStaffAction.LOCK) {
               class_243 hitLocation = JOMLConversion.toMojang(this.dragSession.dragLocalAnchor);
               this.lockSubLevel(this.dragSession.dragSubLevel, hitLocation, player, hand);
               spawnParticles(hand, this.dragSession.dragSubLevel, hitLocation, level);
               if (this.state == PhysicsStaffClientHandler.State.DRAGGING) {
                  this.stopDragging();
               }

               this.state = PhysicsStaffClientHandler.State.LOCKING;
            } else {
               class_239 hit = player.method_5745(PhysicsStaffItem.RANGE, 1.0F, false);
               if (hit instanceof class_3965 blockHitResult && blockHitResult.method_17783() != class_240.field_1333) {
                  class_243 hitLocation = hit.method_17784();
                  SubLevel subLevel = Sable.HELPER.getContainingClient(hitLocation);
                  if (subLevel == null) {
                     this.state = PhysicsStaffClientHandler.State.OPENING;
                  } else {
                     if (action == PhysicsStaffAction.START_DRAG) {
                        if (this.state == PhysicsStaffClientHandler.State.DRAGGING) {
                           this.stopDragging();
                        }

                        this.startDraggingSubLevel(subLevel, blockHitResult.method_17777(), player, hand);
                        this.state = PhysicsStaffClientHandler.State.DRAGGING;
                     }

                     if (action == PhysicsStaffAction.LOCK) {
                        this.lockSubLevel(subLevel, hitLocation, player, hand);
                        if (this.state == PhysicsStaffClientHandler.State.DRAGGING) {
                           this.stopDragging();
                        }

                        class_243 focusPos = getStaffFocusPos(player, hand == class_1268.field_5808, 1.0F);
                        this.updateBeam(level, player.method_5667(), focusPos, hitLocation);
                        this.state = PhysicsStaffClientHandler.State.LOCKING;
                     }

                     spawnParticles(hand, subLevel, hitLocation, level);
                  }
               } else {
                  this.state = PhysicsStaffClientHandler.State.OPENING;
               }
            }
         }
      }
   }

   private void startDraggingSubLevel(SubLevel subLevel, class_2338 blockPos, class_746 player, class_1268 hand) {
      Vector3d localAnchor = JOMLConversion.atCenterOf(blockPos);
      this.dragSession = new PhysicsStaffClientHandler.ClientDragSession(
         subLevel,
         localAnchor,
         new Quaterniond(subLevel.logicalPose().orientation()),
         this.clampDistance(player.method_33571().method_1022(subLevel.logicalPose().transformPosition(JOMLConversion.toMojang(localAnchor))))
      );
      class_3414 soundEvent = this.isLocked(subLevel) ? SimSoundEvents.STAFF_UNLOCK.event() : SimSoundEvents.STAFF_IGNITE.event();
      player.method_43077(soundEvent);
   }

   private void lockSubLevel(SubLevel subLevel, class_243 hitLocation, class_746 player, class_1268 hand) {
      VeilPacketManager.server()
         .sendPacket(new class_8710[]{new PhysicsStaffActionPacket(PhysicsStaffAction.LOCK, subLevel.getUniqueId(), JOMLConversion.toJOML(hitLocation))});
      class_3414 soundEvent = this.isLocked(subLevel) ? SimSoundEvents.STAFF_UNLOCK.event() : SimSoundEvents.STAFF_LOCK.event();
      player.method_43077(soundEvent);
   }

   private boolean isLocked(SubLevel subLevel) {
      List<UUID> locks = this.locks.get(subLevel.getLevel().method_27983());
      return locks.contains(subLevel.getUniqueId());
   }

   public void tick() {
      class_1657 player = SimDistUtil.getClientPlayer();
      if (player == null) {
         this.reset();
      } else {
         this.holdingStaff = PhysicsStaffItem.isHolding(player);
         if (!this.holdingStaff) {
            this.state = PhysicsStaffClientHandler.State.PASSIVE;
            this.dragSession = null;
         }

         switch (this.state) {
            case PASSIVE:
               if (this.sound != null) {
                  this.sound.setVolume(0.0F);
               }
               break;
            case LOCKING:
            case OPENING:
               if (this.extension > 0.97) {
                  this.state = PhysicsStaffClientHandler.State.PASSIVE;
               }
               break;
            case DRAGGING:
               assert this.dragSession != null;

               SubLevel draggingSubLevel = this.dragSession.dragSubLevel;
               if (draggingSubLevel != null && draggingSubLevel.isRemoved()) {
                  this.stopDragging();
               } else {
                  class_243 focusPos = getStaffFocusPos(player, player.method_6047().method_7909() instanceof PhysicsStaffItem, 1.0F);
                  this.updateBeam(player.method_37908(), player.method_5667(), focusPos, JOMLConversion.toMojang(this.dragSession.dragLocalAnchor));
                  this.sendDraggingData(player);
                  if (this.sound == null) {
                     this.sound = new PhysicsStaffClientHandler.LoopingSoundInstance(
                        (class_746)player, SimSoundEvents.STAFF_IDLE.event(), player.method_37908().method_8409()
                     );
                  }

                  if (!class_310.method_1551().method_1483().method_4877(this.sound)) {
                     class_310.method_1551().method_1483().method_4873(this.sound);
                  }

                  this.sound.setVolume(1.0F);
               }
         }

         Object2ObjectOpenHashMap<UUID, Vector3dc> sessions = this.serverDragSessions.get(player.method_37908().method_27983());
         if (sessions != null) {
            ObjectIterator var11 = sessions.entrySet().iterator();

            while (var11.hasNext()) {
               Entry<UUID, Vector3dc> draggingEntry = (Entry<UUID, Vector3dc>)var11.next();
               if (!draggingEntry.getKey().equals(player.method_5667())) {
                  UUID playerId = draggingEntry.getKey();
                  Vector3dc localAnchor = draggingEntry.getValue();
                  SubLevel draggingSubLevel = Sable.HELPER.getContaining(player.method_37908(), localAnchor);
                  if (draggingSubLevel != null) {
                     class_1657 otherPlayer = player.method_37908().method_18470(playerId);
                     if (otherPlayer != null) {
                        class_243 focusPosx = getStaffFocusPos(otherPlayer, otherPlayer.method_6047().method_7909() instanceof PhysicsStaffItem, 1.0F);
                        this.updateBeam(player.method_37908(), playerId, focusPosx, JOMLConversion.toMojang(localAnchor));
                     }
                  }
               }
            }
         }

         boolean isUsing = this.state != PhysicsStaffClientHandler.State.PASSIVE;
         this.targetExtension = isUsing ? 1.0F : 0.0F;
         float targetCubeScale = isUsing && this.state != PhysicsStaffClientHandler.State.OPENING ? 1.0F : 0.0F;
         this.previousExtension = this.extension;
         this.extension = class_3532.method_16439(0.65F, this.extension, this.targetExtension);
         this.previousCubeScale = this.cubeScale;
         this.cubeScale = class_3532.method_16439(0.65F, this.cubeScale, targetCubeScale);
         this.previousTilt = this.tilt;
         this.tilt = class_3532.method_16439(0.65F, this.tilt, this.state == PhysicsStaffClientHandler.State.DRAGGING ? 1.0F : 0.0F);
         this.beams.values().removeIf(beam -> beam.intensity < 0.4F);
         if (!this.beams.isEmpty()) {
            this.beams.forEach((uuid, beam) -> {
               beam.previousStart = beam.start;
               beam.previousEnd = beam.end;
               beam.start = beam.serverStart;
               beam.end = beam.serverEnd;
               beam.intensity *= 0.6F;
               beam.update();
            });
         }
      }
   }

   private void reset() {
      this.tilt = 0.0F;
      this.previousTilt = 0.0F;
      this.extension = 0.0F;
      this.previousExtension = 0.0F;
      this.targetExtension = 0.0F;
      this.lastCubeOrientation.identity();
      this.state = PhysicsStaffClientHandler.State.PASSIVE;
      this.holdingStaff = false;
      this.dragSession = null;
      this.sound = null;
   }

   private void sendDraggingData(class_1657 player) {
      PhysicsStaffClientHandler.ClientDragSession session = this.dragSession;

      assert session != null;

      class_243 goalPosition = player.method_5720().method_1021(session.distance);
      VeilPacketManager.server()
         .sendPacket(
            new class_8710[]{
               new PhysicsStaffDragPacket(
                  session.dragSubLevel.getUniqueId(), JOMLConversion.toJOML(goalPosition), session.dragLocalAnchor, session.dragOrientation
               )
            }
         );
   }

   private void stopDragging() {
      PhysicsStaffClientHandler.ClientDragSession session = this.dragSession;

      assert session != null;

      VeilPacketManager.server()
         .sendPacket(new class_8710[]{new PhysicsStaffActionPacket(PhysicsStaffAction.STOP_DRAG, session.dragSubLevel.getUniqueId(), session.dragLocalAnchor)});
      this.dragSession = null;
      this.state = PhysicsStaffClientHandler.State.PASSIVE;
      class_746 player = class_310.method_1551().field_1724;
      if (player != null) {
         this.beams.remove(player.method_5667());
      }
   }

   public void onRender(class_4587 ms) {
      SuperRenderTypeBuffer buffer = DefaultSuperRenderTypeBuffer.getInstance();
      float pt = AnimationTickHolder.getPartialTicks();
      class_310 client = class_310.method_1551();
      class_243 camera = client.field_1773.method_19418().method_19326();
      this.beams.forEach((uuid, beam) -> {
         class_1657 player = client.field_1687.method_18470(uuid);
         if (player != null) {
            boolean mainHand = true;
            if (!(player.method_6047().method_7909() instanceof PhysicsStaffItem) && player.method_6079().method_7909() instanceof PhysicsStaffItem) {
               mainHand = false;
            }

            class_243 focusPos = getStaffFocusPos(player, mainHand, pt);
            class_243 interpolatedBeamEnd = beam.previousEnd.method_35590(beam.end, pt);
            ClientSubLevel subLevel = Sable.HELPER.getContainingClient(interpolatedBeamEnd);
            if (subLevel == null) {
               return;
            }

            interpolatedBeamEnd = subLevel.renderPose(pt).transformPosition(interpolatedBeamEnd);
            beam.render(focusPos, interpolatedBeamEnd, ms, buffer, camera, pt);
         }
      });
      buffer.draw();
      RenderSystem.enableCull();
   }

   public void updateBeam(class_1937 level, UUID uuid, class_243 start, class_243 end) {
      PhysicsStaffClientHandler.PhysicsBeam beam = (PhysicsStaffClientHandler.PhysicsBeam)this.beams.get(uuid);
      if (beam == null) {
         this.beams.put(uuid, new PhysicsStaffClientHandler.PhysicsBeam(start, end, Math.sqrt(Sable.HELPER.distanceSquaredWithSubLevels(level, start, end))));
      } else {
         beam.serverStart = start;
         beam.serverEnd = end;
         beam.intensity = 1.0F;
      }
   }

   public void setLocks(class_5321<class_1937> dimension, List<UUID> locks) {
      this.locks.put(dimension, locks);
   }

   protected List<UUID> getLocks(class_1937 level) {
      return this.locks.computeIfAbsent(level.method_27983(), key -> new ObjectArrayList());
   }

   public PhysicsStaffClientHandler.ClientDragSession getDragSession() {
      return this.dragSession;
   }

   public void setServerDragSessions(class_5321<class_1937> dimension, List<Pair<UUID, Vector3d>> newSessions) {
      Object2ObjectOpenHashMap<UUID, Vector3dc> dragSessions = this.serverDragSessions.computeIfAbsent(dimension, x -> new Object2ObjectOpenHashMap());
      dragSessions.clear();

      for (Pair<UUID, Vector3d> pair : newSessions) {
         dragSessions.put((UUID)pair.getFirst(), (Vector3dc)pair.getSecond());
      }
   }

   private double clampDistance(double distance) {
      return Math.clamp(distance, 2.0, (double)PhysicsStaffItem.RANGE);
   }

   private boolean isRotating() {
      return this.holdingStaff && this.dragSession != null && SimKeys.ROTATE_MODE.isPressed();
   }

   public static final class ClientDragSession {
      private final SubLevel dragSubLevel;
      private final Vector3dc dragLocalAnchor;
      private final Quaterniond dragOrientation;
      private double distance;

      public ClientDragSession(SubLevel dragSubLevel, Vector3dc dragLocalAnchor, Quaterniond dragOrientation, double distance) {
         this.dragSubLevel = dragSubLevel;
         this.dragLocalAnchor = dragLocalAnchor;
         this.dragOrientation = dragOrientation;
         this.distance = distance;
      }

      public SubLevel dragSubLevel() {
         return this.dragSubLevel;
      }

      public Vector3dc dragLocalAnchor() {
         return this.dragLocalAnchor;
      }

      public Quaterniond dragOrientation() {
         return this.dragOrientation;
      }

      public double distance() {
         return this.distance;
      }

      public void setDistance(double distance) {
         this.distance = distance;
      }

      @Override
      public String toString() {
         return "ClientDragSession[dragSubLevel="
            + this.dragSubLevel
            + ", dragLocalAnchor="
            + this.dragLocalAnchor
            + ", dragOrientation="
            + this.dragOrientation
            + ", distance="
            + this.distance
            + "]";
      }
   }

   public static class LoopingSoundInstance extends class_1101 {
      private final class_746 player;

      protected LoopingSoundInstance(class_746 player, class_3414 event, class_5819 random) {
         super(event, class_3419.field_15248, random);
         this.player = player;
      }

      public void setVolume(float volume) {
         this.field_5442 = volume;
      }

      public void setPitch(float pitch) {
         this.field_5441 = pitch;
      }

      public double method_4784() {
         return this.player.method_19538().method_10216();
      }

      public double method_4779() {
         return this.player.method_19538().method_10214();
      }

      public double method_4778() {
         return this.player.method_19538().method_10215();
      }

      public void method_16896() {
      }
   }

   public static class PhysicsBeam {
      private static final float TARGET_SPACING = 1.5F;
      private static final int MIN_POINTS = 8;
      private final LineOutline line;
      private final double targetNodeRadius = 0.2;
      private final List<PhysicsStaffClientHandler.PhysicsBeam.BeamNode> nodes = new ObjectArrayList();
      protected float extension;
      protected float previousExtension;
      protected float cubeScale;
      protected float previousCubeScale;
      private float intensity;
      private class_243 start;
      private class_243 end;
      private class_243 previousStart;
      private class_243 previousEnd;
      private class_243 serverStart;
      private class_243 serverEnd;
      private double length;
      private double currentNodeRadius = 0.0;

      public PhysicsBeam(class_243 start, class_243 end, double length) {
         this.start = start;
         this.previousStart = start;
         this.serverStart = start;
         this.end = end;
         this.previousEnd = end;
         this.serverEnd = end;
         this.intensity = 1.0F;
         this.line = new LineOutline();
         this.line.getParams().colored(16777215).disableLineNormals().lineWidth(0.0375F);
         this.length = length;
         this.extension = 0.0F;
         this.update();
      }

      private void update() {
         double scaledLength = this.length / 1.5;
         double targetCount = 64.0 / (scaledLength + 8.0) + scaledLength;
         if (!(targetCount > 4096.0)) {
            this.currentNodeRadius = 0.2 * Math.sqrt(scaledLength / targetCount);

            while (this.nodes.size() < targetCount - 0.7) {
               this.nodes.add(new PhysicsStaffClientHandler.PhysicsBeam.BeamNode());
            }

            while (this.nodes.size() > targetCount + 0.7) {
               this.nodes.remove(0);
            }

            for (int i = 1; i < this.nodes.size() - 1; i++) {
               this.nodes.get(i).update();
            }

            this.previousExtension = this.extension;
            this.previousCubeScale = this.cubeScale;
            if (this.intensity < 0.4) {
               this.extension = class_3532.method_16439(0.5F, this.extension, 0.0F);
            } else {
               this.extension = class_3532.method_16439(0.5F, this.extension, 1.0F);
            }

            this.cubeScale = this.extension;
         }
      }

      private void render(class_243 start, class_243 end, class_4587 ms, SuperRenderTypeBuffer buffer, class_243 camera, float pt) {
         class_243 relative = end.method_1020(start);
         this.length = relative.method_1033();
         class_243 lastPos = start;

         for (int i = 1; i < this.nodes.size(); i++) {
            class_243 offset = this.nodes.get(i).previousPosition.method_35590(this.nodes.get(i).position, pt);
            class_243 currentPos = start.method_1019(relative.method_1021((float)i / this.nodes.size()).method_1019(offset.method_1021(this.currentNodeRadius)));
            this.line.set(lastPos, currentPos).render(ms, buffer, camera, pt);
            lastPos = currentPos;
         }
      }

      private static class BeamNode {
         class_243 position = new class_243(0.0, 0.0, 0.0);
         class_243 previousPosition = new class_243(0.0, 0.0, 0.0);

         void update() {
            class_5819 random = class_310.method_1551().field_1687.field_9229;
            this.previousPosition = this.position;
            this.position = this.position.method_49272(random, 3.0F).method_1021(0.5);
         }
      }
   }

   public static class PhysicsStaffMouseHandler implements InteractCallback {
      @Override
      public InteractCallback.Result onAttack(int modifiers, int action, class_304 leftKey) {
         if (SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER.holdingStaff && action == 1) {
            SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER.onItemPunched();
            return new InteractCallback.Result(true);
         } else {
            return InteractCallback.super.onAttack(modifiers, action, leftKey);
         }
      }

      @Override
      public InteractCallback.Result onUse(int modifiers, int action, class_304 rightKey) {
         if (SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER.holdingStaff && action == 1) {
            SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER.onItemUsed(PhysicsStaffAction.START_DRAG);
            return new InteractCallback.Result(true);
         } else {
            return InteractCallback.super.onUse(modifiers, action, rightKey);
         }
      }

      @Override
      public InteractCallback.Result onMouseMove(double yaw, double pitch) {
         class_310 mc = class_310.method_1551();
         PhysicsStaffClientHandler handler = SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER;
         if (handler.isRotating()) {
            assert handler.dragSession != null;

            assert mc.field_1724 != null;

            class_243 axis = mc.field_1724.method_5631(0.0F, mc.field_1724.method_36454() - 90.0F);
            Quaterniond orientation = handler.dragSession.dragOrientation();
            SimItemConfigs config = SimConfigService.INSTANCE.client().itemConfig;
            double rotationSensitivity = (Double)config.physicsStaffRotateSensitivity.get();
            double yawChange = Math.toRadians(yaw) * rotationSensitivity;
            orientation.rotateLocalY(yawChange);
            orientation.premul(
               new Quaterniond(new AxisAngle4d(Math.toRadians(-pitch) * rotationSensitivity, axis.field_1352, axis.field_1351, axis.field_1350))
            );
            return new InteractCallback.Result(true);
         } else {
            return InteractCallback.super.onMouseMove(yaw, pitch);
         }
      }

      @Override
      public InteractCallback.Result onScroll(double deltaX, double deltaY) {
         PhysicsStaffClientHandler handler = SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER;
         PhysicsStaffClientHandler.ClientDragSession dragSession = handler.dragSession;
         SimItemConfigs config = SimConfigService.INSTANCE.client().itemConfig;
         double scrollSensitivity = (Double)config.physicsStaffScrollSensitivity.get();
         if (handler.holdingStaff && dragSession != null) {
            double currentDistance = dragSession.distance;
            boolean sprint = class_310.method_1551().field_1690.field_1867.method_1434();
            double sensMultiplier = class_3532.method_15350(Math.pow(currentDistance / 10.0, 0.5), 1.0, 5.0) * (sprint ? 4 : 1);
            dragSession.setDistance(handler.clampDistance(currentDistance + deltaY * scrollSensitivity * sensMultiplier));
            return new InteractCallback.Result(true);
         } else {
            return InteractCallback.super.onScroll(deltaX, deltaY);
         }
      }
   }

   private static enum State {
      PASSIVE,
      LOCKING,
      DRAGGING,
      OPENING;
   }
}
