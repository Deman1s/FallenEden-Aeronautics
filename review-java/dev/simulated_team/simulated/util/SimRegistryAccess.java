package dev.simulated_team.simulated.util;

import net.minecraft.class_1937;
import net.minecraft.class_5455;
import net.minecraft.class_7923;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.Nullable;

public final class SimRegistryAccess {
   private SimRegistryAccess() {
   }

   public static class_7874 of(@Nullable class_1937 level) {
      return (class_7874)(level != null ? level.method_30349() : class_5455.method_40302(class_7923.field_41167));
   }
}
