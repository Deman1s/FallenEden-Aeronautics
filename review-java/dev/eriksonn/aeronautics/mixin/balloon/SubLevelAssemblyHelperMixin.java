package dev.eriksonn.aeronautics.mixin.balloon;

import com.llamalad7.mixinextras.sugar.Local;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.Balloon;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.map.BalloonMap;
import dev.ryanhcode.sable.api.SubLevelAssemblyHelper;
import dev.ryanhcode.sable.api.SubLevelAssemblyHelper.AssemblyTransform;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.util.BoundedBitVolume3i;
import dev.simulated_team.simulated.util.SimDirectionUtil;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_3218;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({SubLevelAssemblyHelper.class})
public class SubLevelAssemblyHelperMixin {
   @Inject(
      method = {"needsBitSet(Lnet/minecraft/class_3218;Ldev/ryanhcode/sable/companion/math/BoundingBox3ic;Ljava/util/List;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void aeronautics$needsBitSet(class_3218 level, BoundingBox3ic bounds, List<class_1297> entities, CallbackInfoReturnable<Boolean> cir) {
      BalloonMap balloonMap = (BalloonMap)BalloonMap.MAP.get(level);

      for (Balloon balloon : balloonMap.getBalloons()) {
         if (balloon.getBounds().intersects(bounds)) {
            cir.setReturnValue(true);
            return;
         }
      }
   }

   @Inject(
      method = {"moveOtherStuff(Lnet/minecraft/class_3218;Ldev/ryanhcode/sable/api/SubLevelAssemblyHelper$AssemblyTransform;Ljava/lang/Iterable;Ldev/ryanhcode/sable/companion/math/BoundingBox3ic;)V"},
      at = {@At("TAIL")}
   )
   private static void aeronautics$assemble(
      class_3218 level, AssemblyTransform transform, Iterable<class_2338> blocks, BoundingBox3ic bounds, CallbackInfo ci, @Local BoundedBitVolume3i volume
   ) {
      BalloonMap balloonMap = (BalloonMap)BalloonMap.MAP.get(level);

      for (Balloon balloon : balloonMap.getBalloons()) {
         if (balloon.getBounds().intersects(bounds)) {
            boolean shouldMoveBalloon = false;

            for (class_2350 direction : SimDirectionUtil.VALUES) {
               class_2338 relativePos = balloon.getControllerPos().method_10093(direction);
               if (volume.getOccupied(relativePos.method_10263(), relativePos.method_10264(), relativePos.method_10260())) {
                  shouldMoveBalloon = true;
                  break;
               }
            }

            if (shouldMoveBalloon) {
               balloon.setAssembling(transform);
            }
         }
      }
   }
}
