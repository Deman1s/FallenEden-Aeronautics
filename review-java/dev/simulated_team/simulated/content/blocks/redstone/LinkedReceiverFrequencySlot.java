package dev.simulated_team.simulated.content.blocks.redstone;

import com.simibubi.create.content.redstone.link.RedstoneLinkBlock;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform.Dual;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.class_1936;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_2350.class_2351;

public class LinkedReceiverFrequencySlot extends Dual {
   class_243 horizontal = VecHelper.voxelSpace(5.0, 3.0, 2.5);
   class_243 vertical = VecHelper.voxelSpace(11.0, 2.5, 3.0);

   public LinkedReceiverFrequencySlot(boolean first) {
      super(first);
   }

   public class_243 getLocalOffset(class_1936 var1, class_2338 var2, class_2680 var3) {
      class_2350 var4 = (class_2350)var3.method_11654(RedstoneLinkBlock.field_10927);
      class_243 var5 = this.vertical;
      if (var4.method_10166().method_10179()) {
         var5 = this.horizontal;
         if (this.isFirst()) {
            var5 = var5.method_1031(0.0, 0.625, 0.0);
         }

         return this.rotateHorizontally(var3, var5);
      } else {
         if (this.isFirst()) {
            var5 = var5.method_1031(0.0, 0.0, 0.625);
         }

         return VecHelper.rotateCentered(var5, var4 == class_2350.field_11033 ? 180.0 : 0.0, class_2351.field_11048);
      }
   }

   public void rotate(class_1936 var1, class_2338 var2, class_2680 var3, class_4587 var4) {
      class_2350 var5 = (class_2350)var3.method_11654(RedstoneLinkBlock.field_10927);
      float var6 = var5.method_10166().method_10178() ? 0.0F : AngleHelper.horizontalAngle(var5) + 180.0F;
      float var7 = var5 == class_2350.field_11036 ? 90.0F : (var5 == class_2350.field_11033 ? 270.0F : 0.0F);
      ((PoseTransformStack)TransformStack.of(var4).rotateYDegrees(var6)).rotateXDegrees(var7);
   }

   public float getScale() {
      return 0.5F;
   }
}
