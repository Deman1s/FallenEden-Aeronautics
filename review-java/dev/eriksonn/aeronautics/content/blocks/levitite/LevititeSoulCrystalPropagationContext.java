package dev.eriksonn.aeronautics.content.blocks.levitite;

import dev.eriksonn.aeronautics.api.levitite_blend_crystallization.CrystalPropagationContext;
import dev.eriksonn.aeronautics.api.levitite_blend_crystallization.LevititeBlendHelper;
import dev.eriksonn.aeronautics.index.AeroAdvancements;
import dev.eriksonn.aeronautics.index.AeroBlocks;
import dev.eriksonn.aeronautics.index.AeroSoundEvents;
import dev.eriksonn.aeronautics.index.AeroTags;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_2680;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3610;
import net.minecraft.class_6862;

public class LevititeSoulCrystalPropagationContext implements CrystalPropagationContext {
   @Override
   public void onCrystallizationInitialize(class_1937 level, class_2338 pos, boolean isDormant) {
      level.method_8396(null, pos, class_3417.field_15102, class_3419.field_15245, 0.2F, 1.5F);
      if (!isDormant) {
         LevititeBlendHelper.spawnParticles(level, pos, class_2398.field_22246, 20);
      }

      LevititeBlendHelper.spawnParticles(level, pos, class_2398.field_11251, 15);
   }

   @Override
   public void onCrystallize(class_1937 level, class_2338 pos) {
      this.onDefaultCrystallize(level, pos);
      if (!level.field_9236) {
         AeroSoundEvents.LEVITITE_BLEND_CRYSTALLIZE.play(level, null, pos, 1.0F, 1.0F);
         LevititeBlendHelper.spawnParticles(level, pos, class_2398.field_22246, 30);
         AeroAdvancements.NOW_AVAILABLE_IN_PINK.awardToNearby(pos, level);
      }
   }

   @Override
   public void onCrystallizationFail(class_1937 level, class_2338 pos, int attempts, boolean isDormant) {
      LevititeBlendHelper.spawnParticles(level, pos, class_2398.field_11251, 15);
   }

   @Override
   public class_2680 getCrystalBlockState(class_1937 level, class_2338 pos) {
      return AeroBlocks.PEARLESCENT_LEVITITE.getDefaultState();
   }

   @Override
   public boolean canSpreadTo(class_3610 state) {
      return state.method_39360(LevititeBlendHelper.getFluid());
   }

   @Override
   public CrystalPropagationContext getContextForSpread(class_1937 level, class_2338 pos) {
      return LevititeCrystalPropagationContext.getRandomContext(this, level, pos);
   }

   @Override
   public class_6862<class_2248> getCatalyzerTag() {
      return AeroTags.BlockTags.LEVITITE_SOUL_CATALYZER;
   }
}
