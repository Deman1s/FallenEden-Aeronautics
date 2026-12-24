package dev.eriksonn.aeronautics.index;

import dev.eriksonn.aeronautics.content.components.Converter;
import dev.eriksonn.aeronautics.content.components.Levitating;
import foundry.veil.platform.registry.RegistrationProvider;
import java.util.function.UnaryOperator;
import net.minecraft.class_7924;
import net.minecraft.class_9331;
import net.minecraft.class_9331.class_9332;

public class AeroDataComponents {
   private static final RegistrationProvider<class_9331<?>> REGISTRY = RegistrationProvider.get(class_7924.field_49659, "aeronautics");
   public static final class_9331<Levitating> LEVITATING = create("levitating", builder -> builder.method_57881(Levitating.CODEC));
   public static final class_9331<Converter> CONVERTER = create("converter", builder -> builder.method_57881(Converter.CODEC));

   private static <T> class_9331<T> create(String name, UnaryOperator<class_9332<T>> builder) {
      class_9331<T> type = builder.apply(class_9331.method_57873()).method_57880();
      REGISTRY.register(name, () -> type);
      return type;
   }

   public static void init() {
   }
}
