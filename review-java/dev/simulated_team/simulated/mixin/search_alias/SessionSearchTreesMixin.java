package dev.simulated_team.simulated.mixin.search_alias;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.simulated_team.simulated.client.SearchAlias;
import java.util.List;
import net.minecraft.class_1124;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_2561;
import net.minecraft.class_1792.class_9635;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_1124.class})
public class SessionSearchTreesMixin {
   @WrapOperation(
      method = {"*"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1799;method_7950(Lnet/minecraft/class_1792$class_9635;Lnet/minecraft/class_1657;Lnet/minecraft/class_1836;)Ljava/util/List;"
      )}
   )
   private static List<class_2561> simulated$getTooltipLines(
      class_1799 instance, class_9635 i, class_1657 list, class_1836 mutablecomponent, Operation<List<class_2561>> original
   ) {
      List<class_2561> tooltipLines = (List<class_2561>)original.call(new Object[]{instance, i, list, mutablecomponent});
      tooltipLines.addAll(SearchAlias.getAliases(instance).stream().map(class_2561::method_43470).toList());
      return tooltipLines;
   }
}
