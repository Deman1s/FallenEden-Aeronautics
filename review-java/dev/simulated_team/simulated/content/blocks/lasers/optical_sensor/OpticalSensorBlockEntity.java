package dev.simulated_team.simulated.content.blocks.lasers.optical_sensor;

import com.google.common.collect.ImmutableList;
import com.simibubi.create.content.equipment.clipboard.ClipboardCloneable;
import com.simibubi.create.content.redstone.DirectedDirectionalBlock;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBoard;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsFormatter;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform.Sided;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBehaviour.ValueSettings;
import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.content.blocks.lasers.AbstractLaserBlockEntity;
import dev.simulated_team.simulated.content.blocks.lasers.LaserBehaviour;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.service.SimFluidService;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.awt.Color;
import java.util.List;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_1657;
import net.minecraft.class_1769;
import net.minecraft.class_1799;
import net.minecraft.class_1936;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2738;
import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_3829;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_5250;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_7225.class_7874;
import org.joml.Vector3dc;

public class OpticalSensorBlockEntity extends AbstractLaserBlockEntity implements class_3829, ClipboardCloneable {
   private FilteringBehaviour filter;
   private ScrollValueBehaviour range;
   public LaserBehaviour laser;
   private class_2248 hitBlock = class_2246.field_10124;
   private float rayDistance = this.getRaycastLength();
   private float lastRayDistance = this.getRaycastLength();
   private float opacity = 1.0F;

   public class_2248 getHitBlock() {
      return this.hitBlock;
   }

   public float getHitBlockDistance() {
      if (this.hitBlock.method_9564().method_26215()) {
         return this.getRaycastLength();
      } else {
         Vector3dc pos = Sable.HELPER.projectOutOfSubLevel(this.method_10997(), JOMLConversion.atCenterOf(this.method_11016()));
         Vector3dc hitPos = Sable.HELPER.projectOutOfSubLevel(this.method_10997(), JOMLConversion.toJOML(this.laser.getBlockHitResult().method_17784()));
         return (float)pos.distance(hitPos);
      }
   }

   public boolean hasHit() {
      return !this.hitBlock.method_9564().method_26215();
   }

