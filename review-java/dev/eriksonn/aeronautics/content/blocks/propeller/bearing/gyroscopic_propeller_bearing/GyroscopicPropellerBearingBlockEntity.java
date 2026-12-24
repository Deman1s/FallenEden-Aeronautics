package dev.eriksonn.aeronautics.content.blocks.propeller.bearing.gyroscopic_propeller_bearing;

import com.simibubi.create.content.contraptions.DirectionalExtenderScrollOptionSlot;
import com.simibubi.create.content.contraptions.bearing.BearingBlock;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.contraption.PropellerBearingContraptionEntity;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.propeller_bearing.PropellerBearingBlock;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.propeller_bearing.PropellerBearingBlockEntity;
import dev.eriksonn.aeronautics.content.blocks.propeller.behaviour.PropellerActorBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.util.SimMathUtils;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_7225.class_7874;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class GyroscopicPropellerBearingBlockEntity extends PropellerBearingBlockEntity {
   private static final Vector3d PHYSICS_THRUST = new Vector3d();
   protected Quaternionf previousTiltQuat;
   protected Quaternionf tiltQuat;
   protected final Vector3d blockNormal = new Vector3d();
   protected final Vector3d tiltVector = new Vector3d(0.0, 1.0, 0.0);
   boolean powered = false;
   boolean initialized = false;
   double currentGravity;
   double physicsTimer = 0.0;

   public GyroscopicPropellerBearingBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.tiltQuat = new Quaternionf();
      this.previousTiltQuat = new Quaternionf();
      this.tiltQuat.normalize();
   }

   @Override
   public PropellerActorBehaviour createProp() {
      return new GyroActorBehaviour<>(this);
   }

   @Override
   public void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      compound.method_10556("IsPowered", this.powered);
      super.write(compound, registries, clientPacket);
   }

   @Override
   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      this.powered = compound.method_10577("IsPowered");
      super.read(compound, registries, clientPacket);
   }

   @Override
   public void tick() {
      super.tick();
      this.physicsTimer = 0.0;
      class_2350 facing = (class_2350)this.method_11010().method_11654(class_2741.field_12525);
      this.blockNormal.set(facing.method_10148(), facing.method_10164(), facing.method_10165());
      if (!this.initialized) {
         this.tiltVector.set(this.blockNormal);
         this.initialized = true;
         this.applyTilt();
      }

      this.previousTiltQuat.set(this.tiltQuat);
      this.updateSignal();
      if (!this.isVirtual()) {
         SubLevel subLevel = Sable.HELPER.getContaining(this);
         this.updateTilt(this.tiltVector, subLevel, 1.0);
         this.applyTilt();
         PropellerBearingContraptionEntity propellerContraption = this.getMovedContraption();
         if (propellerContraption != null) {
            propellerContraption.tiltQuat = new Quaternionf(this.tiltQuat);
            propellerContraption.previousTiltQuat = new Quaternionf(this.previousTiltQuat);
            propellerContraption.direction = (class_2350)this.method_11010().method_11654(PropellerBearingBlock.FACING);
         }
      }
   }

   public void updateSignal() {
      this.powered = this.field_11863.method_49803(this.field_11867);
   }

   public void forceTilt(class_2680 state) {
      class_2350 facing = (class_2350)state.method_11654(GyroscopicPropellerBearingBlock.FACING);
      this.blockNormal.set(facing.method_10148(), facing.method_10164(), facing.method_10165());
      this.tiltVector.set(this.blockNormal);
      this.applyTilt();
      this.previousTiltQuat.set(this.tiltQuat);
   }

   private void updateTilt(Vector3d tilt, SubLevel subLevel, double stepScale) {
      class_1937 level = this.method_10997();
      Vector3dc gravityVector = DimensionPhysicsData.getGravity(level, Sable.HELPER.projectOutOfSubLevel(level, JOMLConversion.atCenterOf(this.method_11016())));
      this.currentGravity = gravityVector.length();
      Vector3d target = this.currentGravity > 0.0 && subLevel != null
         ? subLevel.logicalPose().orientation().transformInverse(new Vector3d(gravityVector).mul(-1.0 / this.currentGravity))
         : this.blockNormal;
      this.setTilt(tilt, target, 0.05 * stepScale);
   }

   public void setTilt(Vector3d tilt, Vector3d target, double maxStep) {
      if (this.powered) {
         target = this.blockNormal;
      }

      class_2350 direction = (class_2350)this.method_11010().method_11654(PropellerBearingBlock.FACING);
      this.blockNormal.set(direction.method_10148(), direction.method_10164(), direction.method_10165());
      SimMathUtils.clampIntoCone(target, this.blockNormal, Math.toRadians(12.0));
      target.lerp(this.blockNormal, 1.0 - this.getLerpDistance());
      Vector3d difference = new Vector3d(target).sub(tilt);
      if (difference.lengthSquared() > maxStep * maxStep) {
         tilt.add(difference.normalize().mul(maxStep));
      } else {
         tilt.set(target);
      }
   }

   public void setStrictTilt(Vector3d target, double lerpAmount, double maxStep) {
      if (this.powered) {
         target = this.blockNormal;
      }

      class_2350 direction = (class_2350)this.method_11010().method_11654(PropellerBearingBlock.FACING);
      this.blockNormal.set(direction.method_10148(), direction.method_10164(), direction.method_10165());
      SimMathUtils.clampIntoCone(target, this.blockNormal, Math.toRadians(12.0));
      target.lerp(this.blockNormal, 1.0 - lerpAmount);
      Vector3d difference = new Vector3d(target).sub(this.tiltVector);
      if (difference.lengthSquared() > maxStep * maxStep) {
         this.tiltVector.add(difference.normalize(maxStep));
      } else {
         this.tiltVector.set(target);
      }

      this.applyTilt();
   }

   private double getLerpDistance() {
      double lerpDistance = 1.0;
      if (this.getMovedContraption() == null) {
         lerpDistance = 0.0;
      }

      double currentSpeed = Math.abs(this.getSpeed());
      if (currentSpeed < 1.0) {
         lerpDistance *= currentSpeed;
      }

      if (this.disassemblySlowdown) {
         lerpDistance *= this.slowdownController.getCountdown() / this.slowdownController.getMaxTime();
      }

      return lerpDistance;
   }

   public void applyTilt() {
      this.tiltVector.normalize();
      this.tiltQuat = SimMathUtils.getQuaternionfFromVectorRotation(this.blockNormal, this.tiltVector);
      this.thrustDirection.set(this.tiltVector);
      PropellerBearingContraptionEntity propellerContraption = this.getMovedContraption();
      if (propellerContraption != null) {
         propellerContraption.tiltQuat = new Quaternionf(this.tiltQuat);
         propellerContraption.direction = (class_2350)this.method_11010().method_11654(PropellerBearingBlock.FACING);
      }
   }

   public void sable$physicsTick(ServerSubLevel subLevel, RigidBodyHandle handle, double timeStep) {
      this.physicsTimer += timeStep * 20.0;
      PHYSICS_THRUST.set(this.tiltVector);
      this.updateTilt(PHYSICS_THRUST, subLevel, this.physicsTimer);
      this.thrustDirection.set(PHYSICS_THRUST);
      if (this.isActive()) {
         super.applyForces(subLevel, JOMLConversion.toMojang(this.thrustDirection), timeStep);
      }
   }

   public ValueBoxTransform getMovementModeSlot() {
      return new GyroscopicPropellerBearingBlockEntity.GyroscopicPropellerValueBoxTransform();
   }

   private static class GyroscopicPropellerValueBoxTransform extends DirectionalExtenderScrollOptionSlot {
      public GyroscopicPropellerValueBoxTransform() {
         super((state, d) -> {
            class_2351 axis = d.method_10166();
            class_2351 bearingAxis = ((class_2350)state.method_11654(BearingBlock.FACING)).method_10166();
            return bearingAxis != axis;
         });
      }

      public class_243 getLocalOffset(class_1936 var1, class_2338 var2, class_2680 var3) {
         return super.getLocalOffset(var1, var2, var3)
            .method_1019(class_243.method_24954(((class_2350)var3.method_11654(class_2741.field_12525)).method_10163()).method_1021(-0.125));
      }
   }
}
