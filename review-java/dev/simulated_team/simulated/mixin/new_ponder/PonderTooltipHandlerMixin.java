package dev.simulated_team.simulated.mixin.new_ponder;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.ponder.new_ponder_tooltip.NewPonderTooltipManager;
import dev.simulated_team.simulated.service.SimConfigService;
import net.createmod.catnip.lang.LangBuilder;
import net.createmod.ponder.foundation.PonderTooltipHandler;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_5250;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({PonderTooltipHandler.class})
public class PonderTooltipHandlerMixin {
   @WrapOperation(
      method = {"makeProgressBar(F)Lnet/minecraft/class_2561;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/createmod/catnip/lang/LangBuilder;component()Lnet/minecraft/class_5250;"
      )}
   )
   private static class_5250 simulated$addToTooltip(LangBuilder instance, Operation<class_5250> original) {
      class_5250 component = (class_5250)original.call(new Object[]{instance});
      class_1799 stack = PonderTooltipHandlerAccessor.getTrackingStack();
      if ((Boolean)SimConfigService.INSTANCE.client().itemConfig.showNewPonderTag.get()
         && stack != null
         && !NewPonderTooltipManager.hasWatchedAllScenes(stack.method_7909())) {
         component.method_27693(" ").method_10852(SimLang.translate("tooltip.new_ponder").style(class_124.field_1065).component());
      }

      return component;
   }
}
