package dev.eriksonn.aeronautics.content.blocks.propeller.small.smart_propeller;

import com.simibubi.create.Create;
import dev.eriksonn.aeronautics.config.AeroConfig;
import dev.eriksonn.aeronautics.content.blocks.propeller.small.BasePropellerBlockEntity;
import dev.eriksonn.aeronautics.content.particle.PropellerAirParticleData;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.util.SimMathUtils;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3532;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import org.joml.AxisAngle4d;
import org.joml.Matrix3f;
import org.joml.Quaterniond;
import org.joml.Vector3d;

public class SmartPropellerBlockEntity extends BasePropellerBlockEntity {
   public final Vector3d thrustDir;
   public LerpedFloat hingeAngle;

   public SmartPropellerBlockEntity(class_2591<?> typeIn, class_2338 pos, class_2680 state) {
      super(typeIn, pos, state);
      this.hingeAngle = LerpedFloat.linear().startWithValue(state.method_11654(SmartPropellerBlock.CEILING) ? 180.0 : 0.0).chase(0.0, 0.1F, Chaser.LINEAR);
      this.thrustDir = new Vector3d();
      this.prop.setThrustDirection(this.thrustDir);
   }

   @Override
   public double getConfigThrust() {
      return (Double)AeroConfig.server().physics.smartPropellerThrust.get();
   }

   @Override
   public double getConfigAirflow() {
      return (Double)AeroConfig.server().physics.smartPropellerAirflow.get();
   }

   @Override
   public float getRadius() {
      return 1.0F;
   }

   @Override
   public float getOffset() {
      return 0.625F;
   }

   @Override
   public class_2350 getBlockDirection() {
      return class_2350.field_11036;
   }

   @Override
   public void tick() {
      super.tick();
      this.hingeAngle.tickChaser();
      this.hingeAngle
         .setValue(this.getHingeAngle((class_2351)this.method_11010().method_11654(SmartPropellerBlock.HORIZONTAL_AXIS), this.hingeAngle.getValue()));
      this.setThrustDirection();
   }

   public void sable$physicsTick(ServerSubLevel subLevel, RigidBodyHandle handle, double timeStep) {
      this.setThrustDirection();
      if (this.isActive()) {
         super.applyForces(subLevel, JOMLConversion.toMojang(this.thrustDir), timeStep);
      }
   }

   private void setThrustDirection() {
      Vector3d thrustDirection = new Vector3d(0.0, 1.0, 0.0);
      class_2350 dir = class_2350.method_10156(class_2352.field_11056, (class_2351)this.method_11010().method_11654(class_2741.field_12529)).method_10170();
      thrustDirection.rotate(
         new Quaterniond(new AxisAngle4d(-Math.toRadians(this.hingeAngle.getValue()), dir.method_10148(), dir.method_10164(), dir.method_10165()))
      );
      this.thrustDir.set(thrustDirection);
   }

   @Override
   public void onActiveTick() {
      this.prop.pushEntities();
      this.spawnParticles();
   }

   public void spawnParticles() {
      class_2350 dir = class_2350.method_10156(class_2352.field_11056, (class_2351)this.method_11010().method_11654(class_2741.field_12529)).method_10170();
      Quaterniond rot = new Quaterniond(
         new AxisAngle4d(-Math.toRadians(this.hingeAngle.getValue()), dir.method_10148(), dir.method_10164(), dir.method_10165())
      );
      double particleCount = 1.0F + Create.RANDOM.nextFloat() - 1.0F;
      particleCount = Math.min(particleCount, 10.0);

      for (int i = 0; i < particleCount; i++) {
         double R = this.getRadius() * Math.sqrt(Create.RANDOM.nextFloat());
         double angle = (Math.PI * 2) * Create.RANDOM.nextFloat();
         class_243 particlePos = new class_243(Math.cos(angle) * R, this.getOffset(), Math.sin(angle) * R);
         class_243 speedVector = new class_243(0.0, this.getAirflow() / 40.0, 0.0);
         particlePos = SimMathUtils.rotateQuatReverse(particlePos, rot);
         speedVector = SimMathUtils.rotateQuatReverse(speedVector, rot);
         particlePos = particlePos.method_1019(VecHelper.getCenterOf(this.method_11016()));
         this.field_11863
            .method_8406(
               new PropellerAirParticleData(true, false),
               particlePos.field_1352,
               particlePos.field_1351,
               particlePos.field_1350,
               speedVector.method_10216(),
               speedVector.method_10214(),
               speedVector.method_10215()
            );
      }
   }

   public float getLerpedHingeAngle(float partialTick) {
      return this.hingeAngle.getValue(partialTick);
   }

   public float getHingeAngle(class_2351 horizontal, float hingeAngle) {
      SubLevel subLevel = Sable.HELPER.getContaining(this);
      if (subLevel != null) {
         Quaterniond Q = new Quaterniond(subLevel.logicalPose().orientation());
         Quaterniond pendulumOrientation = new Quaterniond();
         pendulumOrientation.set(Q);
         if (horizontal == class_2351.field_11051) {
            pendulumOrientation.mul(new Quaterniond(new AxisAngle4d(Math.toRadians(90.0), 0.0, 1.0, 0.0)));
         }

         Matrix3f rotMatrix = new Matrix3f();
         rotMatrix.set(pendulumOrientation);
         float pitch = (float)Math.atan2(rotMatrix.m01, rotMatrix.m11);
         hingeAngle = -((float)Math.toDegrees(pitch));
         if (horizontal == class_2351.field_11048) {
            hingeAngle *= -1.0F;
         }

         hingeAngle = class_3532.method_15363(hingeAngle, -45.0F, 45.0F);
         if ((Boolean)this.method_11010().method_11654(SmartPropellerBlock.CEILING)) {
            hingeAngle = 180.0F - hingeAngle;
         }
      }

      if (subLevel == null) {
         hingeAngle = this.method_11010().method_11654(SmartPropellerBlock.CEILING) ? 180.0F : 0.0F;
      }

      return hingeAngle;
   }
}
