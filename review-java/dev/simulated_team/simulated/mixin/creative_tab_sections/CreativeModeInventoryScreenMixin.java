package dev.simulated_team.simulated.mixin.creative_tab_sections;

import com.llamalad7.mixinextras.sugar.Local;
import dev.simulated_team.simulated.client.sections.SimulatedSection;
import dev.simulated_team.simulated.index.SimResourceManagers;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import dev.simulated_team.simulated.registrate.simulated_tab.SimulatedCreativeTab;
import dev.simulated_team.simulated.service.SimTabService;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1761;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_481;
import net.minecraft.class_7923;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_481.class})
public class CreativeModeInventoryScreenMixin {
   @Shadow
   private static class_1761 field_2896;

   @Inject(
      method = {"method_25394(Lnet/minecraft/class_332;IIF)V"},
      at = {@At("TAIL")}
   )
   private void simulated$render(class_332 guiGraphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      if (field_2896 == SimTabService.INSTANCE.getCreativeTab()) {
         SimulatedCreativeTab.renderBanners((class_481)this, guiGraphics, mouseX, mouseY);
      }
   }

   @Inject(
      method = {"method_51454(Lnet/minecraft/class_1799;)Ljava/util/List;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_7706;method_47335()Ljava/util/List;"
      )}
   )
   private void simulated$getTooltipFromContainerItem(
      class_1799 stack, CallbackInfoReturnable<List<class_2561>> cir, @Local(ordinal = 1) List<class_2561> list1, @Local int i
   ) {
      class_2960 key = class_7923.field_41178.method_10221(stack.method_7909());
      class_2960 id = SimulatedRegistrate.ITEM_TO_SECTION.get(key);
      if (id != null) {
         SimulatedSection section = SimResourceManagers.SIMULATED_SECTION.get(id);
         if (section != null) {
            list1.add(i, section.title().text().method_27661().method_27692(class_124.field_1078));
         }
      }
   }
}
