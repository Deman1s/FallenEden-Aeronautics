package dev.simulated_team.simulated.index;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.data.recipe.PortableEngineDyeingRecipe;
import net.minecraft.class_1865;
import net.minecraft.class_1866;
import net.minecraft.class_2378;
import net.minecraft.class_7923;

public final class SimRecipeTypes {
   public static final class_1865<PortableEngineDyeingRecipe> PORTABLE_ENGINE_DYEING = new class_1866(PortableEngineDyeingRecipe::new);

   private SimRecipeTypes() {
   }

   public static void register() {
      class_2378.method_10230(class_7923.field_41189, Simulated.path("portable_engine_dyeing"), PORTABLE_ENGINE_DYEING);
   }
}
