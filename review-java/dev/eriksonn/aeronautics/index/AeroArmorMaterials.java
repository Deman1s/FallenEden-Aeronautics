package dev.eriksonn.aeronautics.index;

import dev.eriksonn.aeronautics.Aeronautics;
import foundry.veil.platform.registry.RegistrationProvider;
import foundry.veil.platform.registry.RegistryObject;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.List;
import net.minecraft.class_1741;
import net.minecraft.class_1802;
import net.minecraft.class_1856;
import net.minecraft.class_1935;
import net.minecraft.class_3417;
import net.minecraft.class_7924;
import net.minecraft.class_1738.class_8051;
import net.minecraft.class_1741.class_9196;

public class AeroArmorMaterials {
   private static final RegistrationProvider<class_1741> REGISTRY = RegistrationProvider.get(class_7924.field_48977, "aeronautics");
   public static final RegistryObject<class_1741> AVIATORS_GOGGLES = REGISTRY.register(
      "aviators_goggles",
      () -> new class_1741(
         new Object2ObjectOpenHashMap<class_8051, Integer>() {
            {
               this.put(class_8051.field_41934, 1);
            }
         },
         15,
         class_3417.field_14581,
         () -> class_1856.method_8091(new class_1935[]{class_1802.field_8745}),
         List.of(new class_9196(Aeronautics.path("aviators_goggles"))),
         0.0F,
         0.0F
      )
   );

   public static void init() {
   }
}
