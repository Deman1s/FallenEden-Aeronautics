package dev.ryanhcode.offroad.content.blocks.wheel_mount;

import com.google.common.collect.ImmutableList;
import com.simibubi.create.content.contraptions.actors.roller.RollerBlock;
import com.simibubi.create.content.equipment.clipboard.ClipboardCloneable;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import com.simibubi.create.content.schematics.requirement.ItemRequirement.ItemUseType;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBoard;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsFormatter;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBehaviour.ValueSettings;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import dev.ryanhcode.offroad.content.components.TireLike;
import dev.ryanhcode.offroad.data.OffroadLang;
import dev.ryanhcode.offroad.index.OffroadDataComponents;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.math.OrientedBoundingBox3d;
import dev.ryanhcode.sable.api.physics.force.ForceTotal;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.api.physics.mass.MassData;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.mixinterface.clip_overwrite.ClipContextExtension;
import dev.ryanhcode.sable.physics.config.block_properties.PhysicsBlockPropertyHelper;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.multiloader.inventory.SingleSlotContainer;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Collection;
import java.util.List;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1936;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3829;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_5250;
import net.minecraft.class_7833;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class WheelMountBlockEntity extends KineticBlockEntity implements BlockEntitySubLevelActor, class_3829, ClipboardCloneable {
   private static final class_5250 SCROLL_OPTION_TITLE = OffroadLang.translate("scroll_option.suspension_strength").component();
   private static final double MAX_ALLOWED_EXTENSION = 0.65;
   private static final double NO_WHEEL_EXTENSION = 0.5;
   private static final Collection<WheelMountBlockEntity> queuedWheelMounts = new ObjectOpenHashSet();
   private final WheelMountInventory inventory;
   private WheelMountBlockEntity.SuspensionStrengthValueBehaviour strength;
   private int clientSteeringSignal;
   protected int clientSteeringSignalLeft;
   protected int clientSteeringSignalRight;
   private double extension = 0.5;
   private double lastExtension = this.extension;
   private double chasingYaw;
   private double lastChasingYaw;
   private double lastAngle;
   private double angle;
   private double angularVelocity = 0.0;
   private double touchingFriction = 1.0;
   private int lastServerSteeringSignal;
   private int lastServerSteeringSignalLeft;
   private int lastServerSteeringSignalRight;
   private boolean liftedUp = false;
   private final Vector3d queuedForcePos = new Vector3d();
   private final Vector3d queuedForce = new Vector3d();
   private final ForceTotal forceTotal = new ForceTotal();

   public WheelMountBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.inventory = new WheelMountInventory(this);
   }

   public static void applyAllBatchedForces(class_3218 level, double timeStep) {
      for (WheelMountBlockEntity blockEntity : queuedWheelMounts) {
         if (!blockEntity.method_11015()) {
            blockEntity.applyBatchedForces();
         }
      }

      queuedWheelMounts.clear();
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      behaviours.add(
         this.strength = new WheelMountBlockEntity.SuspensionStrengthValueBehaviour(
            SCROLL_OPTION_TITLE, this, new WheelMountBlockEntity.SuspensionStrengthValueBox(0)
         )
      );
      this.strength.value = 10;
   }

   public ItemRequirement getRequiredItems(class_2680 state) {
      class_1799 stack = this.inventory.slot.getStack();
      return stack.method_7960() ? super.getRequiredItems(state) : new ItemRequirement(ItemUseType.CONSUME, stack);
   }

   public static double fudgeFriction(double realValue) {
      return realValue < 1.0 ? 0.1 + 0.9 * realValue : realValue;
   }

   public void sable$physicsTick(ServerSubLevel subLevel, RigidBodyHandle handle, double timeStep) {
      class_1799 item = this.getHeldItem();
      TireLike tire = (TireLike)item.method_57824(OffroadDataComponents.TIRE);
      class_2338 blockPos = this.method_11016();
      if (tire != null) {
         float radius = tire.radius();
         double suspensionRestDistance = 0.65;
         MassData massData = subLevel.getMassTracker();
         class_2350 facing = (class_2350)this.method_11010().method_11654(WheelMountBlock.HORIZONTAL_FACING);
         class_243 localPos = blockPos.method_10093(facing).method_46558();
         this.queuedForcePos.set(localPos.field_1352, localPos.field_1351, localPos.field_1350);
         double normalMass = 1.0 / massData.getInverseNormalMass(this.queuedForcePos, OrientedBoundingBox3d.UP);
         double effectiveStrength = this.strength.getValue();
         double normalMassScaling = Math.min(normalMass / effectiveStrength, 1.0) * 10.0;
         double strengthMul = effectiveStrength * normalMassScaling * 2.0;
         double springStrength = effectiveStrength * normalMassScaling * 40.0;
         double dampingStrength = effectiveStrength * normalMassScaling;
         Pose3d pose = subLevel.logicalPose();
         class_2351 axis = facing.method_10166();
         class_2382 normal = class_2350.method_10156(class_2352.field_11056, axis).method_10163();
         Vector3dc sideD = this.getRotatedWheelAxis(normal);
         normal = new class_2382(normal.method_10260(), 0, normal.method_10263());
         Vector3dc normalD = this.getRotatedWheelAxis(normal);
         WheelMountBlockEntity.TerrainCastResult extensionToTerrain = this.computeMaxExtensionToTerrain(normalD, pose);
         double maxExtension = extensionToTerrain.maxExtension();
         this.extension = class_3532.method_16436(1.0, this.extension, maxExtension);
         if (maxExtension > 0.65 + radius + 0.25) {
            this.extension = 0.65;
         } else {
            double distance = 0.10833333333333334 + this.extension;
            double springLength = class_3532.method_15350(distance - radius, 0.0, 0.65);
            Vector3d velocity = Sable.HELPER.getVelocity(this.field_11863, JOMLConversion.toJOML(localPos));
            Vector3d localVelocity = pose.transformNormalInverse(velocity);
            double dampingForce = -localVelocity.y * dampingStrength;
            double springForce = ((0.65 - springLength) * springStrength + dampingForce) * timeStep;
            class_2382 rayHitNormal = extensionToTerrain.normal().method_10163();
            class_243 localForce = new class_243(
               springForce * rayHitNormal.method_10263(), springForce * rayHitNormal.method_10264(), springForce * rayHitNormal.method_10260()
            );
            if (extensionToTerrain.subLevel() != null) {
               localForce = extensionToTerrain.subLevel().logicalPose().transformNormal(localForce);
            }

            localForce = pose.transformNormalInverse(localForce);
            this.queuedForce.set(localForce.field_1352, localForce.field_1351, localForce.field_1350);
            if (extensionToTerrain.minInteractingBlock() != null) {
               this.touchingFriction = fudgeFriction(
                  PhysicsBlockPropertyHelper.getFriction(this.field_11863.method_8320(extensionToTerrain.minInteractingBlock()))
               );
            } else {
               this.touchingFriction = 1.0;
            }

            this.touchingFriction = Math.max(this.touchingFriction, (double)tire.minimumFriction());
            double brakeStrength = this.field_11863.method_49808(blockPos.method_10084(), class_2350.field_11036) / 15.0;
            double surfaceBraking = Math.min(this.touchingFriction, 1.0);
            double brakingFrictionStrength = (0.075 + brakeStrength * 0.3) * surfaceBraking;
            float kineticSpeed = facing.method_10166() == class_2351.field_11048 ? this.getSpeed() : -this.getSpeed();
            this.queuedForce
               .fma(
                  localVelocity.dot(normalD) * -brakingFrictionStrength * strengthMul * timeStep
                     + kineticSpeed * (1.0 - brakeStrength) * surfaceBraking * 1.75 * timeStep,
                  normalD
               );
            this.queuedForce.fma(localVelocity.dot(sideD) * -0.6 * this.touchingFriction * strengthMul * timeStep, sideD);
            this.forceTotal.applyImpulseAtPoint(subLevel, this.queuedForcePos, this.queuedForce);
            queuedWheelMounts.add(this);
         }
      }
   }

   private void applyBatchedForces() {
      SubLevel subLevel = Sable.HELPER.getContaining(this);
      if (subLevel != null) {
         RigidBodyHandle handle = RigidBodyHandle.of((ServerSubLevel)subLevel);
         handle.applyForcesAndReset(this.forceTotal);
      }
   }

   public void tick() {
      super.tick();
      class_1799 item = this.getHeldItem();
      TireLike tire = (TireLike)item.method_57824(OffroadDataComponents.TIRE);
      this.lastChasingYaw = this.chasingYaw;
      this.chasingYaw = class_3532.method_16436(0.4, this.chasingYaw, this.computeYaw());
      if (this.field_11863.field_9236) {
         if (tire == null) {
            this.angle = 0.0;
            this.lastAngle = 0.0;
            this.lastExtension = this.extension;
            this.extension = class_3532.method_16436(0.6, this.extension, 0.5);
         } else {
            float radius = tire.radius();
            SubLevel subLevel = Sable.HELPER.getContaining(this);
            this.lastExtension = this.extension;
            this.extension = class_3532.method_16436(0.7, this.extension, this.computeMaxExtension(radius));
            class_2350 facing = (class_2350)this.method_11010().method_11654(WheelMountBlock.HORIZONTAL_FACING);
            float speed = facing.method_10166() == class_2351.field_11048 ? -this.getSpeed() : this.getSpeed();
            double rpt = speed
               * Math.PI
               * 2.0
               / 60.0
               / 20.0
               * (15 - this.field_11863.method_49808(this.method_11016().method_10084(), class_2350.field_11036))
               / 15.0;
            double attemptedAngularVelocity = class_3532.method_16436(0.2, this.angularVelocity, rpt);
            if (subLevel != null && !this.liftedUp) {
               Vector3d velocity = Sable.HELPER.getVelocity(this.field_11863, JOMLConversion.atCenterOf(this.method_11016().method_10093(facing)));
               Vector3d localVelocity = subLevel.logicalPose().transformNormalInverse(velocity).div(20.0);
               class_2351 axis = facing.method_10166();
               class_2382 normal = class_2350.method_10156(class_2352.field_11056, axis).method_10163();
               normal = new class_2382(normal.method_10260(), 0, normal.method_10263());
               Vector3dc normalD = this.getRotatedWheelAxis(normal);
               double translation = localVelocity.dot(normalD);
               double circumference = Math.PI * radius * 2.0;
               double angularDelta = -translation / circumference * Math.PI * 2.0;
               if (this.touchingFriction < 1.0) {
                  angularDelta = class_3532.method_16436(this.touchingFriction, attemptedAngularVelocity, angularDelta);
               }

               this.lastAngle = this.angle;
               this.angle += angularDelta;
               this.angularVelocity = angularDelta;
            } else {
               this.angularVelocity = attemptedAngularVelocity;
               this.lastAngle = this.angle;
               this.angle = this.angle + this.angularVelocity;
            }
         }
      }
   }

   private double computeMaxExtension(float radius) {
      SubLevel subLevel = Sable.HELPER.getContaining(this);
      if (subLevel == null) {
         return 0.65;
      } else {
         class_2350 facing = (class_2350)this.method_11010().method_11654(WheelMountBlock.HORIZONTAL_FACING);
         Pose3dc pose = subLevel.logicalPose();
         class_2351 axis = facing.method_10166();
         class_2382 normal = class_2350.method_10156(class_2352.field_11056, axis).method_10163();
         normal = new class_2382(normal.method_10260(), 0, normal.method_10263());
         Vector3dc rotatedAxis = this.getRotatedWheelAxis(normal);
         WheelMountBlockEntity.TerrainCastResult extensionToTerrain = this.computeMaxExtensionToTerrain(rotatedAxis, pose);
         double unclampedExtension = extensionToTerrain.maxExtension - radius;
         this.liftedUp = unclampedExtension > 0.65;
         if (extensionToTerrain.minInteractingBlock() == null) {
            this.touchingFriction = 1.0;
         } else {
            this.touchingFriction = fudgeFriction(
               PhysicsBlockPropertyHelper.getFriction(this.field_11863.method_8320(extensionToTerrain.minInteractingBlock()))
            );
         }

         return class_3532.method_15350(unclampedExtension, -0.45, 0.65);
      }
   }

   public String getClipboardKey() {
      return "Wheel Mount";
   }

   public boolean writeToClipboard(class_2487 tag, class_2350 side) {
      return false;
   }

   public boolean readFromClipboard(class_2487 tag, class_1657 player, class_2350 side, boolean simulate) {
      return false;
   }

   private WheelMountBlockEntity.TerrainCastResult computeMaxExtensionToTerrain(Vector3dc normalD, Pose3dc pose) {
      class_2350 facing = (class_2350)this.method_11010().method_11654(WheelMountBlock.HORIZONTAL_FACING);
      class_243 wheelPosCenter = this.method_11016().method_10093(facing).method_46558();
      double minExtension = 5.0;
      class_2350 minNormal = class_2350.field_11036;
      SubLevel minHitSubLevel = null;
      class_2338 minInteractingBlock = null;

      for (int i = -1; i <= 1; i++) {
         class_243 localPosO = wheelPosCenter.method_1019(JOMLConversion.toMojang(normalD).method_1021(i));
         class_3959 clipContext = new class_3959(
            localPosO, localPosO.method_1023(0.0, 5.0, 0.0), class_3960.field_17558, class_242.field_1348, class_3726.method_16194()
         );
         ((ClipContextExtension)clipContext).sable$setIgnoredSubLevel(Sable.HELPER.getContaining(this));
         class_3965 clipResult = this.field_11863.method_17742(clipContext);
         if (clipResult.method_17783() != class_240.field_1333) {
            SubLevel hitSubLevel = Sable.HELPER.getContaining(this.field_11863, clipResult.method_17784());
            class_243 localHitPos = pose.transformPositionInverse(
               hitSubLevel == null ? clipResult.method_17784() : hitSubLevel.logicalPose().transformPosition(clipResult.method_17784())
            );
            if (!(localHitPos.field_1351 > wheelPosCenter.field_1351) && !(localPosO.method_1022(localHitPos) < 0.05)) {
               double dist = wheelPosCenter.field_1351 - localHitPos.field_1351;
               if (!(dist <= 1.0E-5)) {
                  class_2350 dir = clipResult.method_17780();
                  Vector3d hitNormal = new Vector3d(dir.method_10148(), dir.method_10164(), dir.method_10165());
                  if (hitSubLevel != null) {
                     hitSubLevel.logicalPose().transformNormal(hitNormal);
                  }

                  pose.transformNormalInverse(hitNormal);
                  if (!(hitNormal.dot(0.0, 1.0, 0.0) < 0.5)) {
                     minExtension = Math.min(minExtension, dist);
                     minNormal = clipResult.method_17780();
                     minHitSubLevel = hitSubLevel;
                     minInteractingBlock = clipResult.method_17777();
                  }
               }
            }
         }
      }

      return new WheelMountBlockEntity.TerrainCastResult(minExtension, minNormal, minHitSubLevel, minInteractingBlock);
   }

   @NotNull
   private Vector3dc getRotatedWheelAxis(class_2382 normal) {
      Vector3d normalD = new Vector3d(normal.method_10263(), normal.method_10264(), normal.method_10260());
      normalD.rotateY(this.getChasingYaw());
      return normalD;
   }

   protected double getChasingYaw() {
      return this.chasingYaw;
   }

   protected double getLerpedYaw(double partialTick) {
      return class_3532.method_16436(partialTick, this.lastChasingYaw, this.chasingYaw);
   }

   public float getLerpedAngle(float partialTicks) {
      return (float)class_3532.method_16436(partialTicks, this.lastAngle, this.angle);
   }

   public double getLerpedExtension(float partialTick) {
      return class_3532.method_16436(partialTick, this.lastExtension, this.extension);
   }

   protected double computeYaw() {
      int signal = this.getSteeringSignal();
      return signal == 0 ? 0.0 : -signal / 15.0 * Math.PI / 4.0 * 0.6666666666666666;
   }

   protected int getSteeringSignal() {
      if (this.field_11863.field_9236) {
         return this.clientSteeringSignal;
      } else {
         class_2680 state = this.method_11010();
         class_2350 facing = (class_2350)state.method_11654(WheelMountBlock.HORIZONTAL_FACING);
         class_2350 d1 = facing.method_10170();
         class_2350 d2 = facing.method_10160();
         class_2338 pos = this.method_11016();
         int signalLeft = this.field_11863.method_49808(pos.method_10093(d1), d1);
         int signalRight = this.field_11863.method_49808(pos.method_10093(d2), d2);
         int signal = signalLeft - signalRight;
         boolean sendData = signal != this.lastServerSteeringSignal
            || signalLeft != this.lastServerSteeringSignalLeft
            || signalRight != this.lastServerSteeringSignalRight;
         this.lastServerSteeringSignal = signal;
         this.lastServerSteeringSignalLeft = signalLeft;
         this.lastServerSteeringSignalRight = signalRight;
         if (sendData) {
            this.sendData();
         }

         return signal;
      }
   }

   public class_1799 getHeldItem() {
      return this.inventory.method_5438(0);
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      tag.method_10566("CurrentStack", this.getHeldItem().method_57375(registries));
      if (clientPacket) {
         tag.method_10569("SteeringSignalStrength", this.lastServerSteeringSignal);
         tag.method_10569("SteeringSignalStrengthLeft", this.lastServerSteeringSignalLeft);
         tag.method_10569("SteeringSignalStrengthRight", this.lastServerSteeringSignalRight);
      }

      super.write(tag, registries, clientPacket);
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      class_1799 stack = class_1799.method_57359(registries, tag.method_10562("CurrentStack"));
      this.inventory.suppressUpdate = true;
      this.inventory.slot.setStack(stack);
      this.inventory.suppressUpdate = false;
      if (clientPacket) {
         if (tag.method_10545("SteeringSignalStrength")) {
            this.clientSteeringSignal = tag.method_10550("SteeringSignalStrength");
            this.clientSteeringSignalLeft = tag.method_10550("SteeringSignalStrengthLeft");
            this.clientSteeringSignalRight = tag.method_10550("SteeringSignalStrengthRight");
         }

         this.onStackChanged();
      }

      super.read(tag, registries, clientPacket);
   }

   public void method_5448() {
      this.inventory.method_5448();
   }

   public SingleSlotContainer getInventory() {
      return this.inventory;
   }

   public void onStackChanged() {
      this.invalidateRenderBoundingBox();
   }

   protected class_238 createRenderBoundingBox() {
      class_238 aabb = new class_238(this.method_11016());
      if (this.getHeldItem() != null && this.getHeldItem().method_57826(OffroadDataComponents.TIRE)) {
         TireLike tire = (TireLike)this.getHeldItem().method_57353().method_57829(OffroadDataComponents.TIRE);
         aabb = aabb.method_1014(tire.radius() + 1.0F);
      }

      return aabb;
   }

   private static class SuspensionStrengthValueBehaviour extends ScrollValueBehaviour {
      private static final int MAX_SUSPENSION_STRENGTH = 180;

      public SuspensionStrengthValueBehaviour(class_2561 label, SmartBlockEntity be, ValueBoxTransform slot) {
         super(label, be, slot);
         this.between(5, 180);
      }

      public ValueSettingsBoard createBoard(class_1657 player, class_3965 hitResult) {
         return new ValueSettingsBoard(
            this.label,
            180,
            20,
            ImmutableList.of(OffroadLang.translate("scroll_option.suspension_strength_label").component()),
            new ValueSettingsFormatter(ValueSettings::format)
         );
      }
   }

   private static final class SuspensionStrengthValueBox extends ValueBoxTransform {
      private final int hOffset;

      public SuspensionStrengthValueBox(int hOffset) {
         this.hOffset = hOffset;
      }

      public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
         class_2350 var5 = (class_2350)var3.method_11654(RollerBlock.field_11177);
         float var6 = AngleHelper.horizontalAngle(var5) + 180.0F;
         var4.method_22907(class_7833.field_40716.rotationDegrees(var6));
         var4.method_22907(class_7833.field_40714.rotationDegrees(90.0F));
      }

      public boolean testHit(class_1936 level, class_2338 pos, class_2680 state, class_243 localHit) {
         class_243 offset = this.getLocalOffset(level, pos, state);
         return offset == null ? false : localHit.method_1022(offset) < this.scale / 3.0F;
      }

      public class_243 getLocalOffset(class_1936 var1, class_2338 var2, class_2680 var3) {
         class_2350 var4 = (class_2350)var3.method_11654(RollerBlock.field_11177);
         float var5 = AngleHelper.horizontalAngle(var4) + 180.0F;
         return VecHelper.rotateCentered(VecHelper.voxelSpace(8 + this.hOffset, 15.5, 11.0), var5, class_2351.field_11052);
      }
   }

   private record TerrainCastResult(double maxExtension, @NotNull class_2350 normal, @Nullable SubLevel subLevel, @Nullable class_2338 minInteractingBlock) {
   }
}
