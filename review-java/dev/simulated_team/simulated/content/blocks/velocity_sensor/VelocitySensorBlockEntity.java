package dev.simulated_team.simulated.content.blocks.velocity_sensor;

import com.google.common.collect.ImmutableList;
import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBoard;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsFormatter;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform.Sided;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBehaviour.ValueSettings;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.content.blocks.util.AbstractDirectionalAxisBlock;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.lang.ref.WeakReference;
import java.util.List;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_5250;
import net.minecraft.class_7225.class_7874;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class VelocitySensorBlockEntity extends SmartBlockEntity implements IHaveGoggleInformation {
   private float adjustedVelocity;
   private int signedRedstoneStrength;
   private Vector3dc currentNormal;
   private WeakReference<SubLevel> subLevelReference;
   private VelocitySensorBlockEntity.VelocitySensorScrollValueBehaviour maxSpeed;
   private final LerpedFloat fanSpeed = LerpedFloat.linear().chase(0.0, 0.5, Chaser.EXP);
   private float fanAngle = 0.0F;
   private float oldFanAngle = 0.0F;

   public VelocitySensorBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.subLevelReference = new WeakReference<>(null);
      this.adjustedVelocity = 0.0F;
      this.signedRedstoneStrength = 0;
      this.currentNormal = new Vector3d();
   }

   public void addBehaviours(List<BlockEntityBehaviour> list) {
      this.maxSpeed = new VelocitySensorBlockEntity.VelocitySensorScrollValueBehaviour(
         SimLang.translate("velocity_sensor.description").component(), this, new VelocitySensorBlockEntity.VelocitySensorValueBoxTransform()
      );
      this.maxSpeed.between(1, 50);
      this.maxSpeed.value = 10;
      this.maxSpeed.withFormatter(value -> value + " m/s");
      list.add(this.maxSpeed);
   }

   public void initialize() {
      super.initialize();
      this.subLevelReference = new WeakReference<>(Sable.HELPER.getContaining(this.method_10997(), this.field_11867));
   }

   public void tick() {
      this.currentNormal = JOMLConversion.toJOML(class_243.method_24954(AbstractDirectionalAxisBlock.getDirectionOfAxis(this.method_11010()).method_10163()));
      super.tick();
      SubLevel subLevel = this.subLevelReference.get();
      int redstoneStrengthBefore = this.signedRedstoneStrength;
      if (!this.field_11863.field_9236) {
         if (subLevel != null) {
            float dot = (float)this.getGlobalVelocity().dot(subLevel.logicalPose().transformNormal(this.currentNormal, new Vector3d()));
            if (Math.abs(dot) > 0.05) {
               this.adjustedVelocity = dot;
            } else {
               this.adjustedVelocity = 0.0F;
            }

            this.signedRedstoneStrength = (int)Math.clamp(this.getAdjustedVelocity() / this.maxSpeed.getValue() * 15.0F, -15.0F, 15.0F);
         } else {
            this.adjustedVelocity = 0.0F;
            this.signedRedstoneStrength = 0;
         }

         if (redstoneStrengthBefore != this.signedRedstoneStrength) {
            int power;
            if (this.signedRedstoneStrength == 0) {
               power = 0;
            } else if (this.signedRedstoneStrength < 0) {
               power = 1;
            } else {
               power = 2;
            }

            this.field_11863.method_8501(this.field_11867, (class_2680)this.method_11010().method_11657(VelocitySensorBlock.POWERED, power));
            class_2350 axisDir = AbstractDirectionalAxisBlock.getDirectionOfAxis(this.method_11010());
            this.field_11863.method_8452(this.field_11867, this.method_11010().method_26204());
            this.field_11863.method_8452(this.field_11867.method_10093(axisDir), this.method_11010().method_26204());
            this.field_11863.method_8452(this.field_11867.method_10093(axisDir.method_10153()), this.method_11010().method_26204());
         }

         this.sendData();
      } else {
         this.fanSpeed.updateChaseTarget(class_3532.method_15363(this.getAdjustedVelocity() / this.maxSpeed.getValue(), -1.0F, 1.0F));
         this.fanSpeed.tickChaser();
         this.oldFanAngle = this.fanAngle;
         this.fanAngle = this.fanAngle + this.fanSpeed.getValue();
      }
   }

   public ScrollValueBehaviour getMaxSpeed() {
      return this.maxSpeed;
   }

   public float getFanAngle(float pt) {
      return class_3532.method_16439(pt, this.oldFanAngle, this.fanAngle);
   }

   private Vector3d getGlobalVelocity() {
      SubLevel subLevel = this.subLevelReference.get();
      if (subLevel == null) {
         return new Vector3d();
      } else {
         Vector3d jomlPos = JOMLConversion.toJOML(this.field_11867.method_46558());
         return subLevel.logicalPose()
            .transformPosition(jomlPos, new Vector3d())
            .sub(subLevel.lastPose().transformPosition(jomlPos, new Vector3d()), jomlPos)
            .mul(20.0);
      }
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.write(tag, registries, clientPacket);
      tag.method_10548("AdjustedVelocity", this.getAdjustedVelocity());
      tag.method_10569("SignedRedstoneStrength", this.signedRedstoneStrength);
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.read(tag, registries, clientPacket);
      this.adjustedVelocity = tag.method_10583("AdjustedVelocity");
      this.signedRedstoneStrength = class_3532.method_15340(-15, 15, tag.method_10550("SignedRedstoneStrength"));
   }

   public Vector3dc getCurrentNormal() {
      return this.currentNormal;
   }

   public int getRedstoneStrength() {
      return class_3532.method_15382(this.signedRedstoneStrength);
   }

   public boolean addToGoggleTooltip(List<class_2561> tooltip, boolean isPlayerSneaking) {
      if (this.subLevelReference.get() != null) {
         SimLang.number(Math.abs(this.getAdjustedVelocity())).text(" m/s").forGoggles(tooltip);
      }

      return super.addToGoggleTooltip(tooltip, isPlayerSneaking);
   }

   public float getAdjustedVelocity() {
      return this.adjustedVelocity;
   }

   public static class VelocitySensorScrollValueBehaviour extends ScrollValueBehaviour {
      private boolean towards;

      public VelocitySensorScrollValueBehaviour(class_2561 label, SmartBlockEntity be, ValueBoxTransform slot) {
         super(label, be, slot);
      }

      public ValueSettingsBoard createBoard(class_1657 player, class_3965 hitResult) {
         ImmutableList<class_2561> rows = ImmutableList.of(
            SimLang.translate("velocity_sensor.selection.away").component(), SimLang.translate("velocity_sensor.selection.towards").component()
         );
         return new ValueSettingsBoard(this.label, this.max, 10, rows, new ValueSettingsFormatter(this::formatValue));
      }

      public class_5250 formatValue(ValueSettings settings) {
         return SimLang.number(settings.value()).component().method_27693(" m/s");
      }

      public void setValueSettings(class_1657 player, ValueSettings valueSetting, boolean ctrlDown) {
         super.setValueSettings(player, valueSetting, ctrlDown);
         this.towards = valueSetting.row() == 1;
      }

      public int getValue() {
         return super.getValue() * (this.towards ? 1 : -1);
      }

      public ValueSettings getValueSettings() {
         return new ValueSettings(this.towards ? 1 : 0, this.value);
      }

      public boolean isTowards() {
         return this.towards;
      }

      public void read(class_2487 nbt, boolean clientPacket) {
         this.towards = nbt.method_10577("ScrollValueTowards");
         super.read(nbt, SimRegistryAccess.of(this.getWorld()), clientPacket);
      }

      public void write(class_2487 nbt, boolean clientPacket) {
         nbt.method_10556("ScrollValueTowards", this.towards);
         super.write(nbt, SimRegistryAccess.of(this.getWorld()), clientPacket);
      }
   }

   private static class VelocitySensorValueBoxTransform extends Sided {
      protected class_243 getSouthLocation() {
         return VecHelper.voxelSpace(8.0, 8.0, 12.8);
      }

      public float getScale() {
         return 0.35F;
      }

      protected boolean isSideActive(class_2680 state, class_2350 direction) {
         return AbstractDirectionalAxisBlock.getAxis(state) == direction.method_10166();
      }
   }
}
