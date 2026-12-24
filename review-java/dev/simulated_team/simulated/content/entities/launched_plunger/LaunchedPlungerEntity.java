package dev.simulated_team.simulated.content.entities.launched_plunger;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.entity.EntitySubLevelUtil;
import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.FreeConstraintConfiguration;
import dev.ryanhcode.sable.api.physics.constraint.PhysicsConstraintHandle;
import dev.ryanhcode.sable.api.physics.force.ForceTotal;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import dev.simulated_team.simulated.index.SimEntityDataSerializers;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.mixin_interface.PlayerLaunchedPlungerExtension;
import dev.simulated_team.simulated.service.SimConfigService;
import java.util.Optional;
import java.util.UUID;
import net.createmod.catnip.math.VecHelper;
import net.createmod.catnip.nbt.NBTHelper;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1657;
import net.minecraft.class_1676;
import net.minecraft.class_1682;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2512;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3218;
import net.minecraft.class_3419;
import net.minecraft.class_3965;
import net.minecraft.class_9109;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_2183.class_2184;
import net.minecraft.class_2945.class_9222;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class LaunchedPlungerEntity extends class_1682 {
   public static final class_2940<Optional<UUID>> OTHER_PLUNGER = class_2945.method_12791(LaunchedPlungerEntity.class, class_2943.field_13313);
   public static final class_2940<Integer> OTHER_PLUNGER_ID = class_2945.method_12791(LaunchedPlungerEntity.class, class_2943.field_13327);
   public static final class_2940<class_2350> PLUNGED_DIRECTION = class_2945.method_12791(LaunchedPlungerEntity.class, class_2943.field_13321);
   public static final class_2940<class_2338> PLUNGED_BLOCK_POS = class_2945.method_12791(LaunchedPlungerEntity.class, class_2943.field_13324);
   public static final class_2940<Boolean> IS_PLUNGED = class_2945.method_12791(LaunchedPlungerEntity.class, class_2943.field_13323);
   public static final class_2940<Boolean> IS_FIRST = class_2945.method_12791(LaunchedPlungerEntity.class, class_2943.field_13323);
   public static final class_2940<class_243> TARGET_POS = class_2945.method_12791(LaunchedPlungerEntity.class, SimEntityDataSerializers.VEC3);
   private static final double CLIENT_VELOCITY_SMOOTHING_ALPHA = 0.7;
   private final float animationOffset = (float)(Math.random() * 50.0);
   private final ForceTotal forceTotal = new ForceTotal();
   private final ForceTotal otherForceTotal = new ForceTotal();
   private class_243 previousClientPosition = class_243.field_1353;
   private class_243 previousClientSmoothedVelocity = class_243.field_1353;
   private class_243 clientSmoothedVelocity = class_243.field_1353;
   private class_243 prevTargetPos = class_243.field_1353;
   private LaunchedPlungerEntity cachedOtherPlunger;
   private int plungedTime = 0;
   private boolean addedToPlungerHandler = false;
   private PhysicsConstraintHandle constraint;
   private static final class_9109 DEFLECTION = (projectile, entity, randomSource) -> {
      class_243 target = class_243.field_1353;
      if (entity instanceof LaunchedPlungerEntity launchedPlungerEntity) {
         target = launchedPlungerEntity.getData(TARGET_POS);
         target = target.method_1020(entity.method_19538());
      }

      projectile.method_18799(projectile.method_18798().method_1021(0.8).method_1019(target.method_1029().method_1021(0.5)));
   };

   public LaunchedPlungerEntity(class_1299<? extends LaunchedPlungerEntity> entityType, class_1937 level) {
      super(entityType, level);
   }

   public static LaunchedPlungerEntity create(class_1299<? extends LaunchedPlungerEntity> entityType, class_1937 world) {
      return new LaunchedPlungerEntity(entityType, world);
   }

   protected void method_5693(class_9222 builder) {
      builder.method_56912(OTHER_PLUNGER_ID, -1);
      builder.method_56912(TARGET_POS, class_243.field_1353);
      builder.method_56912(OTHER_PLUNGER, Optional.empty());
      builder.method_56912(PLUNGED_BLOCK_POS, class_2338.field_10980);
      builder.method_56912(IS_FIRST, Boolean.FALSE);
      builder.method_56912(PLUNGED_DIRECTION, class_2350.field_11036);
      builder.method_56912(IS_PLUNGED, false);
   }

   public void method_5773() {
      class_1937 level = this.method_37908();
      if (!level.field_9236 && !this.addedToPlungerHandler) {
         LaunchedPlungerServerHandler.addLaunchedPlunger(level, this);
         this.addedToPlungerHandler = true;
      }

      super.method_5773();
      class_1297 owner = this.method_24921();
      if (owner == null) {
         this.method_31472();
      } else {
         LaunchedPlungerEntity other = this.getOther();
         if (!level.field_9236 && other != null) {
            this.setData(TARGET_POS, other.method_19538());
            double distance = Math.sqrt(Sable.HELPER.distanceSquaredWithSubLevels(level, this.method_19538(), other.method_19538()));
            if (distance > ((Integer)SimConfigService.INSTANCE.server().equipment.maxPlungerLauncherRange.get()).intValue()) {
               this.method_31472();
            }
         } else {
            this.setData(TARGET_POS, class_243.field_1353);
            if (level.field_9236) {
               if (owner instanceof class_1657 player) {
                  PlayerLaunchedPlungerExtension duck = (PlayerLaunchedPlungerExtension)player;
                  duck.simulated$setLaunchedPlunger(this);
               }
            } else if (((Optional)this.method_5841().method_12789(OTHER_PLUNGER)).isPresent()
               || ((Optional)this.method_5841().method_12789(OTHER_PLUNGER)).isEmpty()
                  && owner instanceof class_1657 player
                  && !player.method_24518((class_1792)SimItems.PLUNGER_LAUNCHER.get())) {
               this.method_31472();
            } else if (((Optional)this.method_5841().method_12789(OTHER_PLUNGER)).isEmpty()
               && owner instanceof class_1657 player
               && player.method_24518((class_1792)SimItems.PLUNGER_LAUNCHER.get())) {
               double distance = Math.sqrt(Sable.HELPER.distanceSquaredWithSubLevels(this.method_37908(), this.method_19538(), player.method_19538()));
               if (distance > ((Integer)SimConfigService.INSTANCE.server().equipment.maxPlungerLauncherRange.get()).intValue()) {
                  this.method_31472();
               }
            }
         }

         if (this.<Boolean>getData(IS_PLUNGED)) {
            this.method_18799(class_243.field_1353);
            this.method_5702(
               class_2184.field_9853,
               this.method_19538().method_1019(class_243.method_24954(this.<class_2350>getData(PLUNGED_DIRECTION).method_10163()).method_1021(0.05F))
            );
            if (this.field_5953) {
               this.plungedTime = 20;
            } else if (this.plungedTime < 20) {
               this.plungedTime++;
            }

            class_2338 plungedPos = this.getData(PLUNGED_BLOCK_POS);
            if (level.method_8477(plungedPos) && level.method_8320(plungedPos).method_26215()) {
               SubLevel containing = Sable.HELPER.getContaining(this);
               if (containing != null) {
                  EntitySubLevelUtil.kickEntity(containing, this);
               }

               this.resetPlunged();
               level.method_43128(
                  null,
                  this.method_23317(),
                  this.method_23318(),
                  this.method_23321(),
                  SimSoundEvents.PLUNGER_RELEASE.event(),
                  class_3419.field_15248,
                  1.0F,
                  1.0F
               );
            }
         }

         if (level.field_9236) {
            this.tickSmoothing();
         }
      }
   }

   private void tickSmoothing() {
      class_243 movement = this.method_19538().method_1020(this.previousClientPosition);
      this.previousClientPosition = this.method_19538();
      this.previousClientSmoothedVelocity = this.clientSmoothedVelocity;
      this.clientSmoothedVelocity = this.clientSmoothedVelocity.method_1019(movement.method_1020(this.clientSmoothedVelocity).method_1021(0.7));
   }

   public class_243 getAttachmentPos(float partialTick) {
      class_243 pos = this.method_30950(partialTick);
      if (this.isPlunged()) {
         pos = pos.method_1019(class_243.method_24954(this.<class_2350>getData(PLUNGED_DIRECTION).method_10163()).method_1021(0.6));
      }

      return pos;
   }

   public class_243 getAttachmentPos() {
      class_243 pos = this.method_19538();
      if (this.isPlunged()) {
         pos = pos.method_1019(class_243.method_24954(this.<class_2350>getData(PLUNGED_DIRECTION).method_10163()).method_1021(0.6));
      }

      return pos;
   }

   public void physicsTick(ServerSubLevel subLevel, RigidBodyHandle handle, double timeStep) {
      LaunchedPlungerEntity otherPlunger = this.getOther();
      if (otherPlunger != null && this.isPlunged() && otherPlunger.isPlunged()) {
         ServerSubLevel otherSubLevel = (ServerSubLevel)Sable.HELPER.getContaining(otherPlunger);
         if (subLevel == otherSubLevel) {
            return;
         }

         RigidBodyHandle otherHandle = otherSubLevel != null ? RigidBodyHandle.of(otherSubLevel) : null;
         if (otherSubLevel == null || this.method_5628() > otherPlunger.method_5628()) {
            class_243 attachmentPos = subLevel.logicalPose().transformPosition(this.getAttachmentPos());
            class_243 otherAttachmentPos = otherPlunger.getAttachmentPos();
            if (otherSubLevel != null) {
               otherAttachmentPos = otherSubLevel.logicalPose().transformPosition(otherAttachmentPos);
            }

            Vector3d force = JOMLConversion.toJOML(otherAttachmentPos.method_1020(attachmentPos));
            double maxLength = 12.0;
            if (force.lengthSquared() > 144.0) {
               force.normalize(12.0);
            }

            force.mul(40.0);
            if (force.lengthSquared() < 1.0E-6) {
               return;
            }

            Vector3dc localAttachmentPos1 = JOMLConversion.toJOML(this.getAttachmentPos());
            Vector3d velocity = Sable.HELPER.getVelocity(this.method_37908(), subLevel, localAttachmentPos1, new Vector3d());
            if (otherHandle != null) {
               Vector3d localAttachmentPos2 = JOMLConversion.toJOML(otherPlunger.getAttachmentPos());
               velocity.add(Sable.HELPER.getVelocity(this.method_37908(), otherSubLevel, localAttachmentPos2));
            }

            Vector3d localForce1 = subLevel.logicalPose().transformNormalInverse(force, new Vector3d());
            double inverseNormalMass = subLevel.getMassTracker().getInverseNormalMass(localAttachmentPos1, localForce1);
            if (otherHandle != null) {
               Vector3d localAttachmentPos2 = JOMLConversion.toJOML(otherPlunger.getAttachmentPos());
               Vector3d localForce2 = otherSubLevel.logicalPose().transformNormalInverse(force, new Vector3d());
               inverseNormalMass = Math.max(inverseNormalMass, otherSubLevel.getMassTracker().getInverseNormalMass(localAttachmentPos2, localForce2));
            }

            double scaleFactor = 1.0 / inverseNormalMass * 0.07 * timeStep;
            this.forceTotal.applyImpulseAtPoint(subLevel, localAttachmentPos1, localForce1.mul(scaleFactor));
            handle.applyForcesAndReset(this.forceTotal);
            if (otherHandle != null) {
               Vector3d localForce2 = otherSubLevel.logicalPose().transformNormalInverse(force, new Vector3d()).mul(-scaleFactor);
               this.otherForceTotal.applyImpulseAtPoint(otherSubLevel, JOMLConversion.toJOML(otherPlunger.getAttachmentPos()), localForce2);
               otherHandle.applyForcesAndReset(this.otherForceTotal);
            }
         }

         if (this.constraint == null && otherPlunger.constraint == null) {
            FreeConstraintConfiguration constraintConfig = new FreeConstraintConfiguration(
               JOMLConversion.toJOML(this.getAttachmentPos()), JOMLConversion.toJOML(otherPlunger.getAttachmentPos()), new Quaterniond()
            );
            SubLevelPhysicsSystem physicsSystem = SubLevelPhysicsSystem.get(subLevel.getLevel());
            this.constraint = physicsSystem.getPipeline().addConstraint(subLevel, (ServerSubLevel)Sable.HELPER.getContaining(otherPlunger), constraintConfig);

            for (ConstraintJointAxis axis : ConstraintJointAxis.LINEAR) {
               this.constraint.setMotor(axis, 0.0, 0.0, 1.0, false, 50.0);
            }

            for (ConstraintJointAxis axis : ConstraintJointAxis.ANGULAR) {
               this.constraint.setMotor(axis, 0.0, 0.0, 0.25, false, 50.0);
            }
         }
      }
   }

   public class_243 method_31166(float partialTicks) {
      return this.getAttachmentPos(partialTicks);
   }

   protected class_238 method_33332() {
      class_238 bb = this.method_18377(this.method_18376()).method_30757(this.method_19538());
      return bb.method_989(0.0, -bb.method_17940() / 2.0, 0.0);
   }

   private void removeConstraint() {
      if (this.constraint != null) {
         this.constraint.remove();
         this.constraint = null;
      }
   }

   public int getPlungedTime() {
      return this.plungedTime;
   }

   public float getAnimationOffset() {
      return this.animationOffset;
   }

   protected boolean method_26958(class_1297 entity) {
      return false;
   }

   protected void method_24920(@NotNull class_3965 blockHitResult) {
      super.method_24920(blockHitResult);
      this.removeConstraint();
      this.field_5960 = true;
      SubLevel subLevel = Sable.HELPER.getContaining(this.method_37908(), blockHitResult.method_17784());
      class_243 selfPos = this.method_19538();
      class_243 diff = blockHitResult.method_17784().method_1020(this.method_19538());
      if (subLevel != null) {
         selfPos = subLevel.logicalPose().transformPositionInverse(selfPos);
         diff = blockHitResult.method_17784().method_1020(selfPos);
      }

      this.method_18799(diff);
      class_243 nudge = diff.method_1029().method_1021(0.05F);
      this.method_23327(
         selfPos.method_10216() - nudge.method_10216(), selfPos.method_10214() - nudge.method_10214(), selfPos.method_10215() - nudge.method_10215()
      );
      this.setData(IS_PLUNGED, true);
      this.setData(PLUNGED_DIRECTION, blockHitResult.method_17780());
      this.setData(PLUNGED_BLOCK_POS, blockHitResult.method_17777());
      this.method_37908()
         .method_43128(
            null, this.method_23317(), this.method_23318(), this.method_23321(), SimSoundEvents.PLUNGER_PLACE.event(), class_3419.field_15248, 1.0F, 1.0F
         );
   }

   public void method_5650(class_5529 removalReason) {
      this.removeConstraint();
      if (!this.method_37908().field_9236) {
         this.method_5783(SimSoundEvents.PLUNGER_RELEASE.event(), 1.0F, 0.9F + 0.2F * this.method_37908().field_9229.method_43057());
         LaunchedPlungerServerHandler.removeLaunchedPlunger(this.method_37908(), this);
      }

      super.method_5650(removalReason);
      LaunchedPlungerEntity other = this.getOther();
      if (other != null && !other.method_31481()) {
         other.method_31472();
         this.setOther(null);
      }
   }

   protected void method_5652(class_2487 compoundTag) {
      Optional<UUID> other = this.getData(OTHER_PLUNGER);
      other.ifPresent(value -> compoundTag.method_25927("OtherPlunger", value));
      compoundTag.method_10566("PlungedBlockPos", class_2512.method_10692(this.getData(PLUNGED_BLOCK_POS)));
      compoundTag.method_10566("TargetPos", VecHelper.writeNBT(this.getData(TARGET_POS)));
      NBTHelper.writeEnum(compoundTag, "PlungedDir", (class_2350)this.getData(PLUNGED_DIRECTION));
      compoundTag.method_10556("IsPlunged", this.<Boolean>getData(IS_PLUNGED));
      compoundTag.method_10556("IsFirst", this.<Boolean>getData(IS_FIRST));
      super.method_5652(compoundTag);
   }

   protected void method_5749(class_2487 compoundTag) {
      this.setData(IS_PLUNGED, compoundTag.method_10577("IsPlunged"));
      if (compoundTag.method_10545("PlungedDir")) {
         class_2350 direction = (class_2350)NBTHelper.readEnum(compoundTag, "PlungedDir", class_2350.class);
         this.setData(PLUNGED_DIRECTION, direction == null ? class_2350.field_11036 : direction);
      }

      class_2512.method_10691(compoundTag, "PlungedBlockPos").ifPresent(pos -> this.setData(PLUNGED_BLOCK_POS, pos));
      class_2499 targetPos = compoundTag.method_10554("TargetPos", 6);
      if (!targetPos.isEmpty()) {
         this.setData(TARGET_POS, VecHelper.readNBT(targetPos));
      }

      this.setData(IS_FIRST, compoundTag.method_10577("IsFirst"));
      if (compoundTag.method_10545("OtherPlunger")) {
         this.setData(OTHER_PLUNGER, Optional.of(compoundTag.method_25926("OtherPlunger")));
      }

      super.method_5749(compoundTag);
   }

   public void resetPlunged() {
      this.setData(IS_PLUNGED, false);
      this.setData(PLUNGED_DIRECTION, class_2350.field_11036);
      this.setData(PLUNGED_BLOCK_POS, class_2338.field_10980);
      this.field_5960 = false;
   }

   public class_9109 method_56071(class_1676 projectile) {
      this.method_31472();
      return DEFLECTION;
   }

   public boolean method_5698(class_1297 entity) {
      if (entity instanceof class_1657) {
         this.method_31472();
      }

      return true;
   }

   public boolean method_5863() {
      return true;
   }

   public float method_5871() {
      return 0.0F;
   }

   @Nullable
   public class_1799 method_31480() {
      return null;
   }

   public boolean method_5715() {
      return true;
   }

   public LaunchedPlungerEntity getOther() {
      if (this.cachedOtherPlunger != null && this.cachedOtherPlunger.method_5805()) {
         return this.cachedOtherPlunger;
      } else {
         if (!this.method_37908().field_9236) {
            Optional<UUID> otherID = this.getData(OTHER_PLUNGER);
            if (otherID.isPresent()) {
               class_1297 entity = ((class_3218)this.method_37908()).method_14190(otherID.get());
               if (entity instanceof LaunchedPlungerEntity) {
                  this.setData(OTHER_PLUNGER_ID, entity.method_5628());
                  this.cachedOtherPlunger = (LaunchedPlungerEntity)entity;
               } else {
                  this.setData(OTHER_PLUNGER_ID, -1);
               }
            }
         } else {
            int otherID = this.<Integer>getData(OTHER_PLUNGER_ID);
            if (otherID != -1) {
               class_1297 entity = this.method_37908().method_8469(otherID);
               if (entity instanceof LaunchedPlungerEntity) {
                  this.cachedOtherPlunger = (LaunchedPlungerEntity)entity;
               }
            }
         }

         return this.cachedOtherPlunger;
      }
   }

   public void setOther(LaunchedPlungerEntity other) {
      this.cachedOtherPlunger = other;
      this.setData(OTHER_PLUNGER, Optional.ofNullable(other == null ? null : other.method_5667()));
      this.setData(OTHER_PLUNGER_ID, other == null ? -1 : other.method_5628());
   }

   @NotNull
   public class_243 getTarget() {
      return this.getClientTarget(1.0F);
   }

   @NotNull
   public class_243 getClientTarget(float pt) {
      if (this.method_37908().method_8608()) {
         if (this.field_5953) {
            this.prevTargetPos = this.getData(TARGET_POS);
         }

         return this.prevTargetPos = VecHelper.lerp(pt, this.prevTargetPos, this.getData(TARGET_POS));
      } else {
         return this.getData(TARGET_POS);
      }
   }

   public void method_5651(class_2487 compound) {
      super.method_5651(compound);
      this.method_7432(null);
      this.field_22478 = null;
   }

   public boolean isPlunged() {
      return this.<Boolean>getData(IS_PLUNGED);
   }

   public <T> T getData(class_2940<T> accessor) {
      return (T)this.field_6011.method_12789(accessor);
   }

   public <T> void setData(class_2940<T> accessor, T value) {
      this.field_6011.method_12778(accessor, value);
   }

   public class_243 getClientSmoothedVelocity(float partialTicks) {
      return this.previousClientSmoothedVelocity.method_35590(this.clientSmoothedVelocity, partialTicks);
   }
}
