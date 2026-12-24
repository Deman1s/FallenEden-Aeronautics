package dev.eriksonn.aeronautics.mixin.custom_situational_music;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.eriksonn.aeronautics.api.CustomSituationalMusic;
import javax.annotation.Nullable;
import net.minecraft.class_310;
import net.minecraft.class_5195;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_310.class})
public class MinecraftMixin {
   @Shadow
   @Nullable
   public class_746 field_1724;
   @Shadow
   @Nullable
   public class_638 field_1687;

   @WrapOperation(
      method = {"method_1544()Lnet/minecraft/class_5195;"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_1143;field_5586:Lnet/minecraft/class_5195;",
         opcode = 178
      )}
   )
   private class_5195 aeronautics$getSituationalMusic(Operation<class_5195> original) {
      class_5195 music = (class_5195)original.call(new Object[0]);
      class_5195 customMusic = CustomSituationalMusic.getSituationalMusic(this.field_1687, this.field_1724);
      if (customMusic != null) {
         music = customMusic;
      }

      return music;
   }
}
