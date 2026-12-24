package dev.simulated_team.simulated.content.blocks.torsion_spring;

import com.google.common.collect.ImmutableList;
import com.simibubi.create.content.kinetics.base.GeneratingKineticBlockEntity;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.transmission.sequencer.SequencerInstructions;
import com.simibubi.create.content.kinetics.transmission.sequencer.SequencedGearshiftBlockEntity.SequenceContext;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBoard;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsFormatter;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform.Sided;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBehaviour.ValueSettings;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import com.simibubi.create.foundation.utility.CreateLang;
import com.simibubi.create.infrastructure.config.AllConfigs;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.mixin_interface.extra_kinetics.KineticBlockEntityExtension;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraBlockPos;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import java.util.List;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_124;
import net.minecraft.class_1657;
import net.minecraft.class_1936;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_4587;
import net.minecraft.class_5250;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_7225.class_7874;

public class TorsionSpringBlockEntity extends KineticBlockEntity implements ExtraKinetics {
   private final TorsionSpringBlockEntity.Output springOutput;
   public ScrollValueBehaviour angleInput;
   protected double sequencedAngleLimit;

   public TorsionSpringBlockEntity(class_2591<?> blockEntityType, class_2338 blockPos, class_2680 blockState) {
      super(blockEntityType, blockPos, blockState);
      this.springOutput = new TorsionSpringBlockEntity.Output(blockEntityType, new ExtraBlockPos(blockPos), blockState, this);
      this.sequencedAngleLimit = -1.0;
   }

