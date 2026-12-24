package dev.simulated_team.simulated.content.blocks.directional_gearshift;

import com.simibubi.create.content.kinetics.transmission.SplitShaftBlockEntity;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_2680;

public class DirectionalGearshiftBlockEntity extends SplitShaftBlockEntity {
   public DirectionalGearshiftBlockEntity(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   public float getRotationSpeedModifier(class_2350 face) {
      if (this.hasSource()) {
         if (face == this.getSourceFacing()) {
            return 1.0F;
         }

         boolean leftPowered = (Boolean)this.method_11010().method_11654(DirectionalGearshiftBlock.LEFT_POWERED);
         boolean rightPowered = (Boolean)this.method_11010().method_11654(DirectionalGearshiftBlock.RIGHT_POWERED);
         if (rightPowered && leftPowered) {
            return 0.0F;
         }

         if (leftPowered) {
            return 1.0F;
         }

         if (rightPowered) {
            return -1.0F;
         }
      }

      return 0.0F;
   }
}
