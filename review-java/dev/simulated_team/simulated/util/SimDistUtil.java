package dev.simulated_team.simulated.util;

import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_310;
import org.jetbrains.annotations.Nullable;

public class SimDistUtil {
   @Nullable
   public static class_1657 getClientPlayer() {
      return class_310.method_1551().field_1724;
   }

   public static float getPartialTick() {
      return class_310.method_1551().method_60646().method_60637(true);
   }

   public static class_239 getHitResult() {
      return class_310.method_1551().field_1765;
   }
}
