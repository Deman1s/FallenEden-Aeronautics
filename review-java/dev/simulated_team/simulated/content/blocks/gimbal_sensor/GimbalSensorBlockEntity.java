package dev.simulated_team.simulated.content.blocks.gimbal_sensor;

import com.google.common.collect.ImmutableList;
import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBoard;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsFormatter;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform.Dual;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform.Sided;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBehaviour.ValueSettings;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.EnumMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.function.Function;
import net.createmod.catnip.data.Iterate;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_124;
import net.minecraft.class_1657;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_5250;
import net.minecraft.class_5819;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_7225.class_7874;
import org.joml.Quaterniond;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class GimbalSensorBlockEntity extends SmartBlockEntity implements IHaveGoggleInformation {
   private static final Pose3dc IDENTITY_POSE = new Pose3d(new Vector3d(), new Quaterniond(), new Vector3d(), new Vector3d(1.0));
   private static final double MAX_ANGLE_X = Math.toRadians(90.0);
   private static final double MAX_ANGLE_Z = Math.toRadians(90.0);
   private final EnumMap<class_2350, Integer> redstoneMap;
   private final Vector3d previousAngles = new Vector3d(0.0, 0.0, 0.0);
   private final Vector3d angleInertia = new Vector3d(110.0, 110.0, 34.0);
   private final Vector3d angleDamping = new Vector3d(0.2, 0.2, 0.2);
   public boolean updateVisualRotation = true;
   GimbalSensorBlockEntity.CompassTarget compassTarget = new GimbalSensorBlockEntity.CompassTarget();
   private GimbalSensorBlockEntity.GimbalSensorScrollValueBehaviour axisBehaviour;
   private Vector3d eulerAngles = new Vector3d(0.0, 0.0, 0.0);
   private Vector3d angleVelocities = new Vector3d(0.0, 0.0, 0.0);
   private Quaterniond lastShellOrientation = null;
   private double ZAngle;
   private double XAngle;

   public GimbalSensorBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.redstoneMap = new EnumMap<>(class_2350.class);

      for (class_2350 dir : Iterate.directions) {
         this.redstoneMap.put(dir, 0);
      }
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      behaviours.add((this.axisBehaviour = new GimbalSensorBlockEntity.GimbalSensorScrollValueBehaviour(this)).between(-90, 90));
      this.axisBehaviour.primaryValue = 45;
      this.axisBehaviour.secondaryValue = 45;
   }

   public void initialize() {
      super.initialize();
      this.randomNudge();
   }

   public void tick() {
      super.tick();
      SubLevel subLevel = Sable.HELPER.getContaining(this);
      Pose3dc pose = (Pose3dc)(subLevel != null ? subLevel.logicalPose() : IDENTITY_POSE);
      if (this.field_11863.field_9236) {
         this.animateClientRotation(subLevel, pose);
      }

      if (subLevel != null) {
         Vector3d ld = JOMLConversion.toJOML(class_243.method_24954(class_2350.field_11033.method_10163()));
         subLevel.logicalPose().orientation().transformInverse(ld);
         this.XAngle = !(ld.y() < 0.0) && !(ld.z() * ld.z() > 0.001) ? 0.0 : Math.atan2(ld.z(), -ld.y());
         this.ZAngle = !(ld.y() < 0.0) && !(ld.x() * ld.x() > 0.001) ? 0.0 : Math.atan2(ld.x(), -ld.y());
         this.setPower(this.ZAngle, class_2350.field_11034);
         this.setPower(-this.ZAngle, class_2350.field_11039);
         this.setPower(this.XAngle, class_2350.field_11035);
         this.setPower(-this.XAngle, class_2350.field_11043);
      }
   }

   public void randomNudge() {
      class_243 v = VecHelper.offsetRandomly(new class_243(0.0, 0.0, 0.0), this.field_11863.field_9229, 0.2F);
      this.angleVelocities.set(v.field_1352, v.field_1351, v.field_1350);
      this.eulerAngles.set(0.0, 0.0, this.field_11863.field_9229.method_43057() * Math.PI * 2.0);
   }

   void animateClientRotation(SubLevel subLevel, Pose3dc pose) {
      this.previousAngles.set(this.eulerAngles);
      Vector3d shellVelocity = this.getShellVelocity(subLevel);
      Vector3d acceleration = new Vector3d();
      if (this.updateVisualRotation) {
         this.addGravityTorque(pose, acceleration);
      }

      class_243 globalPosition = pose.transformPosition(class_243.method_24953(this.method_11016()));
      this.compassTarget.update(globalPosition, this.field_11863);
      Vector3d target = new Vector3d();
      this.compassTarget.getTarget(target);
      this.addCompassTorque(pose, acceleration, target);
      if (this.compassTarget.isRandom()) {
         acceleration.z = acceleration.z + (2.0F * this.field_11863.field_9229.method_43057() - 1.0F) * 2.1;
      }

      acceleration.div(this.angleInertia);
      Vector3d relativeVelocity = this.angleVelocities.add(shellVelocity, new Vector3d());
      Vector3d currentDamping = relativeVelocity.mul(this.angleDamping);
      this.angleVelocities.add(acceleration).sub(currentDamping);
      Vector3d totalVelocity = this.angleVelocities.add(shellVelocity, new Vector3d());
      this.eulerAngles.add(totalVelocity);
      this.collide(this.eulerAngles, totalVelocity, 1, Math.abs(Math.toRadians(this.axisBehaviour.primaryValue)));
      this.collide(this.eulerAngles, totalVelocity, 0, Math.abs(Math.toRadians(this.axisBehaviour.secondaryValue)));
      totalVelocity.sub(shellVelocity, this.angleVelocities);
   }

   void addGravityTorque(Pose3dc pose, Vector3d torque) {
      Vector3dc globalPosition = Sable.HELPER.projectOutOfSubLevel(this.field_11863, JOMLConversion.atCenterOf(this.method_11016()));
      Vector3d localGravity = new Vector3d(DimensionPhysicsData.getGravity(this.field_11863, globalPosition));
      this.transformBaseInverse(localGravity, pose);
      this.transformPrimaryInverse(localGravity);
      Vector3d localDown = new Vector3d(0.0, -1.0, 0.0).rotateX(this.eulerAngles.y);
      Vector3d localTorque = localDown.cross(localGravity);
      torque.x = torque.x + localTorque.z;
      torque.y = torque.y + localTorque.x;
   }

   void addCompassTorque(Pose3dc pose, Vector3d torque, Vector3d target) {
      this.transformBaseInverse(target, pose);
      this.transformPrimaryInverse(target);
      this.transformSecondaryInverse(target);
      this.transformCompassInverse(target);
      Vector3d localTorque = new Vector3d(0.0, 0.0, -1.0).cross(target);
      torque.z = torque.z + localTorque.y;
   }

   private Vector3d getShellVelocity(SubLevel subLevel) {
      Vector3d shellVelocity = new Vector3d();
      if (subLevel != null) {
         Pose3d pose = subLevel.logicalPose();
         if (this.lastShellOrientation == null) {
            this.lastShellOrientation = new Quaterniond(pose.orientation());
         } else {
            Quaterniond rotationDiff = this.lastShellOrientation.div(pose.orientation(), new Quaterniond());
            Vector3d angularVelocity = new Vector3d(rotationDiff.x, rotationDiff.y, rotationDiff.z).mul(2.0);
            this.transformBaseInverse(angularVelocity, pose);
            shellVelocity.x = angularVelocity.z;
            this.transformPrimaryInverse(angularVelocity);
            shellVelocity.y = angularVelocity.x;
            this.transformSecondaryInverse(angularVelocity);
            shellVelocity.z = angularVelocity.y;
            this.lastShellOrientation.set(pose.orientation());
         }
      } else {
         this.lastShellOrientation = null;
      }

      return shellVelocity;
   }

   private void collide(Vector3d position, Vector3d velocity, int index, double limit) {
      double p = position.get(index);
      double v = velocity.get(index);
      double m = p > 0.0 ? 1.0 : -1.0;
      p *= m;
      v *= m;
      if (p >= limit) {
         p = limit;
         if (v > 0.0) {
            v *= -0.9;
         }
      }

      position.setComponent(index, p * m);
      velocity.setComponent(index, v * m);
   }

   private void setPower(double angle, class_2350 dir) {
      boolean alongPrimary = dir.method_10166() == this.method_11010().method_11654(GimbalSensorBlock.HORIZONTAL_AXIS);
      float angleLimit = alongPrimary ? this.axisBehaviour.primaryValue : this.axisBehaviour.secondaryValue;
      int newPower = angleLimit == 0.0F ? 0 : Math.max(Math.min((int)(14.5 * angle / Math.toRadians(angleLimit) + 0.5), 15), 0);
      if (this.redstoneMap.get(dir) != newPower) {
         this.redstoneMap.put(dir, newPower);
         this.field_11863.method_8452(this.field_11867, this.method_11010().method_26204());
         this.field_11863.method_8452(this.field_11867.method_10093(dir), this.method_11010().method_26204());
      }
   }

   public Quaternionf getBaseQuaternion() {
      Quaternionf Q = new Quaternionf();
      float angle = class_2350.method_10169((class_2351)this.method_11010().method_11654(GimbalSensorBlock.HORIZONTAL_AXIS), class_2352.field_11056)
         .method_10144();
      Q.rotateY((float)Math.toRadians(angle));
      return Q;
   }

   public Quaternionf applyPrimaryQuaternion(Quaternionf Q, float partialTick) {
      Q.rotateZ(this.lerp((float)this.previousAngles.x, (float)this.eulerAngles.x, partialTick));
      return Q;
   }

   public Quaternionf applySecondaryQuaternion(Quaternionf Q, float partialTick) {
      Q.rotateX(this.lerp((float)this.previousAngles.y, (float)this.eulerAngles.y, partialTick));
      return Q;
   }

   public Quaternionf applyCompassQuaternion(Quaternionf Q, float partialTick) {
      Q.rotateY(this.lerp((float)this.previousAngles.z, (float)this.eulerAngles.z, partialTick));
      return Q;
   }

   private Vector3d transformBaseInverse(Vector3d v, Pose3dc ctx) {
      float angle = class_2350.method_10169((class_2351)this.method_11010().method_11654(GimbalSensorBlock.HORIZONTAL_AXIS), class_2352.field_11056)
         .method_10144();
      ctx.orientation().transformInverse(v);
      v.rotateY(-Math.toRadians(angle));
      return v;
   }

   private Vector3d transformPrimaryInverse(Vector3d v) {
      v.rotateZ(-this.eulerAngles.x);
      return v;
   }

   private Vector3d transformSecondaryInverse(Vector3d v) {
      v.rotateX(-this.eulerAngles.y);
      return v;
   }

   private Vector3d transformCompassInverse(Vector3d v) {
      v.rotateY(-this.eulerAngles.z);
      return v;
   }

   float lerp(float a, float b, float t) {
      return a * (1.0F - t) + b * t;
   }

   public int getPower(class_2350 dir) {
      return this.redstoneMap.get(dir);
   }

   public double getZAngle() {
      return this.ZAngle;
   }

   public double getXAngle() {
      return this.XAngle;
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.write(tag, registries, clientPacket);
      class_2487 powers = new class_2487();

      for (Entry<class_2350, Integer> entry : this.redstoneMap.entrySet()) {
         powers.method_10569(entry.getKey().method_10151(), entry.getValue());
      }

      if (!clientPacket) {
         tag.method_10548("Angle1", (float)this.eulerAngles.x);
         tag.method_10548("Angle2", (float)this.eulerAngles.y);
         tag.method_10548("Angle3", (float)this.eulerAngles.z);
         tag.method_10548("Vel1", (float)this.angleVelocities.x);
         tag.method_10548("Vel2", (float)this.angleVelocities.y);
         tag.method_10548("Vel3", (float)this.angleVelocities.z);
      }

      tag.method_10549("x_angle", this.XAngle);
      tag.method_10549("zz_angle", this.ZAngle);
      tag.method_10566("Powers", powers);
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.read(tag, registries, clientPacket);
      if (tag.method_10545("Powers")) {
         class_2487 powers = (class_2487)tag.method_10580("Powers");

         for (Entry<class_2350, Integer> entry : this.redstoneMap.entrySet()) {
            entry.setValue(powers.method_10550(entry.getKey().method_10151()));
         }
      }

      if (!clientPacket) {
         float x = tag.method_10583("Angle1");
         float y = tag.method_10583("Angle2");
         float z = tag.method_10583("Angle3");
         this.eulerAngles = new Vector3d(x, y, z);
         x = tag.method_10583("Vel1");
         y = tag.method_10583("Vel2");
         z = tag.method_10583("Vel3");
         this.angleVelocities = new Vector3d(x, y, z);
      }

      this.XAngle = tag.method_10574("x_angle");
      this.ZAngle = tag.method_10574("z_angle");
   }

   public boolean addToGoggleTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      class_2561 x = SimLang.text("%.2f".formatted(Math.toDegrees(this.getXAngle()))).style(class_124.field_1061).component();
      class_2561 z = SimLang.text("%.2f".formatted(Math.toDegrees(this.getZAngle()))).style(class_124.field_1078).component();
      SimLang.blockName(this.method_11010()).forGoggles(tooltip, 1);
      SimLang.translate("gimbal_sensor.x_angle", x).style(class_124.field_1080).forGoggles(tooltip, 2);
      SimLang.translate("gimbal_sensor.z_angle", z).style(class_124.field_1080).forGoggles(tooltip, 2);
      return true;
   }

   static class CompassTarget {
      private final Vector3d target = new Vector3d(0.0, 0.0, 0.0);
      private final Vector3d randomTarget = new Vector3d(0.0, 0.0, 0.0);
      private int randomTargetTimer = 0;
      private double randomTargetLength = 3.0;
      private boolean isRandom = false;

      public void update(class_243 pos, class_1937 level) {
         this.isRandom = !level.method_8597().comp_645();
         if (!this.isRandom) {
            this.target.set(0.0, 0.0, -1.0);
         } else {
            class_5819 r = level.field_9229;
            if (this.randomTargetTimer-- < 0) {
               float radius = 1.0F;
               this.randomTarget.set((r.method_43057() - 0.5F) * 2.0F * 1.0F, (r.method_43057() - 0.5F) * 2.0F * 1.0F, (r.method_43057() - 0.5F) * 2.0F * 1.0F);
               this.randomTargetTimer = level.field_9229.method_43051(5, 15);
            }

            float nudge = 0.3F;
            this.randomTarget.add((r.method_43057() - 0.5F) * 2.0F * 0.3F, (r.method_43057() - 0.5F) * 2.0F * 0.3F, (r.method_43057() - 0.5F) * 2.0F * 0.3F);
            this.randomTarget.normalize();
            double step = 0.5;
            this.target.mul(0.5).fma(0.5, this.randomTarget);
            this.target.normalize();
         }
      }

      public boolean isRandom() {
         return this.isRandom;
      }

      public void setRandomTargetLength(double s) {
         this.randomTargetLength = s;
      }

      public Vector3d getTarget(Vector3d v) {
         return this.target.mul(this.isRandom() ? this.randomTargetLength : 1.0, v);
      }
   }

   public static class DualGimbalSensorValueBox extends Dual {
      protected class_2350 direction = class_2350.field_11036;

      public DualGimbalSensorValueBox(boolean first) {
         super(first);
      }

      public class_243 getLocalOffset(class_1936 var1, class_2338 var2, class_2680 var3) {
         class_243 var4 = this.getSouthLocation();
         var4 = VecHelper.rotateCentered(var4, AngleHelper.horizontalAngle(this.getSide()), class_2351.field_11052);
         return VecHelper.rotateCentered(var4, AngleHelper.verticalAngle(this.getSide()), class_2351.field_11048);
      }

      protected class_243 getSouthLocation() {
         return VecHelper.voxelSpace(8.0, 8.0, 16.0);
      }

      public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
         float var5 = AngleHelper.horizontalAngle(this.getSide()) + 180.0F;
         float var6 = this.getSide() == class_2350.field_11036 ? 90.0F : (this.getSide() == class_2350.field_11033 ? 270.0F : 0.0F);
         ((PoseTransformStack)TransformStack.of(var4).rotateYDegrees(var5)).rotateXDegrees(var6);
      }

      public boolean shouldRender(class_1936 var1, class_2338 var2, class_2680 var3) {
         return super.shouldRender(var1, var2, var3) && this.isSideActive(var3, this.getSide());
      }

      public boolean testHit(class_1936 level, class_2338 pos, class_2680 state, class_243 localHit) {
         class_243 offset = this.getLocalOffset(level, pos, state);
         return offset == null ? false : localHit.method_1022(offset) < this.scale / 1.5F;
      }

      protected boolean isSideActive(class_2680 state, class_2350 direction) {
         boolean a = direction.method_10166() == state.method_11654(GimbalSensorBlock.HORIZONTAL_AXIS);
         return direction.method_10166().method_10179() && a == this.first;
      }

      public class_2350 getSide() {
         return class_2350.field_11043;
      }
   }

   public static class GimbalSensorScrollValueBehaviour extends ScrollValueBehaviour {
      protected class_2350 lastSide = class_2350.field_11043;
      protected int primaryValue;
      protected int secondaryValue;
      protected Function<Integer, String> formatter;
      protected int min;
      protected int max;

      public GimbalSensorScrollValueBehaviour(GimbalSensorBlockEntity be) {
         super(class_2561.method_43471("create.kinetics.valve_handle.rotated_angle"), be, new GimbalSensorBlockEntity.GimbalSensorValueBox(be));
         this.withFormatter(this.formatter = v -> Math.abs(v) + class_2561.method_43471("create.generic.unit.degrees").getString());
         this.primaryValue = 0;
         this.secondaryValue = 0;
      }

      public ScrollValueBehaviour between(int min, int max) {
         this.min = min;
         this.max = max;
         return super.between(min, max);
      }

      public boolean isPrimaryAxis() {
         class_2351 blockAxis = (class_2351)this.blockEntity.method_11010().method_11654(GimbalSensorBlock.HORIZONTAL_AXIS);
         return this.lastSide.method_10166().method_10179() && this.lastSide.method_10166() != blockAxis;
      }

      public ValueSettingsBoard createBoard(class_1657 player, class_3965 hitResult) {
         ImmutableList<class_2561> rows = ImmutableList.of(
            class_2561.method_43470("⟳").method_27692(class_124.field_1067), class_2561.method_43470("⟲").method_27692(class_124.field_1067)
         );
         return new ValueSettingsBoard(this.label, 90, 15, rows, new ValueSettingsFormatter(this::formatValue));
      }

      public void setValueSettings(class_1657 player, ValueSettings valueSetting, boolean ctrlHeld) {
         int value = Math.max(0, valueSetting.value());
         if (!valueSetting.equals(this.getValueSettings())) {
            this.playFeedbackSound(this);
         }

         this.setValue(valueSetting.row() == 0 ? -value : value);
      }

      public ValueSettings getValueSettings() {
         return new ValueSettings(this.getValue() < 0 ? 0 : 1, Math.abs(this.getValue()));
      }

      public class_5250 formatValue(ValueSettings settings) {
         return SimLang.number(Math.max(0, Math.abs(settings.value()))).add(class_2561.method_43471("create.generic.unit.degrees")).component();
      }

      public void write(class_2487 nbt, boolean clientPacket) {
         nbt.method_10569("ScrollValue1", this.primaryValue);
         nbt.method_10569("ScrollValue2", this.secondaryValue);
         super.write(nbt, SimRegistryAccess.of(this.getWorld()), clientPacket);
      }

      public void read(class_2487 nbt, boolean clientPacket) {
         this.primaryValue = nbt.method_10550("ScrollValue1");
         this.secondaryValue = nbt.method_10550("ScrollValue2");
         super.read(nbt, SimRegistryAccess.of(this.getWorld()), clientPacket);
      }

      public boolean writeToClipboard(class_2487 tag, class_2350 side) {
         if (!this.acceptsValueSettings()) {
            return false;
         } else {
            tag.method_10569("ScrollValue1", this.primaryValue);
            tag.method_10569("ScrollValue2", this.secondaryValue);
            return true;
         }
      }

      public boolean readFromClipboard(class_2487 tag, class_1657 player, class_2350 side, boolean simulate) {
         if (!this.acceptsValueSettings()) {
            return false;
         } else if (!tag.method_10545("ScrollValue1") || !tag.method_10545("ScrollValue2")) {
            return true;
         } else if (simulate) {
            return true;
         } else {
            this.primaryValue = tag.method_10550("ScrollValue1");
            this.secondaryValue = tag.method_10550("ScrollValue2");
            this.blockEntity.method_5431();
            this.blockEntity.sendData();
            return true;
         }
      }

      public int getValue() {
         return this.isPrimaryAxis() ? this.primaryValue : this.secondaryValue;
      }

      public void setValue(int value) {
         value = class_3532.method_15340(value, this.min, this.max);
         if (value != this.getValue()) {
            if (this.isPrimaryAxis()) {
               this.primaryValue = value;
            } else {
               this.secondaryValue = value;
            }

            this.blockEntity.method_5431();
            this.blockEntity.sendData();
         }
      }

      public String formatValue() {
         return this.formatter.apply(this.getValue());
      }
   }

   public static class GimbalSensorValueBox extends Sided {
      GimbalSensorBlockEntity be;

      public GimbalSensorValueBox(GimbalSensorBlockEntity be) {
         this.be = be;
      }

      public Sided fromSide(class_2350 direction) {
         this.direction = direction;
         this.be.axisBehaviour.lastSide = direction;
         return this;
      }

      protected boolean isSideActive(class_2680 state, class_2350 direction) {
         boolean a = direction.method_10166() == state.method_11654(GimbalSensorBlock.HORIZONTAL_AXIS);
         return direction.method_10166().method_10179();
      }

      protected class_243 getSouthLocation() {
         return VecHelper.voxelSpace(8.0, 8.0, 16.0);
      }

      public boolean testHit(class_1936 level, class_2338 pos, class_2680 state, class_243 localHit) {
         class_243 offset = this.getLocalOffset(level, pos, state);
         return offset == null ? false : localHit.method_1022(offset) < this.scale / 1.5F;
      }
   }
}