   public OpticalSensorBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      behaviours.add(this.filter = new FilteringBehaviour(this, new OpticalSensorBlockEntity.FilterValueBoxTransform()));
      int maxRange = (Integer)SimConfigService.INSTANCE.server().blocks.opticalSensorRange.get();
      behaviours.add(
         this.range = new OpticalSensorBlockEntity.RangeScrollValueBehaviour(
               SimLang.translate("optical_sensor.max_length").component(), this, new OpticalSensorBlockEntity.RangeValueBoxTransform()
            )
            .between(1, maxRange)
      );
      this.range.value = maxRange;
      behaviours.add(this.laser = new LaserBehaviour(this, this::gatherStartAndEnd, this::getRaycastLength));
   }

   public void tick() {
      super.tick();
      if (!this.isVirtual()) {
         class_3965 context = this.laser.getBlockHitResult();
         if (context != null && this.method_11002()) {
            this.rayDistance = (float)Math.sqrt(
               Sable.HELPER.distanceSquaredWithSubLevels(this.field_11863, (class_2374)this.laser.getLaserPositions().get().get(true), context.method_17784())
            );
            boolean shouldPower = this.checkFilter(context);
            if (this.lastRayDistance != this.rayDistance || (Boolean)this.method_11010().method_11654(OpticalSensorBlock.POWERED) != shouldPower) {
               this.field_11863.method_8501(this.field_11867, (class_2680)this.method_11010().method_11657(OpticalSensorBlock.POWERED, shouldPower));
               this.field_11863.method_8452(this.field_11867, this.method_11010().method_26204());
               this.invalidateRenderBoundingBox();
            }

            this.lastRayDistance = this.rayDistance;
         }

         if (SimFluidService.INSTANCE.getFluidInItem(this.filter.getFilter()) != null) {
            this.laser.setFluidCollide(class_242.field_1347);
         } else {
            this.laser.setFluidCollide(class_242.field_1348);
         }
      }
   }

   private boolean checkFilter(class_3965 context) {
      class_2680 hitBlock = this.field_11863.method_8320(context.method_17777());
      class_3610 hitFluid = this.field_11863.method_8316(context.method_17777());
      boolean passed = false;
      class_1799 filterItem = this.filter.getFilter();
      if (context.method_17783() != class_240.field_1333) {
         if (!filterItem.method_7960()) {
            class_3611 fluidInItem = SimFluidService.INSTANCE.getFluidInItem(filterItem);
            if (fluidInItem != null && !hitFluid.method_15769()) {
               passed = fluidInItem.method_15780(hitFluid.method_15772());
            } else {
               passed = !hitBlock.method_26215() && this.filter.test(new class_1799(hitBlock.method_26204()));
            }
         } else {
            passed = true;
         }
      }

      this.hitBlock = passed ? hitBlock.method_26204() : class_2246.field_10124;
      return passed;
   }

   @Override
   public class_2350 getDirection() {
      class_2738 target = (class_2738)this.method_11010().method_11654(OpticalSensorBlock.TARGET);
      if (target == class_2738.field_12473) {
         return class_2350.field_11036;
      } else {
         return target == class_2738.field_12475 ? class_2350.field_11033 : (class_2350)this.method_11010().method_11654(OpticalSensorBlock.field_11177);
      }
   }

   @Override
   public boolean shouldCast() {
      return true;
   }

   @Override
   public float getRaycastLength() {
      return this.range.getValue() + 0.5F;
   }

   public int getRange() {
      return this.range.getValue();
   }

   public void setRange(int blocks) {
      int max = (Integer)SimConfigService.INSTANCE.server().blocks.opticalSensorRange.get();
      this.range.setValue(Math.clamp((long)blocks, 1, max));
   }

   public float getRayDistance() {
      return this.rayDistance;
   }

   public boolean tryApplyDye(class_1799 item) {
      if (item.method_7909() instanceof class_1769 dyeItem) {
         Color color = new Color(dyeItem.method_7802().method_16357());
         if (color.getRed() == color.getGreen() && color.getGreen() == color.getBlue()) {
            this.opacity = color.getRed() / 255.0F;
            this.opacity = this.opacity * this.opacity;
            this.method_5431();
            this.sendData();
            return true;
         }
      }

      return false;
   }

   public float getOpacity() {
      return this.opacity;
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.read(tag, registries, clientPacket);
      this.opacity = Math.clamp(tag.method_10545("Opacity") ? tag.method_10583("Opacity") : 1.0F, 0.0F, 1.0F);
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.write(tag, registries, clientPacket);
      tag.method_10548("Opacity", this.opacity);
   }

   public void method_5448() {
      this.filter.setFilter(class_1799.field_8037);
   }

   public String getClipboardKey() {
      return "OpticalSensor";
   }

   public boolean writeToClipboard(class_2487 tag, class_2350 side) {
      tag.method_10548("Opacity", this.getOpacity());
      return true;
   }

   public boolean readFromClipboard(class_2487 tag, class_1657 player, class_2350 side, boolean simulate) {
      if (simulate) {
         return true;
      } else {
         this.opacity = tag.method_10583("Opacity");
         return true;
      }
   }

   private static class FilterValueBoxTransform extends Sided {
      protected boolean isSideActive(class_2680 state, class_2350 direction) {
         return (switch ((class_2738)state.method_11654(OpticalSensorBlock.TARGET)) {
            case field_12475, field_12473 -> (class_2350)state.method_11654(OpticalSensorBlock.field_11177);
            default -> class_2350.field_11036;
         }).method_10166() == direction.method_10166();
      }

      protected class_243 getSouthLocation() {
         return VecHelper.voxelSpace(8.0, 8.0, 15.5);
      }

      public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
         super.rotate(var1, var2, var3, var4);
         class_2350 var5 = (class_2350)var3.method_11654(DirectedDirectionalBlock.field_11177);
         if (var5.method_10166() != class_2351.field_11052 && this.getSide() == class_2350.field_11036) {
            TransformStack.of(var4).rotateZDegrees(-AngleHelper.horizontalAngle(var5) + 180.0F);
         }
      }
   }

   private static class RangeScrollValueBehaviour extends ScrollValueBehaviour {
      public RangeScrollValueBehaviour(class_2561 label, SmartBlockEntity be, ValueBoxTransform slot) {
         super(label, be, slot);
      }

      public ValueSettingsBoard createBoard(class_1657 player, class_3965 hitResult) {
         return new ValueSettingsBoard(
            this.label,
            this.max,
            15,
            ImmutableList.of(class_2561.method_43471("simulated.unit.length_blocks")),
            new ValueSettingsFormatter(this::formatSettings)
         );
      }

      public class_5250 formatSettings(ValueSettings settings) {
         int value = Math.max(1, settings.value());
         return class_2561.method_43470(String.valueOf(value));
      }
   }

   private static class RangeValueBoxTransform extends Sided {
      protected boolean isSideActive(class_2680 state, class_2350 direction) {
         DirectedDirectionalBlock.getTargetDirection(state);
         return DirectedDirectionalBlock.getTargetDirection(state).method_10153() == direction;
      }

      protected class_243 getSouthLocation() {
         return VecHelper.voxelSpace(8.0, 8.0, 15.5);
      }

      public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
         super.rotate(var1, var2, var3, var4);
         class_2350 var5 = (class_2350)var3.method_11654(DirectedDirectionalBlock.field_11177);
         if (var5.method_10166() != class_2351.field_11052 && this.getSide() == class_2350.field_11036) {
            TransformStack.of(var4).rotateZDegrees(-AngleHelper.horizontalAngle(var5) + 180.0F);
         }
      }
   }
}
