package falleneden.aero.compat.mixin.client;

import net.minecraft.class_2960;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(
   targets = {"com.simibubi.create.foundation.model.loader.CreateModelLoaders"},
   remap = false
)
public abstract class CreateModelLoadersMixin {
   @Overwrite(
      remap = false
   )
   private static boolean lambda$scan$1(class_2960 var0) {
      String var1 = var0.method_12836();
      return !"create".equals(var1) && !"aeronautics".equals(var1) && !"simulated".equals(var1) && !"offroad".equals(var1)
         ? false
         : var0.method_12832().endsWith(".json");
   }
}
