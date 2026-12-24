package dev.simulated_team.simulated.content.blocks.lasers.laser_sensor;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BehaviourType;
import dev.ryanhcode.sable.Sable;
import dev.simulated_team.simulated.content.blocks.lasers.LaserBehaviour;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.createmod.catnip.data.Couple;
import net.minecraft.class_1937;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_2738;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;
import org.jetbrains.annotations.Nullable;

public class LaserSensorInteractorBehaviour extends LaserBehaviour {
   public static final BehaviourType<LaserSensorInteractorBehaviour> TYPE = new BehaviourType();
   private LaserSensorBlockEntity previousSensor = null;
   public Supplier<Integer> directPower;
   public final Predicate<LaserSensorBlockEntity> filter;

   public LaserSensorInteractorBehaviour(
      SmartBlockEntity be,
      Supplier<Couple<class_243>> positions,
      Supplier<Float> range,
      Supplier<Integer> directPower,
      Predicate<LaserSensorBlockEntity> filter
   ) {
      super(be, positions, range);
      this.directPower = directPower;
      this.filter = filter;
   }

   @Override
   public void tick() {
      class_1937 level = this.blockEntity.method_10997();
      if (level != null) {
         super.tick();
         if (!this.checkAndUpdateSensor(this.getBlockHitResult(), this.getEntityHitResult())) {
            this.resetPrevData();
         }
      }
   }

   private boolean checkAndUpdateSensor(@Nullable class_3965 bhr, @Nullable class_3966 ehr) {
      if (bhr == null || bhr.method_17783() == class_240.field_1333) {
         return false;
      } else if (this.getClosestHitResult() instanceof class_3966) {
         return false;
      } else {
         class_2586 be = this.getWorld().method_8321(bhr.method_17777());
         if (be instanceof LaserSensorBlockEntity lbe) {
            if (this.getProperFacing(be.method_11010()) != bhr.method_17780() || !this.filter.test(lbe)) {
               return false;
            }

            this.updateHitSensor(lbe, bhr);
         }

         return true;
      }
   }

   private class_2350 getProperFacing(class_2680 sensor) {
      class_2350 normal = (class_2350)sensor.method_11654(LaserSensorBlock.field_11177);
      class_2738 target = (class_2738)sensor.method_11654(LaserSensorBlock.TARGET);
      if (target.method_15434().equals("ceiling")) {
         normal = class_2350.field_11036;
      }

      if (target.method_15434().equals("floor")) {
         normal = class_2350.field_11033;
      }

      return normal;
   }

   private void updateHitSensor(LaserSensorBlockEntity sensorBE, class_3965 context) {
      if (sensorBE != this.previousSensor) {
         this.resetPrevData();
      }

      float distance = (float)Math.sqrt(
         Sable.HELPER.distanceSquaredWithSubLevels(sensorBE.method_10997(), (class_2374)this.getLaserPositions().get().get(true), context.method_17784())
      );
      sensorBE.updateFromPointer(distance, this.directPower.get());
      this.previousSensor = sensorBE;
   }

   private void resetPrevData() {
      this.previousSensor = null;
   }

   @Override
   public BehaviourType<?> getType() {
      return super.getType();
   }
}
