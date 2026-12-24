package dev.simulated_team.simulated.content.blocks.lasers.laser_pointer;

import com.simibubi.create.content.equipment.clipboard.ClipboardCloneable;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform.Sided;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.simulated_team.simulated.content.blocks.lasers.AbstractLaserBlockEntity;
import dev.simulated_team.simulated.content.blocks.lasers.laser_sensor.LaserSensorBlockEntity;
import dev.simulated_team.simulated.content.blocks.lasers.laser_sensor.LaserSensorInteractorBehaviour;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.util.SimColors;
import dev.simulated_team.simulated.util.SimLevelUtil;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import java.util.List;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_1657;
import net.minecraft.class_1936;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_7225.class_7874;

public class LaserPointerBlockEntity extends AbstractLaserBlockEntity implements ClipboardCloneable {
   private ScrollValueBehaviour range;
   public LaserSensorInteractorBehaviour sensorInteraction;
   private boolean rainbow;
   public int laserColor = SimColors.MEDIA_OURPLE;
   protected int bestPower;
   public class_243 currentHitPos = class_243.field_1353;

   public LaserPointerBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
      int rangeMax = (Integer)SimConfigService.INSTANCE.server().blocks.laserPointerRange.get();
      this.range = new ScrollValueBehaviour(
            SimLang.translate("laser_pointer.max_length").component(), this, new LaserPointerBlockEntity.RangeValueBoxTransform()
         )
         .between(1, rangeMax);
      this.range.value = rangeMax;
      this.sensorInteraction = new LaserSensorInteractorBehaviour(this, this::gatherStartAndEnd, this::getRaycastLength, this::getPower, this::matchesSensor);
      this.sensorInteraction.setShouldCast(this::shouldCast);
      behaviours.add(this.sensorInteraction);
      behaviours.add(this.range);
   }

   public void tick() {
      if (this.field_11863 != null && SimLevelUtil.isAreaActuallyLoaded(this.field_11863, this.field_11867, 2)) {
         if (!this.field_11863.field_9236 || this.isVirtual()) {
            int currentPower = this.field_11863.method_49804(this.field_11867);
            if (currentPower != this.bestPower) {
               this.bestPower = currentPower;
               this.sendData();
            }
         }

         super.tick();
         if (!this.shouldCast()) {
            this.currentHitPos = class_243.field_1353;
         } else if (!this.isVirtual()) {
            class_3965 context = this.sensorInteraction.getBlockHitResult();
            if (context.method_17783() != class_240.field_1333) {
               this.currentHitPos = context.method_17784();
            } else {
               this.currentHitPos = class_243.field_1353;
            }
         }
      }
   }

   public boolean isAmethyst() {
      return this.laserColor == SimColors.MEDIA_OURPLE && !this.isRainbow();
   }

   public int getPower() {
      return this.method_11010().method_11654(LaserPointerBlock.INVERTED) ? 15 - this.bestPower : this.bestPower;
   }

   protected void read(class_2487 tag, class_7874 registries, boolean clientPacket) {
      this.laserColor = tag.method_10573("LaserColor", 99) ? tag.method_10550("LaserColor") : SimColors.MEDIA_OURPLE;
      this.bestPower = tag.method_10550("BestPower");
      this.rainbow = tag.method_10577("Rainbow");
      this.currentHitPos = this.readHitPos(tag);
      super.read(tag, registries, clientPacket);
   }

   protected void write(class_2487 tag, boolean clientPacket) {
      this.write(tag, SimRegistryAccess.of(this.field_11863), clientPacket);
   }

   protected void write(class_2487 tag, class_7874 registries, boolean clientPacket) {
      tag.method_10569("LaserColor", this.laserColor);
      tag.method_10569("BestPower", this.bestPower);
      tag.method_10556("Rainbow", this.isRainbow());
      this.writeHitPos(tag);
      super.write(tag, registries, clientPacket);
   }

   private void writeHitPos(class_2487 tag) {
      tag.method_10566("HitPos", VecHelper.writeNBT(this.currentHitPos));
   }

   private class_243 readHitPos(class_2487 tag) {
      class_243 currentHit = class_243.field_1353;
      if (tag.method_10545("HitPos")) {
         currentHit = VecHelper.readNBT(tag.method_10554("HitPos", 10));
      }

      return currentHit;
   }

   @Override
   public class_2350 getDirection() {
      return (class_2350)this.method_11010().method_11654(LaserPointerBlock.field_10927);
   }

   @Override
   public float getRaycastLength() {
      return this.range.value;
   }

   @Override
   public boolean shouldCast() {
      return this.getPower() != 0;
   }

   public void setLaserColor(int color) {
      this.laserColor = color;
      this.method_5431();
      this.sendData();
   }

   public int getLaserColor() {
      return this.laserColor;
   }

   public boolean matchesSensor(LaserSensorBlockEntity sensor) {
      return sensor.filterColor(this.laserColor, this.rainbow);
   }

   public String getClipboardKey() {
      return "LaserPointer";
   }

   public boolean writeToClipboard(class_2487 tag, class_2350 side) {
      tag.method_10569("Color", this.laserColor);
      tag.method_10556("Rainbow", this.isRainbow());
      return true;
   }

   public boolean readFromClipboard(class_2487 tag, class_1657 player, class_2350 side, boolean simulate) {
      if (simulate) {
         return true;
      } else {
         this.setLaserColor(tag.method_10550("Color"));
         this.setRainbow(tag.method_10577("Rainbow"));
         return true;
      }
   }

   public boolean isRainbow() {
      return this.rainbow;
   }

   public void setRainbow(boolean rainbow) {
      this.rainbow = rainbow;
      if (!this.method_10997().field_9236) {
         this.notifyUpdate();
      }
   }

   private static class RangeValueBoxTransform extends Sided {
      protected boolean isSideActive(class_2680 state, class_2350 direction) {
         return ((class_2350)state.method_11654(LaserPointerBlock.field_10927)).method_10153() == direction;
      }

      protected class_243 getSouthLocation() {
         return VecHelper.voxelSpace(8.0, 8.0, 15.5);
      }

      public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
         super.rotate(var1, var2, var3, var4);
         class_2350 var5 = (class_2350)var3.method_11654(LaserPointerBlock.field_10927);
         if (var5.method_10166() != class_2351.field_11052 && this.getSide() == class_2350.field_11036) {
            TransformStack.of(var4).rotateZDegrees(-AngleHelper.horizontalAngle(var5) + 180.0F);
         }
      }
   }
}
