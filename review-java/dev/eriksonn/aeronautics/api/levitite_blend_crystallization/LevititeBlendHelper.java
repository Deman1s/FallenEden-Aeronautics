package dev.eriksonn.aeronautics.api.levitite_blend_crystallization;

import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import com.simibubi.create.content.processing.burner.LitBlazeBurnerBlock;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlock.HeatLevel;
import com.simibubi.create.content.processing.burner.LitBlazeBurnerBlock.FlameType;
import dev.eriksonn.aeronautics.index.AeroLevititeBlendPropagationContexts;
import dev.eriksonn.aeronautics.index.AeroRegistries;
import dev.eriksonn.aeronautics.service.AeroLevititeService;
import foundry.veil.platform.registry.RegistryObject;
import java.util.Optional;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2394;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3218;
import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_5819;

public class LevititeBlendHelper {
   public static class_3611 getFluid() {
      return AeroLevititeService.INSTANCE.getFluid();
   }

   public static class_2680 crystallizeLevititeBlend(class_1937 level, class_2338 pos, CrystalPropagationContext context) {
      context.onCrystallize(level, pos);
      if (!level.field_9236) {
         updateSurroundingLevititeBlend(level, pos, context);
      }

      return context.getCrystalBlockState(level, pos);
   }

   public static void updateSurroundingLevititeBlend(class_1937 pLevel, class_2338 pPos, CrystalPropagationContext context) {
      for (class_2350 direction : class_2350.values()) {
         class_2338 newPos = pPos.method_10093(direction);
         class_3610 state = pLevel.method_8316(newPos);
         if (state.method_15772() instanceof LevititeBlendDummyInterface && context.canSpreadTo(state)) {
            addLevititeBlendTicker(pLevel, newPos, false, false, context.getContextForSpread(pLevel, newPos));
         }
      }
   }

   public static void checkSurroundingSources(class_1937 level, class_2338 pos, class_3610 state) {
      if (state.method_15772() instanceof LevititeBlendDummyInterface && state.method_15771()) {
         for (class_2350 direction : class_2350.values()) {
            class_2338 blockpos = pos.method_10093(direction);
            CrystalPropagationContext context = getContextFromBlock(level, blockpos);
            if (context != null) {
               addLevititeBlendTicker(level, pos, true, true, context);
               break;
            }
         }
      }
   }

   public static void spawnParticles(class_1937 pLevel, class_2338 pPos, class_2394 type, int count) {
      if (!pLevel.field_9236) {
         double d0 = 0.5625;
         class_5819 random = pLevel.field_9229;
         class_3218 serverLevel = (class_3218)pLevel;
         serverLevel.method_14199(type, pPos.method_10263() + 0.5, pPos.method_10264() + 0.5, pPos.method_10260() + 0.5, count, 0.3, 0.3, 0.3, 0.0);
      }
   }

   public static void addLevititeBlendTicker(class_1937 level, class_2338 pPos, boolean requiresCatalyst, boolean isDormant, CrystalPropagationContext context) {
      if (!level.field_9236) {
         LevititeCrystallizerManager.addTicker(level, pPos, context.getNewAge(level, 0, isDormant), requiresCatalyst, isDormant, context);
      }
   }

   public static CrystalPropagationContext getContextFromBlock(class_1937 pLevel, class_2338 pPos) {
      class_2680 state = pLevel.method_8320(pPos);
      CrystalPropagationContext standardContext = (CrystalPropagationContext)AeroLevititeBlendPropagationContexts.STANDARD_CONTEXT.get();
      CrystalPropagationContext soulContext = (CrystalPropagationContext)AeroLevititeBlendPropagationContexts.SOUL_CONTEXT.get();
      if (state.method_26204() instanceof BlazeBurnerBlock && ((HeatLevel)state.method_11654(BlazeBurnerBlock.HEAT_LEVEL)).isAtLeast(HeatLevel.SMOULDERING)) {
         return standardContext;
      } else if (state.method_26204() instanceof LitBlazeBurnerBlock) {
         return state.method_11654(LitBlazeBurnerBlock.FLAME_TYPE) == FlameType.REGULAR ? standardContext : soulContext;
      } else {
         Optional<Boolean> litState = state.method_28500(class_2741.field_12548);
         if (litState.isPresent() && !litState.get()) {
            return null;
         } else {
            for (RegistryObject<CrystalPropagationContext> entry : AeroRegistries.LEVITITE_CRYSTAL_PROPAGATION_CONTEXT.getEntries()) {
               CrystalPropagationContext context = (CrystalPropagationContext)entry.get();
               if (state.method_26164(context.getCatalyzerTag())) {
                  return context;
               }
            }

            return null;
         }
      }
   }
}
