package dev.simulated_team.simulated.fabric;

import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents.ModifyContext;
import net.minecraft.class_1935;
import net.minecraft.class_9326;
import net.minecraft.class_9331;
import net.minecraft.class_9323.class_9324;
import net.minecraft.class_9326.class_9327;

final class FabricDefaultComponents {
   private FabricDefaultComponents() {
   }

   static BiConsumer<class_1935, Consumer<class_9327>> adapter(ModifyContext context) {
      return (itemLike, patchConsumer) -> context.modify(itemLike.method_8389(), builder -> {
         class_9327 patchBuilder = class_9326.method_57841();
         patchConsumer.accept(patchBuilder);

         for (Entry<class_9331<?>, Optional<?>> entry : patchBuilder.method_57852().method_57846()) {
            apply(builder, entry.getKey(), entry.getValue());
         }
      });
   }

   private static <T> void apply(class_9324 builder, class_9331<T> type, Optional<?> value) {
      builder.method_57840(type, value.orElse(null));
   }
}
