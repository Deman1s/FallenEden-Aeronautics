package dev.simulated_team.simulated.mixin.extra_kinetics;

import com.simibubi.create.content.kinetics.KineticNetwork;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraBlockPos;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({KineticNetwork.class})
public class KineticNetworkMixin {
   @Redirect(
      method = {"calculateCapacity()F"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1937;method_8321(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;"
      )}
   )
   public class_2586 simulated$extraKineticsCapacity(class_1937 instance, class_2338 blockPos) {
      class_2586 be = instance.method_8321(blockPos);
      return (class_2586)(be instanceof ExtraKinetics ek && blockPos instanceof ExtraBlockPos ? ek.getExtraKinetics() : be);
   }

   @Redirect(
      method = {"calculateStress()F"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1937;method_8321(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;"
      )}
   )
   public class_2586 simulated$extraKineticsStress(class_1937 instance, class_2338 blockPos) {
      class_2586 be = instance.method_8321(blockPos);
      return (class_2586)(be instanceof ExtraKinetics ek && blockPos instanceof ExtraBlockPos ? ek.getExtraKinetics() : be);
   }
}
