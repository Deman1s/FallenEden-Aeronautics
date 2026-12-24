package dev.simulated_team.simulated.content.blocks.lasers.laser_sensor;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform.Sided;
import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringBehaviour;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.util.SimColors;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_1769;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1936;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2738;
import net.minecraft.class_3829;
import net.minecraft.class_4587;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_7225.class_7874;

public class LaserSensorBlockEntity extends SmartBlockEntity implements class_3829 {
   public int currentPower = 0;
   public int nextPower = 0;
   public int trackedPower = 0;
   private int updateCooldown = 0;
   private static final int MAX_COOLDOWN = 3;
   private FilteringBehaviour filter;
   public double closestHitDistance = Double.MAX_VALUE;
   private double trackedHitDistance = Double.MAX_VALUE;

   public LaserSensorBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
      this.nextPower = 0;
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      behaviours.add(this.filter = new FilteringBehaviour(this, new LaserSensorBlockEntity.FilterValueBoxTransform()).withPredicate(this::isItemValidFilter));
   }

   private boolean isItemValidFilter(class_1799 itemStack) {
      return itemStack.method_7909() instanceof class_1769
         || itemStack.method_31573(SimTags.Items.LASER_POINTER_LENS)
         || itemStack.method_31573(SimTags.Items.LASER_POINTER_RAINBOW);
   }

   public void tick() {
      super.tick();
      if (this.field_11863 != null && !this.field_11863.field_9236) {
         if (this.currentPower != this.nextPower) {
            if (this.currentPower == 0 == (this.nextPower == 0)) {
               this.currentPower = this.nextPower;
               this.field_11863.method_8501(this.field_11867, (class_2680)this.method_11010().method_11657(LaserSensorBlock.POWERED, this.nextPower > 0));
               this.field_11863.method_8452(this.field_11867, this.method_11010().method_26204());
            } else if (this.updateCooldown <= 0) {
               this.currentPower = this.nextPower;
               this.field_11863.method_8501(this.field_11867, (class_2680)this.method_11010().method_11657(LaserSensorBlock.POWERED, this.nextPower > 0));
               this.field_11863.method_8452(this.field_11867, this.method_11010().method_26204());
               boolean powered = (Boolean)this.method_11010().method_11654(LaserSensorBlock.POWERED);
               if (powered) {
                  SimAdvancements.MY_EYE.awardToNearby(this.method_11016(), this.method_10997());
               }

               this.updateCooldown = 3;
            }
         }

         if (this.updateCooldown > 0) {
            this.updateCooldown--;
         }

         this.nextPower = this.trackedPower;
         this.trackedPower = 0;
         this.closestHitDistance = this.trackedHitDistance;
         this.trackedHitDistance = Double.MAX_VALUE;
      }
   }

   public void updateFromPointer(double distance, int directPower) {
      this.trackedHitDistance = Math.min(distance, this.trackedHitDistance);
      if (directPower > this.trackedPower) {
         this.trackedPower = directPower;
      }
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.read(tag, registries, clientPacket);
      this.currentPower = tag.method_10550("CurrentPower");
      this.updateCooldown = Math.clamp((long)tag.method_10550("UpdateCooldown"), 0, 3);
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      super.write(tag, registries, clientPacket);
      tag.method_10569("CurrentPower", this.currentPower);
      tag.method_10569("UpdateCooldown", this.updateCooldown);
   }

   public void method_5448() {
      this.filter.setFilter(class_1799.field_8037);
   }

   public boolean filterColor(int testColor, boolean rainbow) {
      class_1799 stack = this.filter.getFilter();
      boolean rainbowItem = stack.method_31573(SimTags.Items.LASER_POINTER_RAINBOW);
      if (stack.method_7960()) {
         return true;
      } else if (rainbowItem && rainbow) {
         return true;
      } else if (rainbowItem != rainbow) {
         return false;
      } else {
         class_1792 item = stack.method_7909();
         int color = -1;
         if (stack.method_31573(SimTags.Items.LASER_POINTER_LENS)) {
            color = SimColors.MEDIA_OURPLE;
         } else if (item instanceof class_1769 dyeItem) {
            color = dyeItem.method_7802().method_16357();
         }

         return testColor == color;
      }
   }

   private static class FilterValueBoxTransform extends Sided {
      protected boolean isSideActive(class_2680 state, class_2350 direction) {
         return (switch ((class_2738)state.method_11654(LaserSensorBlock.TARGET)) {
            case field_12475, field_12473 -> (class_2350)state.method_11654(LaserSensorBlock.field_11177);
            default -> class_2350.field_11036;
         }).method_10166() == direction.method_10166();
      }

      protected class_243 getSouthLocation() {
         return VecHelper.voxelSpace(8.0, 8.0, 15.5);
      }

      public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
         super.rotate(var1, var2, var3, var4);
         class_2350 var5 = (class_2350)var3.method_11654(LaserSensorBlock.field_11177);
         if (var5.method_10166() != class_2351.field_11052 && this.getSide() == class_2350.field_11036) {
            TransformStack.of(var4).rotateZDegrees(-AngleHelper.horizontalAngle(var5) + 180.0F);
         }
      }
   }
}