   public boolean addToGoggleTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      return super.addToGoggleTooltip(tooltip, isPlayerSneaking);
   }

   public boolean isSpringStatic() {
      return this.springOutput.angle == this.springOutput.oldAngle;
   }

   public float interpolatedSpring(float pt) {
      return (float)(this.springOutput.oldAngle + (this.springOutput.angle - this.springOutput.oldAngle) * pt);
   }

   public float getAngle() {
      return (float)this.springOutput.angle;
   }

   public void setAngle(float angle) {
      this.springOutput.angle = angle;
   }

   public void onSignalChanged() {
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      super.addBehaviours(behaviours);
      behaviours.add(this.angleInput = new TorsionSpringBlockEntity.TorsionSpringScrollValueBehaviour(this).between(1, 360));
      this.angleInput.onlyActiveWhen(this::showValue);
      this.angleInput.setValue(90);
   }

   public boolean showValue() {
      return true;
   }

   public void tick() {
      super.tick();
      this.springOutput.tick();
   }

   public void onSpeedChanged(float previousSpeed) {
      super.onSpeedChanged(previousSpeed);
      this.sequencedAngleLimit = -1.0;
      if (this.sequenceContext != null && this.sequenceContext.instruction() == SequencerInstructions.TURN_ANGLE) {
         this.sequencedAngleLimit = this.sequenceContext.getEffectiveValue(this.getTheoreticalSpeed());
      }

      this.springOutput.updateParentSpeed(previousSpeed, this.getSpeed());
   }

   protected void copySequenceContextFrom(KineticBlockEntity sourceBE) {
      super.copySequenceContextFrom(sourceBE);
   }

   public float calculateAddedStressCapacity() {
      return 0.0F;
   }

   @Override
   public String getExtraKineticsSaveName() {
      return "TorsionSpringOutput";
   }

   @Override
   public KineticBlockEntity getExtraKinetics() {
      return this.springOutput;
   }

   @Override
   public boolean shouldConnectExtraKinetics() {
      return false;
   }

   protected void write(class_2487 compound, boolean clientPacket) {
      this.write(compound, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.write(compound, registries, clientPacket);
      if (this.sequencedAngleLimit >= 0.0) {
         compound.method_10549("SequencedAngleLimit", this.sequencedAngleLimit);
      }
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.read(compound, registries, clientPacket);
      this.sequencedAngleLimit = compound.method_10545("SequencedAngleLimit") ? compound.method_10574("SequencedAngleLimit") : -1.0;
   }

   public static class Output extends GeneratingKineticBlockEntity implements ExtraKinetics.ExtraKineticsBlockEntity {
      public static final IRotate CONFIG = new IRotate() {
         public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
            return face == state.method_11654(TorsionSpringBlock.FACING);
         }

         public class_2351 getRotationAxis(class_2680 state) {
            return ((class_2350)state.method_11654(TorsionSpringBlock.FACING)).method_10166();
         }
      };
      private final TorsionSpringBlockEntity parent;
      protected double oldAngle = 0.0;
      protected double angle = 0.0;
      private int rotationDurationTicks = 0;
      private int rotationProgressTicks = 0;
      private double sequencedAngleLimit = -1.0;
      private float lastSpringSpeed = 0.0F;
      private float generatedSpeed;
      private double targetAngle = 0.0;
      private TorsionSpringBlockEntity.Output.State currentState = TorsionSpringBlockEntity.Output.State.STOPPED;
      private float queuedSpeed;
      private int customValidationCountdown;

      public Output(class_2591<?> type, ExtraBlockPos pos, class_2680 state, TorsionSpringBlockEntity parentBlockEntity) {
         super(type, pos, state);
         this.parent = parentBlockEntity;
      }

      @Override
      public class_2561 getKey() {
         return SimLang.translate("extra_kinetics.torsion_output").component();
      }

      public void initialize() {
         super.initialize();
         this.reActivateSource = true;
         this.updateSpeed = true;
      }

      public void tick() {
         ((KineticBlockEntityExtension)this).simulated$setValidationCountdown(Integer.MAX_VALUE);
         if (this.customValidationCountdown-- <= 0) {
            this.customValidationCountdown = (Integer)AllConfigs.server().kinetics.kineticValidationFrequency.get();
            this.customValidateKinetics();
         }

         this.generatedSpeed = this.queuedSpeed;
         super.tick();
         this.oldAngle = this.angle;
         if (this.rotationDurationTicks >= 0 && this.rotationProgressTicks <= this.rotationDurationTicks) {
            this.rotationProgressTicks++;
            float angularSpeed = KineticBlockEntity.convertToAngular(this.speed);
            if (this.sequencedAngleLimit >= 0.0) {
               angularSpeed = (float)class_3532.method_15350(angularSpeed, -this.sequencedAngleLimit, this.sequencedAngleLimit);
            }

            if (this.sequencedAngleLimit >= 0.0) {
               this.sequencedAngleLimit = Math.max(0.0, this.sequencedAngleLimit - Math.abs(angularSpeed));
            }

            this.angle += angularSpeed;
            this.field_11863.method_8452(this.method_11016(), this.getParentBlockEntity().method_11010().method_26204());
            if (this.rotationProgressTicks == this.rotationDurationTicks) {
               this.sequenceContext = null;
               this.rotationProgressTicks = -1;
               this.rotationDurationTicks = -1;
               this.queuedSpeed = 0.0F;
               this.reActivateSource = true;
               this.updateSpeed = true;
               this.currentState = TorsionSpringBlockEntity.Output.State.STOPPED;
            }
         }

         boolean powered = (Boolean)this.method_11010().method_11654(TorsionSpringBlock.POWERED);
         boolean parentStopped = this.parent.getSpeed() == 0.0F;
         if (this.currentState == TorsionSpringBlockEntity.Output.State.TURNING && parentStopped) {
            if (this.targetAngle != 0.0 || powered) {
               this.stopTurning();
            }
         } else if (this.currentState == TorsionSpringBlockEntity.Output.State.STOPPED && parentStopped && !powered) {
            if (this.targetAngle != 0.0) {
               this.beginTurnTo(0.0);
               SimAdvancements.REWIND_TIME.awardToNearby(this.parent.method_11016(), this.parent.method_10997());
            }
         } else if (this.currentState == TorsionSpringBlockEntity.Output.State.TURNING) {
            double targetAngle = this.parent.angleInput.getValue() * Math.signum(this.parent.getSpeed());
            if (this.targetAngle != targetAngle || this.lastSpringSpeed != this.generatedSpeed) {
               this.stopTurning();
            }
         } else if (!parentStopped && this.currentState == TorsionSpringBlockEntity.Output.State.STOPPED) {
            double targetAngle = this.parent.angleInput.getValue() * Math.signum(this.parent.getSpeed());
            this.beginTurnTo(targetAngle);
         }
      }

      private void customValidateKinetics() {
         if (this.hasSource()) {
            if (!this.hasNetwork()) {
               this.removeSource();
               return;
            }

            if (!this.field_11863.method_8477(this.source)) {
               return;
            }

            class_2586 blockEntity = this.field_11863.method_8321(this.source);
            if (blockEntity instanceof ExtraKinetics ek && ((KineticBlockEntityExtension)this).simulated$getConnectedToExtraKinetics()) {
               blockEntity = ek.getExtraKinetics();
            }

            KineticBlockEntity sourceBE = blockEntity instanceof KineticBlockEntity ? (KineticBlockEntity)blockEntity : null;
            if (sourceBE == null || sourceBE.getTheoreticalSpeed() == 0.0F) {
               this.removeSource();
               this.detachKinetics();
            }
         }
      }

      private void updateParentSpeed(float previousSpeed, float newParentSpeed) {
         if (newParentSpeed != 0.0F) {
            this.lastSpringSpeed = newParentSpeed;
         } else if (previousSpeed != 0.0F) {
            this.lastSpringSpeed = previousSpeed;
         }
      }

      private void stopTurning() {
         this.sequenceContext = null;
         this.rotationProgressTicks = -1;
         this.rotationDurationTicks = -1;
         this.sequencedAngleLimit = -1.0;
         this.targetAngle = Double.MAX_VALUE;
         this.reActivateSource = true;
         this.updateSpeed = true;
         this.queuedSpeed = 0.0F;
         this.currentState = TorsionSpringBlockEntity.Output.State.STOPPED;
      }

      private void beginTurnTo(double targetAngle) {
         double relativeAngle = targetAngle - this.angle;
         if (relativeAngle != 0.0 && (this.currentState != TorsionSpringBlockEntity.Output.State.TURNING || this.targetAngle != targetAngle)) {
            this.lastSpringSpeed = (float)(Math.abs(this.lastSpringSpeed) * Math.signum(relativeAngle));
            if (this.parent.sequencedAngleLimit >= 0.0) {
               relativeAngle = (float)class_3532.method_15350(relativeAngle, -this.parent.sequencedAngleLimit, this.parent.sequencedAngleLimit);
            }

            this.detachKinetics();
            this.targetAngle = targetAngle;
            this.sequenceContext = new SequenceContext(SequencerInstructions.TURN_ANGLE, relativeAngle / this.lastSpringSpeed);
            double degreesPerTick = KineticBlockEntity.convertToAngular(Math.abs(this.lastSpringSpeed));
            this.rotationDurationTicks = (int)Math.ceil(Math.abs(relativeAngle) / degreesPerTick) + 2;
            this.rotationProgressTicks = 0;
            this.sequencedAngleLimit = this.sequenceContext.getEffectiveValue(this.lastSpringSpeed);
            this.currentState = TorsionSpringBlockEntity.Output.State.TURNING;
            this.queuedSpeed = this.lastSpringSpeed;
            this.generatedSpeed = this.queuedSpeed;
            this.reActivateSource = true;
            this.updateSpeed = true;
         }
      }

      public float getGeneratedSpeed() {
         return this.generatedSpeed;
      }

      public float calculateStressApplied() {
         return 0.0F;
      }

      protected void write(class_2487 compound, boolean clientPacket) {
         this.write(compound, SimRegistryAccess.of(this.field_11863), clientPacket);
      }

      protected void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
         super.write(compound, registries, clientPacket);
         compound.method_10549("OldAngle", this.oldAngle);
         compound.method_10549("Angle", this.angle);
         compound.method_10549("TargetAngle", this.targetAngle);
         compound.method_10548("LastSpringSpeed", this.lastSpringSpeed);
         compound.method_10569("CurrentState", this.currentState.ordinal());
         compound.method_10569("RotationProgressTicks", this.rotationProgressTicks);
         compound.method_10569("RotationDurationTicks", this.rotationDurationTicks);
         compound.method_10548("GeneratedSpeed", this.generatedSpeed);
         compound.method_10548("QueuedSpeed", this.queuedSpeed);
         if (this.sequencedAngleLimit >= 0.0) {
            compound.method_10549("SequencedAngleLimit", this.sequencedAngleLimit);
         }
      }

      protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
         super.read(compound, registries, clientPacket);
         this.oldAngle = compound.method_10574("OldAngle");
         this.angle = compound.method_10574("Angle");
         this.targetAngle = compound.method_10574("TargetAngle");
         this.lastSpringSpeed = compound.method_10583("LastSpringSpeed");
         this.sequencedAngleLimit = compound.method_10545("SequencedAngleLimit") ? compound.method_10574("SequencedAngleLimit") : -1.0;
         this.rotationProgressTicks = compound.method_10550("RotationProgressTicks");
         this.rotationDurationTicks = compound.method_10550("RotationDurationTicks");
         this.generatedSpeed = compound.method_10583("GeneratedSpeed");
         this.queuedSpeed = compound.method_10583("QueuedSpeed");
         if (compound.method_10545("CurrentState")) {
            this.currentState = TorsionSpringBlockEntity.Output.State.values()[compound.method_10550("CurrentState")];
         }
      }

      @Override
      public KineticBlockEntity getParentBlockEntity() {
         return this.parent;
      }

      private static enum State {
         STOPPED,
         TURNING;
      }
   }

   public static class TorsionSpringScrollValueBehaviour extends ScrollValueBehaviour {
      public TorsionSpringScrollValueBehaviour(SmartBlockEntity be) {
         super(SimLang.translate("torsion_spring.angle_limit").component(), be, new TorsionSpringBlockEntity.TorsionSpringValueBox());
         this.withFormatter(v -> Math.max(1, v) + CreateLang.translateDirect("generic.unit.degrees", new Object[0]).getString());
      }

      public ValueSettingsBoard createBoard(class_1657 player, class_3965 hitResult) {
         return new ValueSettingsBoard(
            this.label,
            360,
            45,
            ImmutableList.of(class_2561.method_43470("⟳").method_27692(class_124.field_1067)),
            new ValueSettingsFormatter(this::formatValue)
         );
      }

      public class_5250 formatValue(ValueSettings settings) {
         return SimLang.number(Math.max(1, settings.value())).add(CreateLang.translateDirect("generic.unit.degrees", new Object[0])).component();
      }
   }

   public static class TorsionSpringValueBox extends Sided {
      protected class_243 getSouthLocation() {
         return VecHelper.voxelSpace(8.0, 8.0, 15.5);
      }

      public class_243 getLocalOffset(class_1936 var1, class_2338 var2, class_2680 var3) {
         return super.getLocalOffset(var1, var2, var3)
            .method_1019(class_243.method_24954(((class_2350)var3.method_11654(TorsionSpringBlock.FACING)).method_10163()).method_1021(-0.3125));
      }

      public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
         if (!this.getSide().method_10166().method_10179()) {
            TransformStack.of(var4)
               .rotateY((AngleHelper.horizontalAngle((class_2350)var3.method_11654(TorsionSpringBlock.FACING)) + 180.0F) * (float) Math.PI / 180.0F);
         }

         super.rotate(var1, var2, var3, var4);
      }

      public boolean testHit(class_1936 level, class_2338 pos, class_2680 state, class_243 localHit) {
         class_243 offset = this.getLocalOffset(level, pos, state);
         return offset == null ? false : localHit.method_1022(offset) < this.scale / 1.5F;
      }

      protected boolean isSideActive(class_2680 state, class_2350 direction) {
         return direction.method_10166() != ((class_2350)state.method_11654(TorsionSpringBlock.FACING)).method_10166();
      }
   }
}
