package dev.simulated_team.simulated.content.blocks.docking_connector;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.physics.constraint.FixedConstraintConfiguration;
import dev.ryanhcode.sable.api.physics.constraint.FixedConstraintHandle;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import dev.simulated_team.simulated.content.blocks.redstone_magnet.MagnetBehaviour;
import dev.simulated_team.simulated.content.blocks.redstone_magnet.MagnetMap;
import dev.simulated_team.simulated.content.blocks.redstone_magnet.MagnetPair;
import dev.simulated_team.simulated.content.blocks.redstone_magnet.MagnetPairIdentifier;
import dev.simulated_team.simulated.content.blocks.redstone_magnet.RedstoneMagnetBlock;
import dev.simulated_team.simulated.content.blocks.redstone_magnet.SimMagnet;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.multiloader.inventory.AbstractContainer;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.util.SimMathUtils;
import dev.simulated_team.simulated.util.SimMovementContext;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.minecraft.class_1606;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2480;
import net.minecraft.class_2487;
import net.minecraft.class_2512;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3218;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_3829;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Quaternionfc;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class DockingConnectorBlockEntity extends SmartBlockEntity implements SimMagnet, BlockEntitySubLevelActor, class_3829 {
   public static MagnetMap<DockingConnectorBlockEntity> MAGNET_CONTROLLER = new MagnetMap();
   public boolean powered;
   public LerpedFloat extension = LerpedFloat.linear().chase(0.0, 0.1, Chaser.LINEAR);
   public LerpedFloat feet = LerpedFloat.linear().chase(0.0, 0.15, Chaser.LINEAR);
   public DockingConnectorSoloInventory inventory;
   public DockingConnectorTank tank;
   public DockingConnectorBattery battery;
   public class_2338 otherConnectorPosition = null;
   public UUID otherConnectorSubLevelId = null;
   protected DockingConnectorBlockEntity.DockingConnectorState state = DockingConnectorBlockEntity.DockingConnectorState.UNPOWERED;
   protected boolean virtualLock = false;
   protected double closestPairDistance = 0.0;
   private MagnetBehaviour magnetBehaviour;
   private FixedConstraintHandle constraintHandle;
   private DockingConnectorBlockEntity.ConstraintSmoother constraintSmoother = null;

   public DockingConnectorBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.inventory = new DockingConnectorSoloInventory();
      this.tank = new DockingConnectorTank(this);
      this.battery = new DockingConnectorBattery(
         (Integer)SimConfigService.INSTANCE.server().blocks.dockingConnectorFECapacity.get(),
         (Integer)SimConfigService.INSTANCE.server().blocks.dockingConnectorFEThroughput.get()
      );
   }

   @Nullable
   public DockingConnectorBlockEntity getOtherConnector() {
      if (this.otherConnectorPosition == null) {
         return null;
      } else {
         return this.field_11863.method_8321(this.otherConnectorPosition) instanceof DockingConnectorBlockEntity be ? be : null;
      }
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      this.magnetBehaviour = new MagnetBehaviour(this, MAGNET_CONTROLLER);
      behaviours.add(this.magnetBehaviour);
   }

   public void initialize() {
      super.initialize();
      DockingConnectorBlockEntity otherConnector = this.getOtherConnector();
      if (otherConnector != null && this.constraintHandle == null && otherConnector.constraintHandle == null) {
         MagnetMap<DockingConnectorBlockEntity> controller = MAGNET_CONTROLLER;
         if (controller.getPair(this.field_11863, this.method_11016(), this.otherConnectorPosition) == null) {
            controller.tryAddPair(this.field_11863, this.method_11016(), this.otherConnectorPosition, DockingConnectorPair::new);
            DockingConnectorPair pair = (DockingConnectorPair)controller.getPair(this.field_11863, this.method_11016(), this.otherConnectorPosition);
            if (pair != null) {
               pair.dock(true);
               this.notifyUpdate();
            }
         }
      }
   }

   public void tick() {
      super.tick();
      class_2680 state = this.method_11010();
      class_2350 direction = (class_2350)state.method_11654(class_2741.field_12525);
      class_2338 pos = this.method_11016();
      class_2338 frontPos = pos.method_10093(direction);
      class_2680 frontState = this.field_11863.method_8320(frontPos);
      this.powered = (Boolean)state.method_11654(class_2741.field_12484);
      if (!frontState.method_26215()
         && (
            !frontState.method_27852((class_2248)SimBlocks.PAIRED_DOCKING_CONNECTOR.get())
               || ((class_2350)frontState.method_11654(class_2741.field_12525)).method_10153() != direction
         )) {
         this.powered = false;
      }

      if (!this.field_11863.method_8608() && this.isExtended()) {
         this.searchForPairs();
         if (!frontState.method_27852((class_2248)SimBlocks.PAIRED_DOCKING_CONNECTOR.get())) {
            this.field_11863
               .method_8652(
                  frontPos,
                  (class_2680)((PairedDockingConnectorBlock)SimBlocks.PAIRED_DOCKING_CONNECTOR.get())
                     .method_9564()
                     .method_11657(class_2741.field_12525, direction.method_10153()),
                  3
               );
         }
      }

      if (this.otherConnectorPosition != null
         && !this.field_11863.field_9236
         && !(
            this.field_11863.method_8321(this.otherConnectorPosition) instanceof DockingConnectorBlockEntity be
               && Objects.equals(be.otherConnectorPosition, this.method_11016())
         )) {
         this.unDock();
         this.state = DockingConnectorBlockEntity.DockingConnectorState.EXTENDED;
         this.sendData();
      }

      float previousExtensionTarget = this.extension.getChaseTarget();
      this.extension.updateChaseTarget(this.powered ? 1.0F : 0.0F);
      if (this.extension.getChaseTarget() != previousExtensionTarget) {
         if (this.field_11863.method_8608()) {
            this.field_11863
               .method_8486(
                  pos.method_10263() + 0.5,
                  pos.method_10264() + 0.5,
                  pos.method_10260() + 0.5,
                  this.powered ? SimSoundEvents.DOCKING_CONNECTOR_EXTENDS.event() : SimSoundEvents.DOCKING_CONNECTOR_RETRACTS.event(),
                  class_3419.field_15245,
                  0.75F,
                  1.0F,
                  false
               );
         } else if (!this.powered && frontState.method_27852((class_2248)SimBlocks.PAIRED_DOCKING_CONNECTOR.get())) {
            this.field_11863.method_8652(frontPos, class_2246.field_10124.method_9564(), 3);
         }
      }

      boolean wasFullyExtended = this.extension.getValue() == 1.0;
      this.extension.tickChaser();
      boolean isFullyExtended = this.extension.getValue() == 1.0;
      if (wasFullyExtended != isFullyExtended) {
         this.field_11863.method_8652(this.method_11016(), (class_2680)this.method_11010().method_11657(DockingConnectorBlock.EXTENDED, isFullyExtended), 6);
      }

      float previousFeetValue = this.feet.getValue();
      this.feet.updateChaseTarget(!this.hasOtherConnector() && !this.virtualLock ? 0.0F : 1.0F);
      this.feet.tickChaser();
      this.updateState();
   }

   public void lazyTick() {
      super.lazyTick();
      if (this.state == DockingConnectorBlockEntity.DockingConnectorState.EXTENDED || this.state == DockingConnectorBlockEntity.DockingConnectorState.LOCKING) {
         this.field_11863.method_8452(this.field_11867, this.method_11010().method_26204());
      }
   }

   public void setVirtualLock(boolean lock) {
      this.virtualLock = lock;
   }

   private void removeConstraint() {
      if (this.constraintHandle != null) {
         this.constraintHandle.remove();
         this.constraintHandle = null;
      }

      this.constraintSmoother = null;
   }

   private void attachConstraints(
      DockingConnectorBlockEntity other, Quaterniondc targetOrientation, Vector3dc relativePos, Quaterniondc relativeOrientation, boolean isLocked
   ) {
      class_2338 pos = this.method_11016();
      class_2338 otherPos = other.method_11016();
      ServerSubLevel thisSubLevel = (ServerSubLevel)Sable.HELPER.getContaining(this.field_11863, pos);
      ServerSubLevel otherSubLevel = (ServerSubLevel)Sable.HELPER.getContaining(this.field_11863, otherPos);

      assert thisSubLevel != null;

      Vector3d anchorPos = JOMLConversion.toJOML(this.getTipPosition());
      Vector3d otherAnchorPos = JOMLConversion.toJOML(other.getTipPosition());
      ServerSubLevelContainer container = SubLevelContainer.getContainer((class_3218)this.field_11863);
      SubLevelPhysicsSystem physicsSystem = container.physicsSystem();
      double partialPhysicsTick = physicsSystem.getPartialPhysicsTick();
      double physicsTime = this.feet.getValue((float)partialPhysicsTick);
      double lerpFactor = class_3532.method_15350(physicsTime * physicsTime, 0.0, 1.0);
      if (isLocked) {
         lerpFactor = 1.0;
      }

      double rotationLerpFactor = class_3532.method_15350(lerpFactor * 2.0, 0.0, 1.0);
      if (this.constraintHandle != null) {
         this.constraintHandle.remove();
      }

      otherAnchorPos.fma(1.0 - lerpFactor, relativePos);
      FixedConstraintConfiguration constraint = new FixedConstraintConfiguration(
         anchorPos, otherAnchorPos, relativeOrientation.slerp(targetOrientation, rotationLerpFactor, new Quaterniond())
      );
      this.constraintHandle = (FixedConstraintHandle)container.physicsSystem().getPipeline().addConstraint(thisSubLevel, otherSubLevel, constraint);
   }

   private void searchForPairs() {
      class_2350 direction = (class_2350)this.method_11010().method_11654(class_2741.field_12525);
      MagnetMap<DockingConnectorBlockEntity> controller = MAGNET_CONTROLLER;
      if (this.hasOtherConnector()) {
         controller.tryAddPair(this.field_11863, this.method_11016(), this.otherConnectorPosition, DockingConnectorPair::new);
      } else {
         Vector3d tempRelativePos = new Vector3d();
         this.closestPairDistance = Double.MAX_VALUE;
         SubLevel subLevel = Sable.HELPER.getContaining(this);
         SimMovementContext context = SimMovementContext.getMovementContext(this.field_11863, this.method_11016().method_46558());

         for (SimMovementContext movementContext : controller.findNearby(context)) {
            if (movementContext.subLevel() != subLevel
               && this.field_11863.method_8321(movementContext.localBlockPos()) instanceof DockingConnectorBlockEntity other
               && !other.hasOtherConnector()
               && other.magnetActive()) {
               controller.tryAddPair(this.field_11863, this.method_11016(), movementContext.localBlockPos(), DockingConnectorPair::new);
               DockingConnectorPair.getRelativePosition(this, other, tempRelativePos);
               this.closestPairDistance = Math.min(tempRelativePos.length(), this.closestPairDistance);
            }
         }

         class_2338 sameGridConnection = this.method_11016().method_10081(direction.method_10163().method_35862(3));
         if (this.isExtended()
            && this.field_11863.method_8321(sameGridConnection) instanceof DockingConnectorBlockEntity other
            && ((class_2350)other.method_11010().method_11654(class_2741.field_12525)).method_10153() == direction
            && other.isExtended()) {
            controller.tryAddPair(this.field_11863, this.method_11016(), other.method_11016(), DockingConnectorPair::new);
         }
      }
   }

   private void updateState() {
      if (this.powered) {
         if (this.state != DockingConnectorBlockEntity.DockingConnectorState.LOCKED && this.isExtended()) {
            this.state = this.hasOtherConnector()
               ? DockingConnectorBlockEntity.DockingConnectorState.LOCKING
               : DockingConnectorBlockEntity.DockingConnectorState.EXTENDED;
         }
      } else {
         if (this.state != DockingConnectorBlockEntity.DockingConnectorState.UNPOWERED && this.hasOtherConnector()) {
            MagnetMap<DockingConnectorBlockEntity> controller = MAGNET_CONTROLLER;
            Map<MagnetPairIdentifier, MagnetPair<DockingConnectorBlockEntity>> map = controller.pairMap.get(this.field_11863);
            if (map != null && map.get(new MagnetPairIdentifier(this.otherConnectorPosition, this.method_11016())) instanceof DockingConnectorPair pair) {
               pair.unDock();
            }
         }

         this.state = DockingConnectorBlockEntity.DockingConnectorState.UNPOWERED;
      }
   }

   public void pairTo(DockingConnectorBlockEntity other) {
      if (!other.method_11016().equals(this.otherConnectorPosition)) {
         DockingConnectorBlockEntity otherConnector = this.getOtherConnector();
         if (otherConnector != null && this.method_11016().equals(otherConnector.otherConnectorPosition)) {
            otherConnector.unDock();
         }

         this.unDock();
         MagnetMap<DockingConnectorBlockEntity> controller = MAGNET_CONTROLLER;
         controller.tryAddPair(this.field_11863, this.method_11016(), other.method_11016(), DockingConnectorPair::new);
         DockingConnectorPair pair = (DockingConnectorPair)controller.getPair(this.field_11863, this.method_11016(), other.method_11016());
         if (pair != null) {
            pair.dock(true);
            this.notifyUpdate();
         }
      }
   }

   public boolean isLocked() {
      return this.state == DockingConnectorBlockEntity.DockingConnectorState.LOCKED;
   }

   public float getPlateOffset() {
      return 0.5F + this.getExtensionDistance(0.0F);
   }

   public boolean isExtended() {
      return this.extension.getValue() == 1.0F && this.powered;
   }

   public boolean isRetracted() {
      return this.extension.getValue() == 0.0F;
   }

   public boolean isFeetExtended() {
      return this.otherConnectorPosition != null && this.feet.getValue() == 1.0F;
   }

   public boolean hasOtherConnector() {
      return this.otherConnectorPosition != null;
   }

   public float getExtensionDistance(float partialTick) {
      return SimMathUtils.smoothStep(this.extension.getValue(partialTick));
   }

   public float getFeetRotation(float partialTick) {
      float rotation = this.feet.getValue(partialTick);
      float rotationTarget = this.feet.getChaseTarget();
      if (rotationTarget == 1.0F) {
         rotation *= rotation;
      }

      return rotation;
   }

   public void setDock(
      DockingConnectorBlockEntity otherConnector,
      boolean isLocked,
      @Nullable Quaterniondc targetOrientation,
      Vector3dc relativePos,
      Quaterniondc relativeOrientation
   ) {
      class_2338 previous = this.otherConnectorPosition;
      SubLevel otherSubLevel = Sable.HELPER.getContaining(otherConnector);
      this.otherConnectorPosition = otherConnector.method_11016();
      this.otherConnectorSubLevelId = otherSubLevel != null ? otherSubLevel.getUniqueId() : null;
      this.updateState();
      if (this.state == DockingConnectorBlockEntity.DockingConnectorState.LOCKING) {
         if (targetOrientation != null && this.constraintSmoother == null) {
            this.constraintSmoother = new DockingConnectorBlockEntity.ConstraintSmoother(otherConnector, targetOrientation, relativePos, relativeOrientation);
         }

         if (isLocked) {
            this.state = DockingConnectorBlockEntity.DockingConnectorState.LOCKED;
            this.tank.connect(this.otherConnectorPosition, otherConnector.tank);
            this.battery.connect(otherConnector.battery);
            this.field_11863.method_8452(this.field_11867, this.method_11010().method_26204());
            if (this.constraintSmoother != null) {
               ServerSubLevelContainer container = SubLevelContainer.getContainer((class_3218)this.field_11863);
               this.constraintSmoother.step(container, this, 1.0);
            }

            this.constraintSmoother = null;
         }
      }

      if (previous != this.otherConnectorPosition) {
         if (targetOrientation == null) {
            this.removeConstraint();
         }

         this.sendData();
      }
   }

   public void unDock() {
      DockingConnectorBlockEntity otherConnector = this.getOtherConnector();
      if (otherConnector != null) {
      }

      this.closestPairDistance = Double.MAX_VALUE;
      this.otherConnectorSubLevelId = null;
      this.otherConnectorPosition = null;
      this.state = this.isExtended() ? DockingConnectorBlockEntity.DockingConnectorState.EXTENDED : DockingConnectorBlockEntity.DockingConnectorState.UNPOWERED;
      this.tank.disconnect();
      this.battery.disconnect();
      this.removeConstraint();
      this.sendData();
      this.field_11863.method_8452(this.field_11867, this.method_11010().method_26204());
   }

   public void sable$physicsTick(ServerSubLevel subLevel, RigidBodyHandle handle, double timeStep) {
      if (this.constraintSmoother != null) {
         this.constraintSmoother.partialStep(this);
      }
   }

   public void updateSignal() {
      boolean shouldPower = this.field_11863.method_49803(this.field_11867);
      if (this.powered != shouldPower) {
         this.powered = shouldPower;
         this.sendData();
      }
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      tag.method_10556("IsPowered", this.powered);
      tag.method_10548("Extension", this.extension.getValue());
      tag.method_10548("Target", this.extension.getChaseTarget());
      tag.method_10548("Feet", this.feet.getValue());
      if (this.otherConnectorPosition != null) {
         tag.method_10566("OtherConnector", class_2512.method_10692(this.otherConnectorPosition));
      }

      if (this.otherConnectorSubLevelId != null) {
         tag.method_25927("OtherConnectorSubLevelId", this.otherConnectorSubLevelId);
      }

      tag.method_10566("Inventory", this.inventory.write(registries));
      tag.method_10566("Tank", this.tank.write());
      tag.method_10566("Battery", this.battery.write());
      super.write(tag, registries, clientPacket);
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      this.powered = tag.method_10577("IsPowered");
      this.extension.setValue(tag.method_10583("Extension"));
      this.extension.updateChaseTarget(tag.method_10583("Target"));
      this.feet.setValue(tag.method_10583("Feet"));
      this.extension.setValue(this.extension.getValue());
      this.feet.setValue(this.feet.getValue());
      if (tag.method_10545("OtherConnector")) {
         this.otherConnectorPosition = (class_2338)class_2512.method_10691(tag, "OtherConnector").orElse(null);
      } else {
         this.otherConnectorPosition = null;
      }

      if (tag.method_10545("OtherConnectorSubLevelId")) {
         this.otherConnectorSubLevelId = tag.method_25926("OtherConnectorSubLevelId");
      }

      this.inventory.read(registries, tag.method_10562("Inventory"));
      this.tank.read(tag.method_10562("Tank"));
      this.battery.read(tag.method_10562("Battery"));
      super.read(tag, registries, clientPacket);
   }

   public boolean method_11004(int id, int type) {
      if (id == 1) {
         this.extension.updateChaseTarget(this.powered ? 1.0F : 0.0F);
         this.feet.updateChaseTarget(this.hasOtherConnector() ? 1.0F : 0.0F);
         return true;
      } else {
         return super.method_11004(id, type);
      }
   }

   public void remove() {
      super.remove();
      this.removeConstraint();
      if (this.field_11863 != null && !this.field_11863.field_9236) {
      }
   }

   @Override
   public Quaternionfc getOrientation() {
      return ((class_2350)this.method_11010().method_11654(class_2741.field_12525)).method_23224();
   }

   @Override
   public SubLevel getLatestSubLevel() {
      return Sable.HELPER.getContaining(this);
   }

   @Override
   public Vector3d setMagneticMoment(Vector3d v) {
      v.set(JOMLConversion.toJOML(class_243.method_24954(((class_2350)this.method_11010().method_11654(DockingConnectorBlock.field_10927)).method_10163())));
      v.mul(Math.sqrt((Double)SimConfigService.INSTANCE.server().physics.dockingConnectorStrength.get()));
      return v;
   }

   @Override
   public class_243 getMagnetPosition() {
      return class_243.method_24953(this.method_11016())
         .method_1019(class_243.method_24954(((class_2350)this.method_11010().method_11654(RedstoneMagnetBlock.field_10927)).method_10163()).method_1021(1.4));
   }

   public class_243 getTipPosition() {
      return class_243.method_24953(this.method_11016())
         .method_1019(class_243.method_24954(((class_2350)this.method_11010().method_11654(RedstoneMagnetBlock.field_10927)).method_10163()).method_1021(1.5));
   }

   @Override
   public boolean magnetActive() {
      return this.isExtended() && this.constraintHandle == null;
   }

   public class_238 getBoundingBox(class_2680 state) {
      return class_1606.method_33346(1.0F, (class_2350)state.method_11654(class_2480.field_11496), this.getExtensionDistance(1.0F));
   }

   public class_238 createRenderBoundingBox() {
      return super.createRenderBoundingBox().method_1014(1.0);
   }

   @Nullable
   public Iterable<SubLevel> sable$getConnectionDependencies() {
      if (this.otherConnectorSubLevelId == null) {
         return null;
      } else {
         SubLevelContainer container = SubLevelContainer.getContainer(this.field_11863);
         SubLevel otherSubLevel = container.getSubLevel(this.otherConnectorSubLevelId);
         return otherSubLevel == null ? null : List.of(otherSubLevel);
      }
   }

   public void method_5448() {
      this.inventory.method_5448();
   }

   public AbstractContainer getInventory() {
      DockingConnectorBlockEntity other = this.getOtherConnector();
      if (other != null) {
         this.inventory.dock();
         return new DockingConnectorDuoInventory(this, other);
      } else {
         this.inventory.unDock();
         return this.inventory;
      }
   }

   private record ConstraintSmoother(
      class_2338 otherConnectorPos, Quaterniond targetRelativeOrientation, Vector3d initialRelativePosition, Quaterniond initialRelativeOrientation
   ) {
      private ConstraintSmoother(
         DockingConnectorBlockEntity otherConnectorPos,
         Quaterniondc targetRelativeOrientation,
         Vector3dc initialRelativePosition,
         Quaterniondc initialRelativeOrientation
      ) {
         this(
            otherConnectorPos.method_11016(),
            new Quaterniond(targetRelativeOrientation),
            new Vector3d(initialRelativePosition),
            new Quaterniond(initialRelativeOrientation)
         );
      }

      public void partialStep(DockingConnectorBlockEntity connector) {
         ServerSubLevelContainer container = SubLevelContainer.getContainer((class_3218)connector.field_11863);
         SubLevelPhysicsSystem physicsSystem = container.physicsSystem();
         double partialPhysicsTick = physicsSystem.getPartialPhysicsTick();
         double physicsTime = connector.feet.getValue((float)partialPhysicsTick);
         double lerpFactor = class_3532.method_15350(physicsTime * physicsTime, 0.0, 1.0);
         this.step(container, connector, lerpFactor);
      }

      public void step(ServerSubLevelContainer container, DockingConnectorBlockEntity connector, double lerpFactor) {
         class_2338 pos = connector.method_11016();
         if (connector.field_11863.method_8321(this.otherConnectorPos) instanceof DockingConnectorBlockEntity other) {
            ServerSubLevel thisSubLevel = (ServerSubLevel)Sable.HELPER.getContaining(connector.field_11863, pos);
            ServerSubLevel otherSubLevel = (ServerSubLevel)Sable.HELPER.getContaining(connector.field_11863, this.otherConnectorPos);

            assert thisSubLevel != null;

            Vector3d anchorPos = JOMLConversion.toJOML(connector.getTipPosition());
            Vector3d otherAnchorPos = JOMLConversion.toJOML(other.getTipPosition());
            double rotationLerpFactor = class_3532.method_15350(lerpFactor * 2.0, 0.0, 1.0);
            if (connector.constraintHandle != null) {
               connector.constraintHandle.remove();
            }

            otherAnchorPos.fma(1.0 - lerpFactor, this.initialRelativePosition);
            FixedConstraintConfiguration constraint = new FixedConstraintConfiguration(
               anchorPos, otherAnchorPos, this.initialRelativeOrientation.slerp(this.targetRelativeOrientation, rotationLerpFactor, new Quaterniond())
            );
            connector.constraintHandle = (FixedConstraintHandle)container.physicsSystem().getPipeline().addConstraint(thisSubLevel, otherSubLevel, constraint);
         }
      }
   }

   public static enum DockingConnectorState {
      UNPOWERED,
      EXTENDED,
      LOCKING,
      LOCKED;
   }
}
