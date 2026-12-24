package dev.simulated_team.simulated.mixin.creative_tab_sections;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.simulated_team.simulated.registrate.simulated_tab.SimulatedCreativeTab;
import dev.simulated_team.simulated.service.SimTabService;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1761;
import net.minecraft.class_1799;
import net.minecraft.class_1761.class_8128;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({class_1761.class})
public class CreativeModeTabMixin {
   @Shadow
   private Collection<class_1799> field_40859;
   @Shadow
   private Set<class_1799> field_40860;

   @WrapMethod(
      method = {"method_47306(Lnet/minecraft/class_1761$class_8128;)V"}
   )
   private void simulated$buildContents(class_8128 parameters, Operation<Void> original) {
      class_1761 self = (class_1761)this;
      if (self == SimTabService.INSTANCE.getCreativeTab()) {
         List<class_1799> displayItems = new LinkedList<>();
         Set<class_1799> searchItems = new LinkedHashSet<>();
         SimulatedCreativeTab.processItems(displayItems::add, searchItems::add);
         this.field_40859 = displayItems;
         this.field_40860 = searchItems;
      } else {
         original.call(new Object[]{parameters});
      }
   }
}
