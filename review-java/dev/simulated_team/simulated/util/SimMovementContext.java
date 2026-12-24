package dev.simulated_team.simulated.util;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniond;

public record SimMovementContext(class_1937 level, class_243 localPosition, class_243 globalPosition, Quaterniond orientation, @Nullable SubLevel subLevel) {
   public static SimMovementContext getMovementContext(class_1937 level, class_243 position) {
      SubLevel subLevel = Sable.HELPER.getContaining(level, position);
      if (subLevel != null) {
         Pose3d logicalPose = subLevel.logicalPose();
         class_243 globalPosition = logicalPose.transformPosition(position);
         Quaterniond orientation = logicalPose.orientation();
         return new SimMovementContext(level, position, globalPosition, orientation, subLevel);
      } else {
         return new SimMovementContext(level, position, position, new Quaterniond(), null);
      }
   }

   public class_2338 localBlockPos() {
      return class_2338.method_49637(this.localPosition.method_10216(), this.localPosition.method_10214(), this.localPosition.method_10215());
   }
}
