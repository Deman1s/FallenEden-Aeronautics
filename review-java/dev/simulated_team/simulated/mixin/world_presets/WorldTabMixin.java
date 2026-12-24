package dev.simulated_team.simulated.mixin.world_presets;

import dev.simulated_team.simulated.content.worldgen.SimulatedWorldPreset;
import dev.simulated_team.simulated.index.SimWorldPresets;
import net.minecraft.class_525;
import net.minecraft.class_5321;
import net.minecraft.class_5676;
import net.minecraft.class_6880;
import net.minecraft.class_7145;
import net.minecraft.class_7919;
import net.minecraft.class_8100;
import net.minecraft.class_7845.class_7939;
import net.minecraft.class_8100.class_8101;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(
   targets = {"net/minecraft/class_525$class_8095"}
)
public class WorldTabMixin {
   @Inject(
      method = {"<init>(Lnet/minecraft/class_525;)V"},
      at = {@At("TAIL")},
      remap = false,
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   private void simulated$init(class_525 createWorldScreen, CallbackInfo ci, class_7939 rowHelper, class_5676<class_8100> cycleButton) {
      createWorldScreen.method_48657().method_48712(worldCreationUiState -> {
         class_8101 worldType = worldCreationUiState.method_48730();
         class_6880<class_7145> preset = worldType.comp_1238();
         if (preset != null && preset.method_40230().isPresent()) {
            class_5321<class_7145> key = (class_5321<class_7145>)preset.method_40230().get();
            SimulatedWorldPreset simPreset = SimWorldPresets.PRESETS.get(key.method_29177());
            if (simPreset != null && simPreset.description() != null) {
               cycleButton.method_47400(class_7919.method_47407(simPreset.description()));
            }
         }
      });
   }
}
