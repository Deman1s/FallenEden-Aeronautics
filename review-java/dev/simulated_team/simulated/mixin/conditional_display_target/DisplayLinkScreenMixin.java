package dev.simulated_team.simulated.mixin.conditional_display_target;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.api.behaviour.display.DisplayTarget;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkBlockEntity;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkScreen;
import com.simibubi.create.foundation.gui.widget.Label;
import dev.simulated_team.simulated.api.ConditionalDisplayTarget;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({DisplayLinkScreen.class})
public class DisplayLinkScreenMixin {
   @Shadow(
      remap = false
   )
   private DisplayLinkBlockEntity blockEntity;
   @Shadow(
      remap = false
   )
   private Label targetLineLabel;

   @WrapOperation(
      method = {"initGathererOptions()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/simibubi/create/api/behaviour/display/DisplayTarget;getLineOptionText(I)Lnet/minecraft/class_2561;",
         remap = true
      )},
      remap = false
   )
   private class_2561 simulated$displayConditionalError(
      DisplayTarget instance, int line, Operation<class_2561> original, @Local(name = {"level"}) class_638 level
   ) {
      DisplayLinkContext context = new DisplayLinkContext(level, this.blockEntity);
      if (instance instanceof ConditionalDisplayTarget cdt && !cdt.allowsWriting(context)) {
         this.targetLineLabel.colored(class_124.field_1080.method_532());
         return cdt.getErrorMessage(context);
      } else {
         return (class_2561)original.call(new Object[]{instance, line});
      }
   }
}
