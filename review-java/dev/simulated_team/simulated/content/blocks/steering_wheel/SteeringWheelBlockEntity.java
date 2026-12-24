package dev.simulated_team.simulated.content.blocks.steering_wheel;

import com.google.common.collect.ImmutableList;
import com.simibubi.create.AllSoundEvents;
import com.simibubi.create.content.kinetics.base.GeneratingKineticBlockEntity;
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
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.simulated_team.simulated.content.blocks.behaviour.HoldTipBehaviour;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimClickInteractions;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_124;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1936;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2383;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2512;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_5250;
import net.minecraft.class_9062;
import net.minecraft.class_7225.class_7874;

public class SteeringWheelBlockEntity extends GeneratingKineticBlockEntity {
   public static final int RPM = 16;
   public boolean held = false;
   private int inUse = 0;
   public ScrollValueBehaviour angleInput;
   public float targetAngle = 0.0F;
   public float targetAngleToUpdate = 0.0F;
   private float angle = 0.0F;
   private float clientAngle = 0.0F;
   private float oldClientAngle = 0.0F;
   private double sequencedAngleLimit = 0.0;
   float generatedSpeed = 0.0F;
   float logicalSpeed = 0.0F;
   public class_2680 material = class_2246.field_9975.method_9564();
   private static final class_5250 ROTATE_TIP = SimLang.translate("gui.hold_tip.hold_to_rotate").component();
   private int lastPlayedIncrement = 0;

