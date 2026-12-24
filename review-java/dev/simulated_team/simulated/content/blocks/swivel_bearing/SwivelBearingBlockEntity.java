package dev.simulated_team.simulated.content.blocks.swivel_bearing;

import com.simibubi.create.content.contraptions.AssemblyException;
import com.simibubi.create.content.contraptions.IDisplayAssemblyExceptions;
import com.simibubi.create.content.contraptions.bearing.BearingBlock;
import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.ICogWheel;
import com.simibubi.create.content.kinetics.transmission.sequencer.SequencerInstructions;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.CenteredSideValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.INamedIconOptions;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollOptionBehaviour;
import com.simibubi.create.foundation.gui.AllIcons;
import com.simibubi.create.foundation.item.TooltipHelper;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.SubLevelAssemblyHelper;
import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.physics.PhysicsPipeline;
import dev.ryanhcode.sable.api.physics.constraint.RotaryConstraintConfiguration;
import dev.ryanhcode.sable.api.physics.constraint.RotaryConstraintHandle;
import dev.ryanhcode.sable.api.schematic.SubLevelSchematicSerializationContext;
import dev.ryanhcode.sable.api.schematic.SubLevelSchematicSerializationContext.SchematicMapping;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import dev.simulated_team.simulated.config.server.physics.SimPhysics;
import dev.simulated_team.simulated.content.blocks.swivel_bearing.link_block.SwivelBearingPlateBlock;
import dev.simulated_team.simulated.content.blocks.swivel_bearing.link_block.SwivelBearingPlateBlockEntity;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.util.SimAssemblyHelper;
import dev.simulated_team.simulated.util.SimLevelUtil;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import dev.simulated_team.simulated.util.assembly.SimAssemblyException;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraBlockPos;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BiPredicate;
import net.createmod.catnip.lang.FontHelper.Palette;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_124;
import net.minecraft.class_1923;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2470;
import net.minecraft.class_2487;
import net.minecraft.class_2512;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3218;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_4538;
import net.minecraft.class_5250;
import net.minecraft.class_5819;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class SwivelBearingBlockEntity extends KineticBlockEntity implements ExtraKinetics, IDisplayAssemblyExceptions, BlockEntitySubLevelActor {
   private static final class_5250 SCROLL_OPTION_TITLE = class_2561.method_43471("simulated.scroll_option.swivel_default_locked");
   @NotNull
   private final SwivelBearingBlockEntity.SwivelBearingCogwheelBlockEntity cogwheel;
   public boolean assembleNextTick;
   protected AssemblyException lastException;
   private double lastTargetAngleDegrees = 0.0;
   private double targetAngleDegrees = 0.0;
   private double sequencedAngleLimit = -1.0;
   @Nullable
   private UUID subLevelID;
   @Nullable
   private class_2338 swivelPlatePos;
   @Nullable
   private RotaryConstraintHandle handle;
   private boolean assembling;
   private ScrollOptionBehaviour<SwivelBearingBlockEntity.LockingSetting> lockedDefaultOption;

   public SwivelBearingBlockEntity(class_2591<?> typeIn, class_2338 pos, class_2680 state) {
      super(typeIn, pos, state);
      this.assembleNextTick = false;
      this.cogwheel = new SwivelBearingBlockEntity.SwivelBearingCogwheelBlockEntity(typeIn, pos, state, this);
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      super.addBehaviours(behaviours);
      this.lockedDefaultOption = new ScrollOptionBehaviour(
         SwivelBearingBlockEntity.LockingSetting.class,
         SCROLL_OPTION_TITLE,
         this,
         new SwivelBearingBlockEntity.SelectionModeValueBox(this::isValidForOptionPanel)
      );
      this.lockedDefaultOption.value = 1;
      behaviours.add(this.lockedDefaultOption);
   }

   private boolean isValidForOptionPanel(class_2680 state, class_2350 direction) {
      class_2350 facing = (class_2350)state.method_11654(SwivelBearingBlock.FACING);
      class_2351 currentAxis = facing.method_10166();
      return direction.method_10166() != currentAxis;
   }

   public void tick() {
      class_1937 level = this.method_10997();
      super.tick();
      this.cogwheel.tick();
      if (level.field_9236) {
         if (this.isTooFast()) {
            this.playGrindingEffect();
         }
      } else {
         if (this.assembleNextTick) {
            if (!this.isAssembled()) {
               this.assemble();
            } else {
               this.disassemble();
            }
         }

         ServerSubLevel attached = (ServerSubLevel)this.getAttachedSubLevel();
         int bestSignal = this.field_11863.method_49804(this.method_11016());
         boolean shouldLock = ((SwivelBearingBlockEntity.LockingSetting)this.lockedDefaultOption.get()).shouldLock(bestSignal);
         if (shouldLock && !this.isLocking()) {
            this.field_11863.method_8501(this.method_11016(), (class_2680)this.method_11010().method_11657(class_2741.field_12484, true));
            if (this.handle != null) {
               this.reattachConstraint(attached, false);
            }

            if (attached != null && this.getPlatePos() != null) {
               class_2680 plateBlock = this.field_11863.method_8320(this.getPlatePos());
               if (plateBlock.method_27852((class_2248)SimBlocks.SWIVEL_BEARING_LINK_BLOCK.get())) {
                  this.setTargetAngleFromCurrentOrientation(plateBlock, attached);
               }
            }
         } else if (!shouldLock && this.isLocking()) {
            this.field_11863.method_8501(this.method_11016(), (class_2680)this.method_11010().method_11657(class_2741.field_12484, false));
            if (this.handle != null) {
               this.reattachConstraint(attached, false);
            }
         }

         if (this.getSubLevelID() != null) {
            this.checkPersistence(this.getSubLevelID());
         }

         this.lastTargetAngleDegrees = this.targetAngleDegrees;
         float angularSpeed = convertToAngular(this.limitCogSpeed(this.cogwheel.getSpeed()));
         boolean shouldUpdateAngle = this.isAssembled();
         if (this.sequencedAngleLimit >= 0.0) {
            angularSpeed = (float)class_3532.method_15350(angularSpeed, -this.sequencedAngleLimit, this.sequencedAngleLimit);
            this.sequencedAngleLimit = Math.max(0.0, this.sequencedAngleLimit - Math.abs(angularSpeed));
         } else {
            SubLevelPhysicsSystem physicsSystem = SubLevelPhysicsSystem.get(this.field_11863);
            if (physicsSystem == null || physicsSystem.getPaused()) {
               shouldUpdateAngle = false;
            }
         }

         if (shouldUpdateAngle) {
            if (((class_2350)this.method_11010().method_11654(SwivelBearingBlock.FACING)).method_10171() == class_2352.field_11060) {
               angularSpeed *= -1.0F;
            }

            this.targetAngleDegrees += angularSpeed;
            this.targetAngleDegrees %= 360.0;
            if (attached != null && this.isAssembled() && this.handle != null) {
               SubLevel containing = this.getContainingSubLevel();
               if (angularSpeed != 0.0) {
                  PhysicsPipeline pipeline = ((ServerSubLevelContainer)SubLevelContainer.getContainer(this.field_11863)).physicsSystem().getPipeline();
                  if (containing instanceof ServerSubLevel serverSubLevel) {
                     pipeline.wakeUp(serverSubLevel);
                  }

                  if (attached instanceof ServerSubLevel) {
                     pipeline.wakeUp(attached);
                  }
               }
            }
         }

         this.assembleNextTick = false;
      }
   }

   private void playGrindingEffect() {
      class_2350 facing = (class_2350)this.method_11010().method_11654(SwivelBearingBlock.FACING);
      class_5819 random = this.field_11863.field_9229;
      int stepX = facing.method_10148();
      int stepY = facing.method_10164();
      int stepZ = facing.method_10165();

      for (int i = 0; i < 2; i++) {
         class_243 particlePos = this.method_11016()
            .method_46558()
            .method_1031(stepX * 7.0 / 16.0, stepY * 7.0 / 16.0, stepZ * 7.0 / 16.0)
            .method_1031(
               (random.method_43057() - 0.5F) * (stepX == 0 ? 1 : 0),
               (random.method_43057() - 0.5F) * (stepY == 0 ? 1 : 0),
               (random.method_43057() - 0.5F) * (stepZ == 0 ? 1 : 0)
            );
         this.field_11863.method_8406(class_2398.field_11205, particlePos.field_1352, particlePos.field_1351, particlePos.field_1350, 0.0, 0.0, 0.0);
      }
   }

   public boolean addToTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      if (super.addToTooltip(tooltip, isPlayerSneaking)) {
         return true;
      } else if (isPlayerSneaking) {
         return false;
      } else if (this.cogwheel.getSpeed() == 0.0F) {
         return false;
      } else if (this.isAssembled()) {
         if (this.isTooFast()) {
            SimLang.translate("swivel_bearing.too_fast").style(class_124.field_1065).forGoggles(tooltip);
            class_5250 component = SimLang.translate("swivel_bearing.too_fast_error").component();
            List<class_2561> cutString = TooltipHelper.cutTextComponent(component, Palette.GRAY_AND_WHITE);
            tooltip.addAll(cutString);
            return true;
         } else {
            return false;
         }
      } else {
         class_2680 state = this.method_11010();
         if (!(state.method_26204() instanceof SwivelBearingBlock)) {
            return false;
         } else {
            class_2680 attachedState = this.field_11863.method_8320(this.field_11867.method_10093((class_2350)state.method_11654(BearingBlock.FACING)));
            if (attachedState.method_45474()) {
               return false;
            } else {
               TooltipHelper.addHint(tooltip, "hint.empty_bearing", new Object[0]);
               return true;
            }
         }
      }
   }

   private boolean isTooFast() {
      float maxSwivelRPM = SimConfigService.INSTANCE.server().blocks.maxSwivelBearingSpeed.getF();
      return Math.abs(this.cogwheel.getSpeed()) > maxSwivelRPM;
   }

   private float limitCogSpeed(float speed) {
      float maxSwivelRPM = SimConfigService.INSTANCE.server().blocks.maxSwivelBearingSpeed.getF();
      return class_3532.method_15363(speed, -maxSwivelRPM, maxSwivelRPM);
   }

   private void setTargetAngleFromCurrentOrientation(class_2680 attachedState, SubLevel attached) {
      assert attached != null : "Attached sub-level is null!";

      Quaterniond orientationA = new Quaterniond();
      Quaterniond blockOrientationA = new Quaterniond(((class_2350)this.method_11010().method_11654(SwivelBearingPlateBlock.FACING)).method_23224());
      Quaterniond blockOrientationB = new Quaterniond(((class_2350)attachedState.method_11654(SwivelBearingPlateBlock.FACING)).method_23224());
      Quaterniond orientationB = new Quaterniond(attached.logicalPose().orientation());
      SubLevel containing = this.getContainingSubLevel();
      if (containing != null) {
         orientationA.set(containing.logicalPose().orientation());
      }

      Quaterniond localB = new Quaterniond(orientationA).mul(blockOrientationA).conjugate().mul(new Quaterniond(orientationB).mul(blockOrientationB));
      double d = new class_243(0.0, 1.0, 0.0).method_1026(new class_243(localB.x(), localB.y(), localB.z()));
      double currentAngle = -2.0 * (float)Math.toDegrees(Math.atan2(-d, localB.w()));
      this.targetAngleDegrees = currentAngle;
      this.lastTargetAngleDegrees = currentAngle;
   }

   public void updateServoCoefficients() {
      this.validateConstraintHandle();
      if (this.isAssembled() && this.handle != null) {
         SimPhysics config = SimConfigService.INSTANCE.server().physics;
         if (!this.isLocking()) {
            this.handle.setMotor(RotaryConstraintHandle.DEFAULT_AXIS, 0.0, 0.0, (Double)config.swivelBearingFriction.get(), false, 0.0);
         } else {
            SubLevel subLevelA = this.getContainingSubLevel();
            SubLevel subLevelB = this.getAttachedSubLevel();
            class_2382 facingVec3I = ((class_2350)this.method_11010().method_11654(DirectionalKineticBlock.FACING)).method_10163();
            Vector3dc facingVec = new Vector3d(facingVec3I.method_10263(), facingVec3I.method_10264(), facingVec3I.method_10260());
            double inertiaA = Double.MAX_VALUE;
            double inertiaB = Double.MAX_VALUE;
            Vector3d temp = new Vector3d();
            if (subLevelA instanceof ServerSubLevel serverSubLevel) {
               inertiaA = serverSubLevel.getMassTracker().getInertiaTensor().transform(facingVec, temp).dot(facingVec);
            }

            if (subLevelB instanceof ServerSubLevel serverSubLevel) {
               inertiaB = serverSubLevel.getMassTracker().getInertiaTensor().transform(facingVec, temp).dot(facingVec);
            }

            double totalInertia = Math.max(10.0, subLevelA != null && subLevelB != null ? Math.max(inertiaA, inertiaB) : Math.min(inertiaA, inertiaB));
            SubLevelPhysicsSystem physicsSystem = ((ServerSubLevelContainer)SubLevelContainer.getContainer(this.field_11863)).physicsSystem();
            double kP = (Double)config.swivelBearingStiffness.get() * totalInertia;
            double kD = (Double)config.swivelBearingDamping.get() * totalInertia;
            float goal = AngleHelper.rad(AngleHelper.angleLerp(physicsSystem.getPartialPhysicsTick(), this.lastTargetAngleDegrees, this.targetAngleDegrees));
            this.handle.setMotor(RotaryConstraintHandle.DEFAULT_AXIS, goal, kP, kD, false, 0.0);
            this.handle.setContactsEnabled(false);
         }
      }
   }

   private void validateConstraintHandle() {
      if (this.handle != null && !this.handle.isValid()) {
         this.handle = null;
      }
   }

   public void assemble() {
      class_2338 pos = this.method_11016();
      class_2338 toAssemble = pos.method_10093((class_2350)this.method_11010().method_11654(SwivelBearingBlock.FACING));

      SimAssemblyHelper.AssemblyResult result;
      try {
         result = SimAssemblyHelper.assembleFromSingleBlock(this.field_11863, pos, toAssemble, false, false);
         this.lastException = null;
      } catch (AssemblyException var17) {
         this.lastException = var17;
         this.sendData();
         return;
      }

      this.sendData();
      class_2680 link = (class_2680)SimBlocks.SWIVEL_BEARING_LINK_BLOCK
         .getDefaultState()
         .method_11657(SwivelBearingPlateBlock.FACING, (class_2350)this.method_11010().method_11654(SwivelBearingBlock.FACING));
      ServerSubLevel assembledSubLevel;
      class_2338 assembleOffset;
      if (result != null) {
         assembledSubLevel = (ServerSubLevel)result.subLevel();
         assembleOffset = result.offset();
      } else {
         ServerSubLevelContainer container = (ServerSubLevelContainer)SubLevelContainer.getContainer(this.field_11863);
         Pose3d pose = new Pose3d();
         pose.position().set(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5);
         assembledSubLevel = (ServerSubLevel)container.allocateNewSubLevel(pose);
         LevelPlot plot = assembledSubLevel.getPlot();
         class_1923 center = plot.getCenterChunk();
         plot.newEmptyChunk(center);
         plot.getEmbeddedLevelAccessor().method_8652(class_2338.field_10980, link, 3);
         class_2338 plotAnchor = plot.getCenterBlock();
         Vector3dc centerOfMass = assembledSubLevel.getMassTracker().getCenterOfMass();
         Vector3d subLevelCenter = JOMLConversion.atLowerCornerOf(pos);
         if (centerOfMass != null) {
            subLevelCenter.add(
               centerOfMass.x() - plotAnchor.method_10263(), centerOfMass.y() - plotAnchor.method_10264(), centerOfMass.z() - plotAnchor.method_10260()
            );
         } else {
            assembledSubLevel.logicalPose()
               .rotationPoint()
               .set(plotAnchor.method_10263() + 0.5, plotAnchor.method_10264() + 0.5, plotAnchor.method_10260() + 0.5);
         }

         assembledSubLevel.logicalPose().position().set(subLevelCenter.x, subLevelCenter.y, subLevelCenter.z);
         assembleOffset = plotAnchor.method_10059(pos);
         SubLevelPhysicsSystem physicsSystem = container.physicsSystem();
         PhysicsPipeline pipeline = physicsSystem.getPipeline();
         SubLevel containingSubLevel = this.getContainingSubLevel();
         if (containingSubLevel != null) {
            SubLevelAssemblyHelper.kickFromContainingSubLevel((class_3218)this.field_11863, physicsSystem, pipeline, assembledSubLevel, containingSubLevel);
            assembledSubLevel.logicalPose().orientation().set(containingSubLevel.logicalPose().orientation());
         }

         pipeline.teleport(assembledSubLevel, assembledSubLevel.logicalPose().position(), assembledSubLevel.logicalPose().orientation());
         assembledSubLevel.updateLastPose();
         this.field_11863.method_8396(null, pos, SimSoundEvents.SIMULATED_CONTRAPTION_MOVES.event(), class_3419.field_15245, 1.0F, 1.0F);
      }

      this.method_10997().method_8501(pos, (class_2680)this.method_11010().method_11657(SwivelBearingBlock.ASSEMBLED, true));
      this.attachConstraints(assembledSubLevel, this.getConstraintPos(toAssemble, assembleOffset));
      this.setSubLevelID(assembledSubLevel.getUniqueId());
      class_2338 plotPos = pos.method_10081(assembleOffset);
      if (result != null) {
         this.method_10997().method_8501(plotPos, link);
      }

      if (this.method_10997().method_8321(plotPos) instanceof SwivelBearingPlateBlockEntity plateBE) {
         plateBE.setParent(this);
         this.setPlatePos(plotPos);
      }

      SimAdvancements.YOU_SPIN_ME_RIGHT_ROUND.awardToNearby(pos, this.method_10997());
   }

   public void disassemble() {
      if (!this.method_11015()) {
         this.removeHandle();
         SubLevel subLevel = SubLevelContainer.getContainer(this.field_11863).getSubLevel(this.getSubLevelID());
         class_2338 platePos = this.getPlatePos();
         if (platePos != null) {
            this.destroyPlate();
            if (Objects.equals(subLevel, Sable.HELPER.getContaining(this.field_11863, this.method_11016()))) {
               this.lastException = SimAssemblyException.sameSubLevel();
               this.field_11863.method_8396(null, platePos, SimSoundEvents.ASSEMBLER_FAIL.event(), class_3419.field_15245, 1.0F, 1.0F);
            } else if (subLevel != null) {
               if (!subLevel.isRemoved()) {
                  SimAssemblyHelper.disassembleSubLevel(this.field_11863, subLevel, platePos, this.method_11016(), class_2470.field_11467, true);
               } else {
                  this.field_11863.method_8396(null, platePos, SimSoundEvents.SIMULATED_CONTRAPTION_STOPS.event(), class_3419.field_15245, 1.0F, 1.0F);
               }
            }
         }

         this.method_10997().method_8501(this.method_11016(), (class_2680)this.method_11010().method_11657(SwivelBearingBlock.ASSEMBLED, false));
         this.setSubLevelID(null);
         this.setPlatePos(null);
         this.targetAngleDegrees = 0.0;
         this.sendData();
      }
   }

   private void checkPersistence(UUID id) {
      if (this.getPlatePos() == null
         || !SimLevelUtil.isAreaActuallyLoaded(this.method_10997(), this.getPlatePos(), 1)
         || this.method_10997().method_8320(this.getPlatePos()).method_27852((class_2248)SimBlocks.SWIVEL_BEARING_LINK_BLOCK.get())) {
         SubLevel subLevel = SubLevelContainer.getContainer(this.method_10997()).getSubLevel(id);
         this.validateConstraintHandle();
         if (this.handle == null) {
            this.reattachConstraint((ServerSubLevel)subLevel, true);
         }
      }
   }

   public void reattachConstraint(@Nullable ServerSubLevel plateSubLevel, boolean updatePlate) {
      class_2338 platePos = this.getPlatePos();
      if (platePos != null) {
         if (this.handle != null) {
            this.handle.remove();
         }

         if (updatePlate) {
            this.associatePlateWithParent();
         }

         class_2680 plateState = this.field_11863.method_8320(platePos);
         if (!plateState.method_27852((class_2248)SimBlocks.SWIVEL_BEARING_LINK_BLOCK.get())) {
            return;
         }

         class_2350 plateFacing = (class_2350)plateState.method_11654(SwivelBearingPlateBlock.FACING);
         this.attachConstraints(plateSubLevel, JOMLConversion.toJOML(platePos.method_10093(plateFacing).method_46558()));
      }
   }

   public void associatePlateWithParent() {
      if (this.getPlatePos() != null && this.method_10997().method_8320(this.getPlatePos()).method_27852((class_2248)SimBlocks.SWIVEL_BEARING_LINK_BLOCK.get())
         )
       {
         SwivelBearingPlateBlockEntity plate = (SwivelBearingPlateBlockEntity)this.method_10997().method_8321(this.getPlatePos());
         plate.setParent(this);
      }
   }

   private void attachConstraints(@Nullable ServerSubLevel plateSubLevel, Vector3d attachPos) {
      class_2338 platePos = this.getPlatePos();
      if (platePos != null) {
         class_2680 plateState = this.field_11863.method_8320(platePos);
         if (plateState.method_27852((class_2248)SimBlocks.SWIVEL_BEARING_LINK_BLOCK.get())) {
            Vector3d anchorPos = JOMLConversion.toJOML(
               this.method_11016().method_10093((class_2350)this.method_11010().method_11654(DirectionalKineticBlock.FACING)).method_46558()
            );
            class_243 facingVec = class_243.method_24954(((class_2350)this.method_11010().method_11654(DirectionalKineticBlock.FACING)).method_10163());
            class_243 plateFacingVec = class_243.method_24954(((class_2350)plateState.method_11654(DirectionalKineticBlock.FACING)).method_10163());
            RotaryConstraintConfiguration constraint = new RotaryConstraintConfiguration(
               anchorPos,
               attachPos.sub(JOMLConversion.toJOML(plateFacingVec.method_1021(0.001F))),
               JOMLConversion.toJOML(facingVec),
               JOMLConversion.toJOML(plateFacingVec)
            );
            ServerSubLevelContainer container = SubLevelContainer.getContainer((class_3218)this.method_10997());
            ServerSubLevel containingSubLevel = (ServerSubLevel)Sable.HELPER.getContaining(this);
            PhysicsPipeline pipeline = container.physicsSystem().getPipeline();
            if (containingSubLevel != plateSubLevel) {
               this.handle = (RotaryConstraintHandle)pipeline.addConstraint(containingSubLevel, plateSubLevel, constraint);
            }
         }
      }
   }

   protected void write(class_2487 compound, boolean clientPacket) {
      this.write(compound, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.write(compound, registries, clientPacket);
      compound.method_10549("TargetAngle", this.targetAngleDegrees);
      class_2338 platePos = this.getPlatePos();
      UUID id = this.getSubLevelID();
      SubLevelSchematicSerializationContext schematicContext = SubLevelSchematicSerializationContext.getCurrentContext();
      if (id != null && schematicContext != null) {
         SchematicMapping mapping = schematicContext.getMapping(id);
         if (mapping != null) {
            id = mapping.newUUID();
            platePos = (class_2338)mapping.transform().apply(platePos);
         } else {
            id = null;
            platePos = null;
         }
      }

      if (id != null) {
         compound.method_25927("SubLevelID", id);
      }

      if (platePos != null) {
         compound.method_10566("SwivelPlate", class_2512.method_10692(platePos));
      }

      if (this.sequencedAngleLimit >= 0.0) {
         compound.method_10549("SequencedAngleLimit", this.sequencedAngleLimit);
      }

      AssemblyException.write(compound, registries, this.lastException);
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.read(compound, registries, clientPacket);
      this.targetAngleDegrees = compound.method_10574("TargetAngle");
      SubLevelSchematicSerializationContext schematicContext = SubLevelSchematicSerializationContext.getCurrentContext();
      SchematicMapping mapping = null;
      if (compound.method_25928("SubLevelID")) {
         UUID subLevelID = compound.method_25926("SubLevelID");
         if (schematicContext != null) {
            mapping = schematicContext.getMapping(subLevelID);
         }

         if (mapping != null) {
            subLevelID = mapping.newUUID();
         }

         this.setSubLevelID(subLevelID);
      }

      if (compound.method_10545("SwivelPlate")) {
         class_2338 blockPos = (class_2338)class_2512.method_10691(compound, "SwivelPlate").orElseThrow();
         this.setPlatePos(blockPos);
      }

      this.sequencedAngleLimit = compound.method_10545("SequencedAngleLimit") ? compound.method_10574("SequencedAngleLimit") : -1.0;
      this.lastException = AssemblyException.read(compound, registries);
   }

   public void invalidate() {
      super.invalidate();
      this.removeHandle();
   }

   public void beforeAssembly() {
      this.assembling = true;
   }

   public void remove() {
      if (!this.field_11863.field_9236 && !this.assembling) {
         this.destroyPlate();
      }

      super.remove();
   }

   public boolean isAssembled() {
      return (Boolean)this.method_11010().method_11654(SwivelBearingBlock.ASSEMBLED);
   }

   @Nullable
   private SubLevel getAttachedSubLevel() {
      SubLevelContainer container = SubLevelContainer.getContainer(this.field_11863);
      return container.getSubLevel(this.subLevelID);
   }

   @Nullable
   private SubLevel getContainingSubLevel() {
      return Sable.HELPER.getContaining(this);
   }

   private boolean isLocking() {
      return (Boolean)this.method_11010().method_11654(class_2741.field_12484);
   }

   @NotNull
   private Vector3d getConstraintPos(class_2338 relative, class_2338 offset) {
      return JOMLConversion.toJOML(relative.method_10081(offset).method_46558());
   }

   private void destroyPlate() {
      class_2338 platePos = this.getPlatePos();
      if (platePos != null) {
         SubLevelContainer container = SubLevelContainer.getContainer(this.field_11863);
         if (container == null) {
            return;
         }

         SubLevel subLevel = container.getSubLevel(this.subLevelID);
         if (this.subLevelID != null && subLevel == null) {
            return;
         }

         if (this.method_10997().method_8320(platePos).method_27852((class_2248)SimBlocks.SWIVEL_BEARING_LINK_BLOCK.get())) {
            ((SwivelBearingPlateBlock)SimBlocks.SWIVEL_BEARING_LINK_BLOCK.get())
               .withBlockEntityDo(this.field_11863, platePos, SwivelBearingPlateBlockEntity::beforeAssembly);
            this.method_10997().method_8652(platePos, class_2246.field_10124.method_9564(), 2);
         }
      }
   }

   private void removeHandle() {
      if (this.handle != null) {
         this.handle.remove();
         this.handle = null;
      }
   }

   public double getTargetAngleDegrees() {
      return this.targetAngleDegrees;
   }

   @NotNull
   @Override
   public KineticBlockEntity getExtraKinetics() {
      return this.cogwheel;
   }

   @Override
   public boolean shouldConnectExtraKinetics() {
      return false;
   }

   @Override
   public String getExtraKineticsSaveName() {
      return "SwivelCog";
   }

   public float propagateRotationTo(
      KineticBlockEntity target, class_2680 stateFrom, class_2680 stateTo, class_2338 diff, boolean connectedViaAxes, boolean connectedViaCogs
   ) {
      return this.getPlatePos() != null && stateTo.method_26204() instanceof SwivelBearingPlateBlock
         ? 1.0F
         : super.propagateRotationTo(target, stateFrom, stateTo, diff, connectedViaAxes, connectedViaCogs);
   }

   public boolean isCustomConnection(KineticBlockEntity other, class_2680 state, class_2680 otherState) {
      return this.getPlatePos() != null && otherState.method_26204() instanceof SwivelBearingPlateBlock;
   }

   public List<class_2338> addPropagationLocations(IRotate block, class_2680 state, List<class_2338> neighbours) {
      if (this.getPlatePos() != null) {
         neighbours.add(this.getPlatePos());
      }

      return super.addPropagationLocations(block, state, neighbours);
   }

   @Nullable
   public class_2338 getPlatePos() {
      return this.swivelPlatePos;
   }

   public void setPlatePos(@Nullable class_2338 swivelPlatePos) {
      this.swivelPlatePos = swivelPlatePos;
   }

   @Nullable
   public UUID getSubLevelID() {
      return this.subLevelID;
   }

   public void setSubLevelID(@Nullable UUID subLevelID) {
      this.subLevelID = subLevelID;
   }

   public float calculateStressApplied() {
      return 0.0F;
   }

   public AssemblyException getLastAssemblyException() {
      return this.lastException;
   }

   @Nullable
   public Iterable<SubLevel> sable$getConnectionDependencies() {
      SubLevel attachedSubLevel = this.getAttachedSubLevel();
      return attachedSubLevel == null ? null : List.of(attachedSubLevel);
   }

   public static enum LockingSetting implements INamedIconOptions {
      LOCKED_ALWAYS(AllIcons.I_CONFIG_LOCKED, "swivel_default_always_locked"),
      LOCKED_DEFAULT(AllIcons.I_CONFIG_LOCKED, "swivel_default_locked"),
      UNLOCKED_DEFAULT(AllIcons.I_CONFIG_UNLOCKED, "swivel_default_unlocked"),
      UNLOCKED_ALWAYS(AllIcons.I_CONFIG_UNLOCKED, "swivel_default_always_unlocked");

      private final String translationKey;
      private final AllIcons icon;

      private LockingSetting(final AllIcons icon, final String name) {
         this.icon = icon;
         this.translationKey = "simulated.generic." + name;
      }

      public AllIcons getIcon() {
         return this.icon;
      }

      public String getTranslationKey() {
         return this.translationKey;
      }

      public boolean shouldLock(int signal) {
         if (this == UNLOCKED_ALWAYS) {
            return false;
         } else {
            return this == LOCKED_ALWAYS ? true : signal > 0 != (this == LOCKED_DEFAULT);
         }
      }
   }

   private static class SelectionModeValueBox extends CenteredSideValueBoxTransform {
      public SelectionModeValueBox(BiPredicate<class_2680, class_2350> allowedDirections) {
         super(allowedDirections);
      }

      public class_243 getLocalOffset(class_1936 var1, class_2338 var2, class_2680 var3) {
         return super.getLocalOffset(var1, var2, var3)
            .method_1020(class_243.method_24954(((class_2350)var3.method_11654(SwivelBearingBlock.FACING)).method_10163()).method_1021(0.3125));
      }

      protected class_243 getSouthLocation() {
         return VecHelper.voxelSpace(8.0, 8.0, 15.75);
      }

      public float getScale() {
         return 0.35F;
      }
   }

   public static class SwivelBearingCogwheelBlockEntity extends KineticBlockEntity implements ExtraKinetics.ExtraKineticsBlockEntity {
      public static final ICogWheel EXTRA_COGWHEEL_CONFIG = new ICogWheel() {
         public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
            return false;
         }

         public class_2351 getRotationAxis(class_2680 state) {
            return ((class_2350)state.method_11654(SwivelBearingBlock.FACING)).method_10166();
         }
      };
      private final SwivelBearingBlockEntity parent;

      public SwivelBearingCogwheelBlockEntity(class_2591<?> typeIn, class_2338 pos, class_2680 state, SwivelBearingBlockEntity parent) {
         super(typeIn, new ExtraBlockPos(pos), state);
         this.parent = parent;
      }

      public void onSpeedChanged(float previousSpeed) {
         super.onSpeedChanged(previousSpeed);
         if (this.speed != 0.0 && !this.parent.isAssembled()) {
            this.parent.assembleNextTick = true;
         }

         this.parent.sequencedAngleLimit = -1.0;
         if (this.sequenceContext != null && this.sequenceContext.instruction() == SequencerInstructions.TURN_ANGLE) {
            this.parent.sequencedAngleLimit = this.sequenceContext.getEffectiveValue(this.getTheoreticalSpeed());
         }
      }

      @Override
      public KineticBlockEntity getParentBlockEntity() {
         return this.parent;
      }

      protected void addStressImpactStats(List<class_2561> tooltip, float stressAtBase) {
         super.addStressImpactStats(tooltip, stressAtBase);
      }

      protected boolean canPropagateDiagonally(IRotate block, class_2680 state) {
         return true;
      }

      @Override
      public class_2561 getKey() {
         return SimLang.translate("extra_kinetics.extra_cogwheel").component();
      }
   }
}
