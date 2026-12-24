package dev.simulated_team.simulated.mixin.end_sea;

import dev.ryanhcode.sable.sublevel.render.dispatcher.VanillaSubLevelRenderDispatcher;
import dev.simulated_team.simulated.content.end_sea.EndSeaPhysics;
import dev.simulated_team.simulated.content.end_sea.EndSeaPhysicsData;
import net.minecraft.class_284;
import net.minecraft.class_310;
import net.minecraft.class_5944;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({VanillaSubLevelRenderDispatcher.class})
public class VanillaSubLevelRenderDispatcherMixin {
   @Inject(
      method = {"setupDynamicEffects(Lnet/minecraft/class_5944;ZZ)V"},
      at = {@At("TAIL")}
   )
   private static void setupDynamicEffects(class_5944 shader, boolean onSubLevel, boolean upload, CallbackInfo ci) {
      class_284 cameraY = shader.method_34582("EndSeaCameraY");
      if (cameraY != null) {
         class_310 minecraft = class_310.method_1551();
         EndSeaPhysics physics = EndSeaPhysicsData.of(minecraft.field_1687);
         if (onSubLevel && physics != null) {
            float y = (float)(minecraft.field_1773.method_19418().method_19326().field_1351 - physics.startY());
            cameraY.method_1251(y);
            if (upload) {
               cameraY.method_1300();
            }
         } else {
            cameraY.method_1251(0.0F);
            if (upload) {
               cameraY.method_1300();
            }
         }
      }
   }
}
