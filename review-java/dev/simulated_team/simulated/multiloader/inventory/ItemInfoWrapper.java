package dev.simulated_team.simulated.multiloader.inventory;

import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_9326;
import net.minecraft.class_9331;
import net.minecraft.class_9326.class_9327;
import org.jetbrains.annotations.NotNull;

public record ItemInfoWrapper(class_1792 type, class_9326 patchMap) {
   public static ItemInfoWrapper generateFromStack(class_1799 stack) {
      return new ItemInfoWrapper(stack.method_7909(), stack.method_57380());
   }

   @NotNull
   public static class_1799 generateFromInfo(ItemInfoWrapper info) {
      class_1799 newStack = info.type().method_7854();
      class_9327 builder = class_9326.method_57841();

      for (Entry<class_9331<?>, Optional<?>> set : info.patchMap().method_57846()) {
         setDataComponent(set.getKey(), set.getValue(), builder);
      }

      newStack.method_57366(builder.method_57852());
      return newStack;
   }

   private static <T> void setDataComponent(class_9331<?> type, Optional<?> set, class_9327 builder) {
      if (set.isEmpty()) {
         builder.method_57853(type);
      } else {
         builder.method_57854(type, set.get());
      }
   }
}
