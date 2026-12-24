package dev.simulated_team.simulated.index;

import com.mojang.serialization.Codec;
import dev.simulated_team.simulated.content.blocks.nav_table.navigation_target.NavigationTarget;
import foundry.veil.platform.registry.RegistrationProvider;
import java.util.UUID;
import java.util.function.UnaryOperator;
import net.minecraft.class_2338;
import net.minecraft.class_2960;
import net.minecraft.class_4208;
import net.minecraft.class_4844;
import net.minecraft.class_7924;
import net.minecraft.class_9135;
import net.minecraft.class_9331;
import net.minecraft.class_9331.class_9332;

public class SimDataComponents {
   private static final RegistrationProvider<class_9331<?>> REGISTRY = RegistrationProvider.get(class_7924.field_49659, "simulated");
   public static final class_9331<class_2338> ROPE_FIRST_CONNECTION = register(
      "rope_first_connection", builder -> builder.method_57881(class_2338.field_25064).method_57882(class_2338.field_48404)
   );
   public static final class_9331<UUID> LODESTONE_COMPASS_SUBLEVEL_TRACKER = register(
      "lodestone_compass_tracker", uuidBuilder -> uuidBuilder.method_57881(class_4844.field_25122)
   );
   public static final class_9331<UUID> COMPASS_PLACER_UUID = register("compass_placer", builder -> builder.method_57881(class_4844.field_41525));
   public static final class_9331<class_4208> LAST_PLAYER_DEATH_LOCATION = register(
      "last_player_death_location", builder -> builder.method_57881(class_4208.field_25066)
   );
   public static final class_9331<NavigationTarget> TARGET = register(
      "target",
      builder -> builder.method_57881(SimRegistries.NAVIGATION_TARGET.method_39673())
         .method_57882(class_2960.field_48267.method_56432(SimRegistries.NAVIGATION_TARGET::method_10223, SimRegistries.NAVIGATION_TARGET::method_10221))
   );
   public static final class_9331<Float> BOUNCINESS = register("bounciness", builder -> builder.method_57881(Codec.FLOAT).method_57882(class_9135.field_48552));

   private static <T> class_9331<T> register(String name, UnaryOperator<class_9332<T>> builder) {
      class_9331<T> type = builder.apply(class_9331.method_57873()).method_57880();
      REGISTRY.register(name, () -> type);
      return type;
   }

   public static void register() {
   }
}
