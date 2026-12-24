package falleneden.aero;

import com.simibubi.create.api.behaviour.display.DisplaySource;
import com.simibubi.create.api.behaviour.display.DisplayTarget;
import com.simibubi.create.api.contraption.ContraptionType;
import com.simibubi.create.api.registry.CreateBuiltInRegistries;
import com.simibubi.create.content.contraptions.Contraption;
import com.simibubi.create.content.kinetics.mechanicalArm.ArmInteractionPointType;
import java.util.function.Supplier;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2960;

public final class RegistryBridge {
   public static void assignBlock(Object var0, class_2248 var1) {
      if (var0 instanceof DisplaySource var2) {
         DisplaySource.BY_BLOCK.add(var1, var2);
      } else {
         if (!(var0 instanceof DisplayTarget var3)) {
            throw new IllegalArgumentException("Unknown display " + var0);
         }

         DisplayTarget.BY_BLOCK.register(var1, var3);
      }
   }

   public static Object register(class_2960 var0, Object var1) {
      if (var1 instanceof DisplaySource var2) {
         class_2378.method_10230(CreateBuiltInRegistries.DISPLAY_SOURCE, var0, var2);
      } else {
         if (!(var1 instanceof DisplayTarget var3)) {
            throw new IllegalArgumentException("Unknown display " + var1);
         }

         class_2378.method_10230(CreateBuiltInRegistries.DISPLAY_TARGET, var0, var3);
      }

      return var1;
   }

   public static void arm(ArmInteractionPointType var0, String var1) {
      class_2378.method_10230(CreateBuiltInRegistries.ARM_INTERACTION_POINT_TYPE, class_2960.method_60654(var1), var0);
   }

   public static ContraptionType contraption(String var0, Supplier<? extends Contraption> var1) {
      return (ContraptionType)class_2378.method_10230(CreateBuiltInRegistries.CONTRAPTION_TYPE, class_2960.method_60654(var0), new ContraptionType(var1));
   }
}