   public SteeringWheelBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.effects = new NoParticleKineticEffectHandler(this);
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      behaviours.add(new HoldTipBehaviour(this, SteeringWheelBlockEntity::holdTipGetter));
      behaviours.add(this.angleInput = new SteeringWheelBlockEntity.SteeringWheelScrollValueBehaviour(this).between(1, 360));
      this.angleInput.value = 180;
   }

   public static class_5250 holdTipGetter(class_1657 player, class_2338 pos, class_2680 state) {
      return SteeringWheelBlock.lookingAtWheel(player, pos, 1.0F, state) ? ROTATE_TIP : null;
   }

   public void startHolding() {
      this.held = true;
      this.notifyUpdate();
   }

   public void stopHolding() {
      this.held = false;
      this.notifyUpdate();
   }

   public float directionConvert(float val) {
      return -KineticBlockEntity.convertToDirection(val, (class_2350)this.method_11010().method_11654(SteeringWheelBlock.field_11177));
   }

   public void updateTargetAngle(float absoluteTarget) {
      absoluteTarget = class_3532.method_15363(absoluteTarget, -this.angleInput.getValue(), this.angleInput.getValue());
      if (this.targetAngle != absoluteTarget) {
         this.targetAngle = absoluteTarget;
         float relativeAngle = absoluteTarget - this.angle;
         if (Math.abs(relativeAngle) < 0.001 && this.inUse <= 0) {
            this.generatedSpeed = 0.0F;
            this.updateGeneratedRotation();
         } else {
            float rotationSpeed = 16.0F * Math.signum(relativeAngle);
            if (rotationSpeed != 0.0F) {
               float relativeValue = relativeAngle / rotationSpeed;
               if (relativeValue <= 0.0F && this.inUse <= 0) {
                  this.generatedSpeed = 0.0F;
                  this.updateGeneratedRotation();
               } else {
                  double degreesPerTick = KineticBlockEntity.convertToAngular(rotationSpeed);
                  this.inUse = (int)Math.ceil(relativeAngle / degreesPerTick) + 2;
                  this.sequenceContext = new SequenceContext(SequencerInstructions.TURN_ANGLE, relativeValue);
                  this.sequencedAngleLimit = Math.abs(relativeAngle);
                  this.logicalSpeed = rotationSpeed;
                  class_2350 facing = (class_2350)this.method_11010().method_11654(SteeringWheelBlock.field_11177);
                  boolean floor = (Boolean)this.method_11010().method_11654(SteeringWheelBlock.ON_FLOOR);
                  if ((facing == class_2350.field_11043 || facing == class_2350.field_11039) == floor) {
                     this.generatedSpeed = -this.logicalSpeed;
                  } else {
                     this.generatedSpeed = this.logicalSpeed;
                  }

                  this.updateGeneratedRotation();
               }
            }
         }
      }
   }

   protected void copySequenceContextFrom(KineticBlockEntity sourceBE) {
   }

   public void tick() {
      super.tick();
      if (this.field_11863.field_9236) {
         this.oldClientAngle = this.clientAngle;
         if (SimClickInteractions.STEERING_WHEEL_MANAGER.isBlockActive(this.method_11016())) {
            this.clientAngle = this.targetAngleToUpdate;
         } else {
            this.clientAngle = this.clientAngle + (this.targetAngleToUpdate - this.clientAngle) * 0.25F;
         }
      }

      if (this.getGeneratedSpeed() != 0.0F) {
         this.integrateAngle();
      }

      if (this.inUse > 0) {
         this.inUse--;
         if (this.inUse == 0 && !this.field_11863.field_9236) {
            this.sequenceContext = null;
            this.generatedSpeed = 0.0F;
            this.updateGeneratedRotation();
         }
      } else if (!this.field_11863.field_9236) {
         this.updateTargetAngle(this.targetAngleToUpdate);
      }
   }

   private void integrateAngle() {
      float angularSpeed = this.getAngularSpeed();
      if (this.sequencedAngleLimit >= 0.0) {
         angularSpeed = (float)class_3532.method_15350(angularSpeed, -this.sequencedAngleLimit, this.sequencedAngleLimit);
         this.sequencedAngleLimit = Math.max(0.0, this.sequencedAngleLimit - Math.abs(angularSpeed));
      }

      this.angle += angularSpeed;
   }

   public float getAngle() {
      return this.angle;
   }

   public float getAngularSpeed() {
      float speed = convertToAngular(this.getLogicalSpeed());
      if (this.getSpeed() == 0.0F || this.getLogicalSpeed() == 0.0F) {
         speed = 0.0F;
      }

      return speed;
   }

   public float getLogicalSpeed() {
      return this.inUse == 0 ? 0.0F : this.logicalSpeed;
   }

   public float getGeneratedSpeed() {
      return this.inUse == 0 ? 0.0F : this.generatedSpeed;
   }

   protected void write(class_2487 compound, boolean clientPacket) {
      this.write(compound, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.write(compound, registries, clientPacket);
      compound.method_10548("Angle", this.angle);
      compound.method_10548("TargetAngle", this.targetAngle);
      if (this.targetAngleToUpdate != this.targetAngle) {
         compound.method_10548("TargetAngleToUpdate", this.targetAngleToUpdate);
      }

      if (clientPacket) {
         compound.method_10556("Held", this.held);
      }

      compound.method_10569("InUse", this.inUse);
      compound.method_10549("SequencedAngleLimit", this.sequencedAngleLimit);
      compound.method_10548("GeneratedSpeed", this.generatedSpeed);
      compound.method_10566("Material", class_2512.method_10686(this.material));
   }

   public void writeSafe(class_2487 compound) {
      super.writeSafe(compound, SimRegistryAccess.of(this.method_10997()));
      compound.method_10566("Material", class_2512.method_10686(this.material));
   }

   protected void read(class_2487 compound, class_7874 registries, boolean clientPacket) {
      super.read(compound, registries, clientPacket);
      this.angle = compound.method_10583("Angle");
      if (clientPacket) {
         this.held = compound.method_10577("Held");
      }

      if (!clientPacket || !SimClickInteractions.STEERING_WHEEL_MANAGER.isBlockActive(this.method_11016())) {
         this.targetAngle = compound.method_10583("TargetAngle");
         if (compound.method_10545("TargetAngleToUpdate")) {
            this.targetAngleToUpdate = compound.method_10583("TargetAngleToUpdate");
         } else {
            this.targetAngleToUpdate = this.targetAngle;
         }
      }

      this.inUse = compound.method_10550("InUse");
      this.sequencedAngleLimit = compound.method_10574("SequencedAngleLimit");
      this.generatedSpeed = compound.method_10583("GeneratedSpeed");
      class_2680 prevMaterial = this.material;
      if (compound.method_10545("Material")) {
         this.material = class_2512.method_10681(this.blockHolderGetter(), compound.method_10562("Material"));
         if (this.material.method_26215()) {
            this.material = class_2246.field_9975.method_9564();
         }

         if (clientPacket && prevMaterial != this.material) {
            this.redraw();
         }
      }
   }

   public boolean shouldRenderShaft() {
      return true;
   }

   protected class_2248 getStressConfigKey() {
      return (class_2248)SimBlocks.STEERING_WHEEL.get();
   }

   public float getRenderAngle(float partialTicks) {
      float renderAngle = class_3532.method_16439(partialTicks, this.oldClientAngle, this.clientAngle);
      class_2350 facing = (class_2350)this.method_11010().method_11654(SteeringWheelBlock.field_11177);
      return facing != class_2350.field_11043 && facing != class_2350.field_11039 ? (float)Math.toRadians(renderAngle) : (float)Math.toRadians(-renderAngle);
   }

   public float getInteractionAngle(float partialTicks) {
      return class_3532.method_16439(partialTicks, this.oldClientAngle, this.clientAngle);
   }

   public class_238 createRenderBoundingBox() {
      return super.createRenderBoundingBox().method_1014(0.4);
   }

   public void tickAudio() {
      super.tickAudio();
      float renderAngle = this.getRenderAngle(0.0F);
      if (Math.abs(Math.abs(this.angle) - this.angleInput.getValue()) < 0.01) {
         renderAngle += (float)(Math.signum(this.angle) * 0.01);
      }

      int playingIncrement = (int)Math.floor(Math.toDegrees(renderAngle) / 45.0);
      if (this.lastPlayedIncrement != playingIncrement) {
         int spokeCrossed = playingIncrement;
         if (this.lastPlayedIncrement - playingIncrement > 0) {
            spokeCrossed = playingIncrement + 1;
         }

         if (spokeCrossed != Math.signum((float)(this.lastPlayedIncrement - playingIncrement)) * 4.0F) {
            switch (spokeCrossed) {
               case -4:
               case 4:
                  AllSoundEvents.CRANKING.playAt(this.field_11863, this.field_11867, 1.25F, 0.85F, true);
                  break;
               case 0:
                  AllSoundEvents.CRANKING.playAt(this.field_11863, this.field_11867, 1.25F, 0.5F, true);
                  break;
               default:
                  AllSoundEvents.CRANKING.playAt(this.field_11863, this.field_11867, 0.5F, 1.25F, true);
            }
         }

         this.lastPlayedIncrement = playingIncrement;
      }
   }

   private void redraw() {
      if (!this.isVirtual()) {
         this.requestModelDataUpdate();
      }

      if (this.method_11002()) {
         this.field_11863.method_8413(this.method_11016(), this.method_11010(), this.method_11010(), 16);
         this.field_11863.method_8398().method_12130().method_15513(this.field_11867);
      }
   }

   public boolean isMaterialValid(class_1799 stack) {
      if (stack.method_7909() instanceof class_1747 blockItem) {
         class_2680 material = blockItem.method_7711().method_9564();
         return material == this.material ? false : material.method_26164(class_3481.field_15471);
      } else {
         return false;
      }
   }

   public class_9062 applyMaterialIfValid(class_1799 stack) {
      if (!(this.isMaterialValid(stack) && stack.method_7909() instanceof class_1747 blockItem)) {
         return class_9062.field_47731;
      } else if (this.field_11863.method_8608() && !this.isVirtual()) {
         return class_9062.field_47728;
      } else {
         this.material = blockItem.method_7711().method_9564();
         this.notifyUpdate();
         this.field_11863.method_20290(2001, this.field_11867, class_2248.method_9507(this.material));
         return class_9062.field_47728;
      }
   }

   private static class SteeringWheelScrollValueBehaviour extends ScrollValueBehaviour {
      public SteeringWheelScrollValueBehaviour(SmartBlockEntity be) {
         super(SimLang.translate("torsion_spring.angle_limit").component(), be, new SteeringWheelBlockEntity.SteeringWheelValueBoxTransform());
         this.withFormatter(v -> Math.abs(v) + CreateLang.translateDirect("generic.unit.degrees", new Object[0]).getString());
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
         return SimLang.number(Math.max(1, Math.abs(settings.value()))).add(CreateLang.translateDirect("generic.unit.degrees", new Object[0])).component();
      }
   }

   private static class SteeringWheelValueBoxTransform extends Sided {
      protected boolean isSideActive(class_2680 state, class_2350 direction) {
         return direction == (state.method_11654(SteeringWheelBlock.ON_FLOOR) ? class_2350.field_11036 : class_2350.field_11033);
      }

      protected class_243 getSouthLocation() {
         return VecHelper.voxelSpace(8.0, 8.0, 15.5);
      }

      public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
         super.rotate(var1, var2, var3, var4);
         class_2350 var5 = (class_2350)var3.method_11654(class_2383.field_11177);
         TransformStack.of(var4).rotateZDegrees(-AngleHelper.horizontalAngle(var5) + 180.0F);
      }
   }
}
