package dev.simulated_team.simulated.data.recipe;

import dev.simulated_team.simulated.content.blocks.portable_engine.PortableEngineBlock;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimRecipeTypes;
import net.minecraft.class_1767;
import net.minecraft.class_1769;
import net.minecraft.class_1799;
import net.minecraft.class_1852;
import net.minecraft.class_1865;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_7710;
import net.minecraft.class_9694;
import net.minecraft.class_7225.class_7874;

public class PortableEngineDyeingRecipe extends class_1852 {
   public PortableEngineDyeingRecipe(class_7710 category) {
      super(category);
   }

   public boolean matches(class_9694 input, class_1937 level) {
      int engines = 0;
      int dyes = 0;

      for (int i = 0; i < input.method_59983(); i++) {
         class_1799 stack = input.method_59984(i);
         if (!stack.method_7960()) {
            if (class_2248.method_9503(stack.method_7909()) instanceof PortableEngineBlock) {
               engines++;
            } else {
               if (!(stack.method_7909() instanceof class_1769)) {
                  return false;
               }

               dyes++;
            }

            if (dyes > 1 || engines > 1) {
               return false;
            }
         }
      }

      return engines == 1 && dyes == 1;
   }

   public class_1799 assemble(class_9694 input, class_7874 registries) {
      class_1799 engine = class_1799.field_8037;
      class_1767 color = class_1767.field_7964;

      for (int i = 0; i < input.method_59983(); i++) {
         class_1799 stack = input.method_59984(i);
         if (!stack.method_7960()) {
            if (class_2248.method_9503(stack.method_7909()) instanceof PortableEngineBlock) {
               engine = stack;
            } else if (stack.method_7909() instanceof class_1769 dyeItem) {
               color = dyeItem.method_7802();
            }
         }
      }

      class_1799 dyedEngine = SimBlocks.PORTABLE_ENGINES.get(color).asStack();
      if (!engine.method_57380().method_57848()) {
         dyedEngine.method_57366(engine.method_57380());
      }

      return dyedEngine;
   }

   public boolean method_8113(int width, int height) {
      return width * height >= 2;
   }

   public class_1865<?> method_8119() {
      return SimRecipeTypes.PORTABLE_ENGINE_DYEING;
   }
}
