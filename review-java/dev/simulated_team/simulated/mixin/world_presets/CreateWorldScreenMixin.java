package dev.simulated_team.simulated.mixin.world_presets;

import com.llamalad7.mixinextras.sugar.Local;
import dev.simulated_team.simulated.content.worldgen.SimulatedWorldPreset;
import dev.simulated_team.simulated.index.SimWorldPresets;
import dev.simulated_team.simulated.mixin_interface.PrimaryLevelDataExtension;
import java.util.Optional;
import net.minecraft.class_1928;
import net.minecraft.class_2960;
import net.minecraft.class_5219;
import net.minecraft.class_525;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_7145;
import net.minecraft.class_8100;
import net.minecraft.class_2881.class_8576;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_525.class})
public abstract class CreateWorldScreenMixin {
   @Shadow
   @Final
   class_8100 field_42172;

   @Inject(
      method = {"method_41847(Lnet/minecraft/class_31$class_7729;Lnet/minecraft/class_7780;Lcom/mojang/serialization/Lifecycle;)V"},
      at = {@At("HEAD")}
   )
   private void simulated$createNewWorld(CallbackInfo ci) {
      class_6880<class_7145> holder = this.field_42172.method_48730().comp_1238();
      if (holder != null) {
         Optional<class_5321<class_7145>> key = holder.method_40230();
         if (!key.isEmpty()) {
            class_2960 location = key.get().method_29177();
            SimulatedWorldPreset simPreset = SimWorldPresets.PRESETS.get(location);
            if (simPreset != null) {
               class_1928 gameRules = this.field_42172.method_48734();
               simPreset.modifyGameRules(gameRules);
            }
         }
      }
   }

   @Inject(
      method = {"method_41847(Lnet/minecraft/class_31$class_7729;Lnet/minecraft/class_7780;Lcom/mojang/serialization/Lifecycle;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_41735()Lnet/minecraft/class_7196;",
         shift = Shift.BEFORE
      )}
   )
   private void simulated$createNewWorld2(CallbackInfo ci, @Local class_5219 worldData) {
      class_6880<class_7145> holder = this.field_42172.method_48730().comp_1238();
      if (holder != null) {
         Optional<class_5321<class_7145>> key = holder.method_40230();
         if (!key.isEmpty()) {
            ((PrimaryLevelDataExtension)worldData).setPreset(key.get().method_29177());
            if (holder.method_40226(SimWorldPresets.END_SEA.id())) {
               ((PrimaryLevelDataExtension)worldData)
                  .setEndDragonFight(new class_8576(false, true, true, false, Optional.empty(), Optional.empty(), Optional.empty()));
            }
         }
      }
   }
}
