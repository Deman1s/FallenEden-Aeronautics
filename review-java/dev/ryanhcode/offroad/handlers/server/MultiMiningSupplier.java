package dev.ryanhcode.offroad.handlers.server;

import javax.annotation.Nullable;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;

public interface MultiMiningSupplier {
   float getBreakingSpeed(class_1937 var1, class_2338 var2, class_2680 var3);

   boolean isActive();

   @Nullable
   class_2338 getLocation();

   void itemCallback(class_1799 var1);
}
