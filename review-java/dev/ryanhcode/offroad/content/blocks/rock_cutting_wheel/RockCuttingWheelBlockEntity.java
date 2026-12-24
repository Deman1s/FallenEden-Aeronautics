package dev.ryanhcode.offroad.content.blocks.rock_cutting_wheel;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import java.util.List;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_2741;

public class RockCuttingWheelBlockEntity extends SmartBlockEntity {
   private final LerpedFloat angle = LerpedFloat.angular();
   private int maxDuration;
   private int duration;
   private float manuallyAnimatedSpeed;

   public RockCuttingWheelBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   public void tick() {
      super.tick();
      if (this.isVirtual()) {
         if (this.duration + 2 > this.maxDuration) {
            this.manuallyAnimatedSpeed = 0.0F;
         } else {
            this.duration++;
         }

         this.angle.chase(this.angle.getValue() + this.manuallyAnimatedSpeed, 1.0, Chaser.EXP);
         this.angle.tickChaser();
      }
   }

   public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
   }

   protected class_238 createRenderBoundingBox() {
      return class_238.method_54784(
         this.field_11867, this.field_11867.method_10081(((class_2350)this.method_11010().method_11654(class_2741.field_12525)).method_10163())
      );
   }

   public float getAnimatedSpeed(float partialTicks) {
      return this.angle.getValue(partialTicks);
   }

   public void setAnimatedSpeed(float speed) {
      this.manuallyAnimatedSpeed = speed;
   }

   public void setMaxDuration(int duration) {
      this.maxDuration = duration;
      this.duration = 0;
   }
}
