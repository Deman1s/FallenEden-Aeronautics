package dev.ryanhcode.offroad.index;

import dev.ryanhcode.offroad.content.components.TireLike;
import foundry.veil.platform.registry.RegistrationProvider;
import java.util.function.UnaryOperator;
import net.minecraft.class_7924;
import net.minecraft.class_9331;
import net.minecraft.class_9331.class_9332;

public class OffroadDataComponents {
   private static final RegistrationProvider<class_9331<?>> REGISTRY = RegistrationProvider.get(class_7924.field_49659, "offroad");
   public static final class_9331<TireLike> TIRE = create("tire", builder -> builder.method_57881(TireLike.CODEC));

   private static <T> class_9331<T> create(String name, UnaryOperator<class_9332<T>> builder) {
      class_9331<T> type = builder.apply(class_9331.method_57873()).method_57880();
      REGISTRY.register(name, () -> type);
      return type;
   }

   public static void init() {
   }
}
