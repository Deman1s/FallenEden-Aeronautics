package dev.eriksonn.aeronautics.content.blocks.levitite;

import dev.eriksonn.aeronautics.api.levitite_blend_crystallization.CrystalPropagationContext;
import dev.eriksonn.aeronautics.api.levitite_blend_crystallization.LevititeBlendHelper;
import dev.eriksonn.aeronautics.index.AeroAdvancements;
import dev.eriksonn.aeronautics.index.AeroBlocks;
import dev.eriksonn.aeronautics.index.AeroLevititeBlendPropagationContexts;
import dev.eriksonn.aeronautics.index.AeroSoundEvents;
import dev.eriksonn.aeronautics.index.AeroTags;
import java.util.Arrays;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2398;
import net.minecraft.class_2680;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3610;
import net.minecraft.class_6862;

public class LevititeCrystalPropagationContext implements CrystalPropagationContext {
   @Override
   public void onCrystallizationInitialize(class_1937 level, class_2338 pos, boolean isDormant) {
      level.method_8396(null, pos, class_3417.field_15102, class_3419.field_15245, 0.2F, 1.5F);
      if (!isDormant) {
         LevititeBlendHelper.spawnParticles(level, pos, class_2398.field_11240, 20);
      }

      LevititeBlendHelper.spawnParticles(level, pos, class_2398.field_11251, 15);
   }

   @Override
   public void onCrystallize(class_1937 level, class_2338 pos) {
      this.onDefaultCrystallize(level, pos);
      if (!level.field_9236) {
         AeroSoundEvents.LEVITITE_BLEND_CRYSTALLIZE.play(level, null, pos, 1.0F, 1.0F);
         LevititeBlendHelper.spawnParticles(level, pos, class_2398.field_11240, 30);
         AeroAdvancements.UNIDENTIFIED_FLOATING_OBJECT.awardToNearby(pos, level);
      }
   }

   @Override
   public void onCrystallizationFail(class_1937 level, class_2338 pos, int attempts, boolean isDormant) {
      LevititeBlendHelper.spawnParticles(level, pos, class_2398.field_11251, 15);
   }

   @Override
   public class_2680 getCrystalBlockState(class_1937 level, class_2338 pos) {
      return AeroBlocks.LEVITITE.getDefaultState();
   }

   @Override
   public boolean canSpreadTo(class_3610 state) {
      return state.method_39360(LevititeBlendHelper.getFluid());
   }

   public static int[] getWeights(class_1937 level, class_2338 pos) {
      int[] weights = new int[2];

      for (class_2350 dir : class_2350.values()) {
         if (level.method_8320(pos.method_10093(dir)).method_26164(AeroTags.BlockTags.LEVITITE_ADJACENT_CATALYZER)) {
            weights[0]++;
         }

         if (level.method_8320(pos.method_10093(dir)).method_26164(AeroTags.BlockTags.LEVITITE_ADJACENT_SOUL_CATALYZER)) {
            weights[1]++;
         }
      }

      return weights;
   }

   public static CrystalPropagationContext getRandomContext(CrystalPropagationContext self, class_1937 level, class_2338 pos) {
      int[] weights = getWeights(level, pos);
      int sum = Arrays.stream(weights).sum();
      if (sum == 0) {
         return self;
      } else {
         return weights[0] > 0 && (weights[1] == 0 || level.method_8409().method_43048(sum) < weights[0])
            ? (CrystalPropagationContext)AeroLevititeBlendPropagationContexts.STANDARD_CONTEXT.get()
            : (CrystalPropagationContext)AeroLevititeBlendPropagationContexts.SOUL_CONTEXT.get();
      }
   }

   @Override
   public CrystalPropagationContext getContextForSpread(class_1937 level, class_2338 pos) {
      return getRandomContext(this, level, pos);
   }

   @Override
   public class_6862<class_2248> getCatalyzerTag() {
      return AeroTags.BlockTags.LEVITITE_CATALYZER;
   }
}
