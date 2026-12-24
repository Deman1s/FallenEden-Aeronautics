package dev.simulated_team.simulated.util;

import dev.ryanhcode.sable.Sable;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2802;
import net.minecraft.class_4076;

public class SimLevelUtil {
   public static boolean isAreaActuallyLoaded(class_1937 level, class_2338 center, int range) {
      if (Sable.HELPER.getContaining(level, center) != null) {
         return true;
      } else if (!level.isAreaLoaded(center, range)) {
         return false;
      } else {
         if (level.field_9236) {
            int minY = center.method_10264() - range;
            int maxY = center.method_10264() + range;
            if (maxY < level.method_31607() || minY >= level.method_31600()) {
               return false;
            }

            int minX = center.method_10263() - range;
            int minZ = center.method_10260() - range;
            int maxX = center.method_10263() + range;
            int maxZ = center.method_10260() + range;
            int minChunkX = class_4076.method_18675(minX);
            int maxChunkX = class_4076.method_18675(maxX);
            int minChunkZ = class_4076.method_18675(minZ);
            int maxChunkZ = class_4076.method_18675(maxZ);
            class_2802 chunkSource = level.method_8398();

            for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
               for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
                  if (!chunkSource.method_12123(chunkX, chunkZ)) {
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }
}
