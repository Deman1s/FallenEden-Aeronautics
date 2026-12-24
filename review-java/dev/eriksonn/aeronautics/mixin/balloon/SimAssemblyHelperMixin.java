package dev.eriksonn.aeronautics.mixin.balloon;

import com.llamalad7.mixinextras.sugar.Local;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.Balloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.map.BalloonMap;
import dev.ryanhcode.sable.api.SubLevelAssemblyHelper.AssemblyTransform;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.util.SimAssemblyHelper;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2470;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({SimAssemblyHelper.class})
public class SimAssemblyHelperMixin {
   @Inject(
      method = {"disassembleSubLevel(Lnet/minecraft/class_1937;Ldev/ryanhcode/sable/sublevel/SubLevel;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;Lnet/minecraft/class_2470;Z)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ldev/ryanhcode/sable/sublevel/SubLevel;getPlot()Ldev/ryanhcode/sable/sublevel/plot/LevelPlot;",
         ordinal = 1
      )}
   )
   private static void aeronautics$needsBitSet(
      class_1937 level,
      SubLevel toDisassemble,
      class_2338 subLevelAnchor,
      class_2338 disassemblyGoal,
      class_2470 rotation,
      boolean playSound,
      CallbackInfo ci,
      @Local AssemblyTransform transform
   ) {
      BalloonMap balloonMap = (BalloonMap)BalloonMap.MAP.get(level);

      for (Balloon balloon : balloonMap.getBalloons()) {
         class_2338 controllerPos = balloon.getControllerPos();
         if (toDisassemble.getPlot().contains(controllerPos.method_10263(), controllerPos.method_10260())) {
            balloon.setAssembling(transform);
            return;
         }
      }
   }
}
