package dev.simulated_team.simulated.util;

import java.util.Arrays;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_2350.class_2351;

public class SimDirectionUtil {
   public static final class_2350[] VALUES = class_2350.values();
   public static class_2350[] X_AXIS_PLANE = new class_2350[]{class_2350.field_11043, class_2350.field_11035, class_2350.field_11033, class_2350.field_11036};
   public static class_2350[] Y_AXIS_PLANE = new class_2350[]{class_2350.field_11043, class_2350.field_11035, class_2350.field_11034, class_2350.field_11039};
   public static class_2350[] Z_AXIS_PLANE = new class_2350[]{class_2350.field_11033, class_2350.field_11036, class_2350.field_11034, class_2350.field_11039};
   public static class_2338[] CUBIC_OFFSET = class_2338.method_17962(-1, -1, -1, 1, 1, 1).map(class_2338::method_10062).toArray(class_2338[]::new);

   public static class_2350[] getSurroundingDirections(class_2351 axis) {
      return switch (axis) {
         case field_11048 -> X_AXIS_PLANE;
         case field_11052 -> Y_AXIS_PLANE;
         case field_11051 -> Z_AXIS_PLANE;
         default -> throw new MatchException(null, null);
      };
   }

   public static class_2350[] getDirectionsExcept(class_2350 dirToIgnore) {
      return Arrays.stream(class_2350.values()).filter(d -> d != dirToIgnore).toArray(class_2350[]::new);
   }

   public static class_2350 directionFromNormal(class_2382 normal) {
      for (class_2350 dir : class_2350.values()) {
         if (dir.method_10163().equals(normal)) {
            return dir;
         }
      }

      return class_2350.field_11036;
   }
}
