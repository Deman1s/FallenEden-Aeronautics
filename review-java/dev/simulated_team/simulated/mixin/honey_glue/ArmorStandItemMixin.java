package dev.simulated_team.simulated.mixin.honey_glue;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.simulated_team.simulated.index.SimTags;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1742;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_1742.class})
public class ArmorStandItemMixin {
   @WrapOperation(
      method = {"method_7884(Lnet/minecraft/class_1838;)Lnet/minecraft/class_1269;"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;isEmpty()Z"
      )}
   )
   private boolean ignoreGlues(List<class_1297> instance, Operation<Boolean> original) {
      return instance.stream().filter(e -> !e.method_5864().method_20210(SimTags.Misc.ARMOR_STAND_IGNORE)).toList().isEmpty();
   }
}
