package dev.simulated_team.simulated.content.entities.honey_glue;

import dev.simulated_team.simulated.service.SimConfigService;
import net.createmod.catnip.data.Pair;
import net.minecraft.class_238;

public class HoneyGlueMaxSizing {
   public static Pair<Boolean, String> checkBounds(class_238 bb) {
      if (bb == null || !isFinite(bb)) {
         return Pair.of(false, "Invalid glue bounds");
      } else if (checkBBMin(bb)) {
         return Pair.of(false, "Contracted area is too small");
      } else {
         return checkBBMax(bb) ? Pair.of(false, "Expanded area is too large") : Pair.of(true, "");
      }
   }

   public static boolean isFinite(class_238 bb) {
      return Double.isFinite(bb.field_1323)
         && Double.isFinite(bb.field_1322)
         && Double.isFinite(bb.field_1321)
         && Double.isFinite(bb.field_1320)
         && Double.isFinite(bb.field_1325)
         && Double.isFinite(bb.field_1324)
         && bb.field_1323 <= bb.field_1320
         && bb.field_1322 <= bb.field_1325
         && bb.field_1321 <= bb.field_1324;
   }

   public static boolean checkBBMin(class_238 bb) {
      return bb.method_17939() < 1.0 || bb.method_17940() < 1.0 || bb.method_17941() < 1.0;
   }

   public static boolean checkBBMax(class_238 bb) {
      int max = (Integer)SimConfigService.INSTANCE.server().assembly.honeyGlueRange.get();
      return bb.method_17939() > max || bb.method_17940() > max || bb.method_17941() > max;
   }
}
