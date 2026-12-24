package dev.simulated_team.simulated.mixin.extra_kinetics.goggle_tooltips;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({KineticBlockEntity.class})
public class KineticBlockEntityMixin {
   @Inject(
      remap = false,
      method = {"addToGoggleTooltip(Ljava/util/List;Z)Z"},
      at = {@At("RETURN")},
      cancellable = true
   )
   public void simulated$addExtraKineticsInfo(List<class_2561> tooltip, boolean isPlayerSneaking, CallbackInfoReturnable<Boolean> cir) {
      if (this instanceof ExtraKinetics ek) {
         KineticBlockEntity extraKinetics = ek.getExtraKinetics();
         if (extraKinetics instanceof ExtraKinetics.ExtraKineticsBlockEntity ekb) {
            ArrayList<class_2561> extraKineticsTooltips = new ArrayList<>();
            boolean applied = extraKinetics.addToGoggleTooltip(extraKineticsTooltips, isPlayerSneaking);
            if (applied) {
               if ((Boolean)cir.getReturnValue()) {
                  tooltip.add(class_2561.method_43473());
               }

               SimLang.translate("extra_kinetics.information", SimLang.builder().add(ekb.getKey()).style(class_124.field_1075))
                  .style(class_124.field_1068)
                  .forGoggles(tooltip);
               tooltip.addAll(extraKineticsTooltips);
               cir.setReturnValue(true);
            }
         }
      }
   }
}
