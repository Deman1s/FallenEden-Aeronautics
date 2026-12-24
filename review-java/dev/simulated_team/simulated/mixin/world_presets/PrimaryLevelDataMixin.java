package dev.simulated_team.simulated.mixin.world_presets;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.Lifecycle;
import dev.simulated_team.simulated.mixin_interface.PrimaryLevelDataExtension;
import net.minecraft.class_1940;
import net.minecraft.class_2487;
import net.minecraft.class_2960;
import net.minecraft.class_31;
import net.minecraft.class_5285;
import net.minecraft.class_5317;
import net.minecraft.class_5455;
import net.minecraft.class_2881.class_8576;
import net.minecraft.class_31.class_7729;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_31.class})
public class PrimaryLevelDataMixin implements PrimaryLevelDataExtension {
   @Unique
   private static final String simulated$WORLD_PRESET_KEY = "simulated:world_preset";
   @Shadow
   private class_8576 field_25031;
   private class_2960 simulated$worldPresetKey = class_5317.field_25050.method_29177();

   @Inject(
      method = {"method_29029(Lcom/mojang/serialization/Dynamic;Lnet/minecraft/class_1940;Lnet/minecraft/class_31$class_7729;Lnet/minecraft/class_5285;Lcom/mojang/serialization/Lifecycle;)Lnet/minecraft/class_31;"},
      at = {@At("RETURN")}
   )
   private static <T> void simulated$parse(
      Dynamic<T> dynamic,
      class_1940 levelSettings,
      class_7729 specialWorldProperty,
      class_5285 worldOptions,
      Lifecycle lifecycle,
      CallbackInfoReturnable<class_31> cir
   ) {
      DataResult<String> string = dynamic.get("simulated:world_preset").asString();
      if (string.isSuccess()) {
         ((PrimaryLevelDataExtension)cir.getReturnValue()).setPreset(class_2960.method_60654((String)string.getOrThrow()));
      }
   }

   @Inject(
      method = {"method_158(Lnet/minecraft/class_5455;Lnet/minecraft/class_2487;Lnet/minecraft/class_2487;)V"},
      at = {@At("TAIL")}
   )
   private void simulated$setTagData(class_5455 registryAccess, class_2487 compoundTag, class_2487 compoundTag2, CallbackInfo ci) {
      compoundTag.method_10582("simulated:world_preset", this.getPreset().toString());
   }

   @Override
   public class_2960 getPreset() {
      return this.simulated$worldPresetKey;
   }

   @Override
   public void setPreset(class_2960 resourceLocation) {
      this.simulated$worldPresetKey = resourceLocation;
   }

   @Override
   public void setEndDragonFight(class_8576 endDragonFight) {
      this.field_25031 = endDragonFight;
   }
}
