package dev.ryanhcode.offroad.index;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.ryanhcode.offroad.Offroad;

public class OffroadPartialModels {
   public static final PartialModel DIODE_LEFT = block("wheel_mount/diode_left");
   public static final PartialModel DIODE_RIGHT = block("wheel_mount/diode_right");
   public static final PartialModel TELE_OUTER = block("wheel_mount/tele_outer");
   public static final PartialModel TELE_INNER = block("wheel_mount/tele_inner");
   public static final PartialModel TELE_MOUNT = block("wheel_mount/mount");
   public static final PartialModel SPRING_UPPER = block("wheel_mount/spring_upper");
   public static final PartialModel SPRING_MIDDLE = block("wheel_mount/spring_middle");
   public static final PartialModel SPRING_LOWER = block("wheel_mount/spring_lower");
   public static final PartialModel ROCK_CUTTING_WHEEL_WHEEL = block("rockcutting_wheel/wheel");

   private static PartialModel block(String path) {
      return PartialModel.of(Offroad.path("block/" + path));
   }

   private static PartialModel entity(String path) {
      return PartialModel.of(Offroad.path("entity/" + path));
   }

   private static PartialModel item(String path) {
      return PartialModel.of(Offroad.path("item/" + path));
   }

   public static void init() {
   }
}
