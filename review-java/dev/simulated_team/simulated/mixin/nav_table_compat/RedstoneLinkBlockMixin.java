package dev.simulated_team.simulated.mixin.nav_table_compat;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.simibubi.create.content.redstone.link.RedstoneLinkBlock;
import net.minecraft.class_2350;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({RedstoneLinkBlock.class})
public class RedstoneLinkBlockMixin {
   @WrapOperation(
      method = {"getPower(Lnet/minecraft/class_1937;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;)I"},
      at = {@At(
         value = "FIELD",
         ordinal = 1,
         target = "Lnet/createmod/catnip/data/Iterate;directions:[Lnet/minecraft/class_2350;",
         remap = true
      )},
      remap = false
   )
   private static class_2350[] fixReadPower(Operation<class_2350[]> original) {
      return new class_2350[0];
   }
}
