package dev.simulated_team.simulated.content.blocks.nav_table.navigation_target;

import dev.simulated_team.simulated.content.blocks.nav_table.NavTableBlock;
import dev.simulated_team.simulated.content.blocks.nav_table.NavTableBlockEntity;
import dev.simulated_team.simulated.index.SimDataComponents;
import dev.simulated_team.simulated.util.SimMathUtils;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniond;

public interface NavigationTarget {
   @Nullable
   class_243 getTarget(NavTableBlockEntity var1, class_1799 var2);

   default float getDeadzone() {
      return 2.0F;
   }

   default float getMaxRange() {
      return 0.0F;
   }

   default float getModulatingRange() {
      return 200.0F;
   }

   default int getRedstoneStrength(NavTableBlockEntity navBE, class_2350 direction, class_1799 self) {
      return this.calculateSideStrength(navBE, direction, self);
   }

   default int calculateModulatingStrength(NavTableBlockEntity navBE, class_1799 self) {
      class_243 currentTarget = navBE.getTargetPosition(false);
      if (currentTarget == null) {
         return 0;
      } else {
         class_243 target = navBE.getTargetPosition(true);
         class_243 navPos = navBE.getProjectedSelfPos();
         double distance = target.method_1022(navPos);
         return (int)Math.round((this.getModulatingRange() - distance) * (15.0F / this.getModulatingRange()));
      }
   }

   default int calculateSideStrength(NavTableBlockEntity navBE, class_2350 direction, class_1799 self) {
      class_243 currentTarget = navBE.getTargetPosition(false);
      if (currentTarget == null) {
         return 0;
      } else {
         class_2350 facing = (class_2350)navBE.method_11010().method_11654(NavTableBlock.field_10927);
         class_2382 normal = facing.method_10163();
         class_243 projectedTarget = navBE.getTargetPosition(true);
         class_243 navPos = navBE.getProjectedSelfPos();
         class_243 differenceVec = projectedTarget.method_1020(navPos);
         Quaterniond worldshellRot = navBE.getSublevelRot();
         differenceVec = SimMathUtils.rotateQuat(differenceVec, worldshellRot);
         class_243 projectedPos = getPlaneProjectedPos(differenceVec, normal);
         double distance = projectedPos.method_1033();
         if (this.getMaxRange() > 0.0F && distance > this.getMaxRange() - 1.0E-4) {
            return 0;
         } else if (distance < this.getDeadzone() - 1.0E-4) {
            return 0;
         } else {
            double dot = -projectedPos.method_1026(class_243.method_24954(direction.method_10163())) / distance;
            return (int)(Math.asin(dot) / Math.PI * 30.0 + 0.5);
         }
      }
   }

   default double distanceToTarget(NavTableBlockEntity blockEntity) {
      class_243 targetPosition = blockEntity.getTargetPosition(true);
      return targetPosition != null ? blockEntity.getProjectedSelfPos().method_1022(targetPosition) : -1.0;
   }

   default void onInsert(class_1799 itemStack, NavTableBlockEntity be, @Nullable class_1657 player) {
   }

   default void onExtract(class_1799 itemStack, NavTableBlockEntity be, @Nullable class_1657 player) {
   }

   static class_243 getPlaneProjectedPos(class_243 targetPos, class_2382 normal) {
      double dot = targetPos.method_1026(class_243.method_24954(normal));
      return targetPos.method_1020(class_243.method_24954(normal).method_1021(dot));
   }

   @Nullable
   static NavigationTarget ofStack(class_1799 itemStack) {
      return (NavigationTarget)itemStack.method_57824(SimDataComponents.TARGET);
   }
}
