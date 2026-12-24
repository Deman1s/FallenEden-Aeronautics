package dev.simulated_team.simulated.mixin.creative_tab_sections;

import dev.simulated_team.simulated.mixin.accessor.CreativeModeInventoryScreenSelectedTabAccessor;
import dev.simulated_team.simulated.registrate.simulated_tab.SimulatedCreativeTab;
import dev.simulated_team.simulated.service.SimTabService;
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_481.class_483;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_483.class})
public abstract class ItemPickerMenuMixin {
   @Shadow
   public class_2371<class_1799> field_2897;

   @Shadow
   protected abstract int method_47425(float var1);

   @Inject(
      method = {"method_2473(F)V"},
      at = {@At("HEAD")}
   )
   private void simulated$scrollTo(float f, CallbackInfo ci) {
      if (SimTabService.INSTANCE.getCreativeTab() == CreativeModeInventoryScreenSelectedTabAccessor.simulated$getSelectedTab()) {
         SimulatedCreativeTab.padMenuItems(this.field_2897);
      }

      SimulatedCreativeTab.CURRENT_ROW = this.method_47425(f);
   }
}
