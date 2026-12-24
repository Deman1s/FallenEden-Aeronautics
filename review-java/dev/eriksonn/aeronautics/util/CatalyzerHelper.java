package dev.eriksonn.aeronautics.util;

import dev.eriksonn.aeronautics.index.AeroTags;
import net.minecraft.class_1799;

public class CatalyzerHelper {
   public static boolean isCatalyzer(class_1799 item) {
      return item.method_31573(AeroTags.ItemTags.LEVITITE_CATALYZER) || item.method_31573(AeroTags.ItemTags.LEVITITE_SOUL_CATALYZER);
   }
}
