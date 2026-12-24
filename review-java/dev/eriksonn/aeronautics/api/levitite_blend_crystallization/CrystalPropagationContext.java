package dev.eriksonn.aeronautics.api.levitite_blend_crystallization;

import com.simibubi.create.foundation.utility.BlockHelper;
import dev.eriksonn.aeronautics.config.AeroConfig;
import dev.eriksonn.aeronautics.index.AeroTags;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_3610;
import net.minecraft.class_6862;

public interface CrystalPropagationContext {
   void onCrystallizationInitialize(class_1937 var1, class_2338 var2, boolean var3);

   void onCrystallize(class_1937 var1, class_2338 var2);

   default void onDefaultCrystallize(class_1937 level, class_2338 pos) {
      if (!level.field_9236) {
         level.method_8501(pos, this.getCrystalBlockState(level, pos));
         if ((Boolean)AeroConfig.server().blocks.breakBlocksOnCrystallize.get()) {
            for (class_2350 dir : class_2350.values()) {
               if (level.method_8320(pos.method_10093(dir)).method_26164(AeroTags.BlockTags.LEVITITE_BREAKABLE)) {
                  boolean shouldBreak = true;

                  for (class_2350 dir2 : class_2350.values()) {
                     if (level.method_8316(pos.method_10093(dir).method_10093(dir2)).method_39360(LevititeBlendHelper.getFluid())) {
                        shouldBreak = false;
                        break;
                     }
                  }

                  if (shouldBreak) {
                     BlockHelper.destroyBlock(level, pos.method_10093(dir), 1.0F);
                  }
               }
            }
         }
      }
   }

   void onCrystallizationFail(class_1937 var1, class_2338 var2, int var3, boolean var4);

   class_2680 getCrystalBlockState(class_1937 var1, class_2338 var2);

   default int getNewAge(class_1937 level, int attempts, boolean isDormant) {
      return level.field_9229.method_43051(10, 40);
   }

   default boolean shouldCrystallize(class_1937 level, int attempts, boolean isDormant) {
      float maxAttempts = isDormant ? 10.0F : 5.0F;
      return level.field_9229.method_43057() < attempts / maxAttempts;
   }

   boolean canSpreadTo(class_3610 var1);

   CrystalPropagationContext getContextForSpread(class_1937 var1, class_2338 var2);

   class_6862<class_2248> getCatalyzerTag();
}
