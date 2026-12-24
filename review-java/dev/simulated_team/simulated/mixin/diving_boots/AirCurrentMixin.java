package dev.simulated_team.simulated.mixin.diving_boots;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.simibubi.create.content.equipment.armor.DivingBootsItem;
import com.simibubi.create.content.kinetics.fan.AirCurrent;
import net.minecraft.class_1297;
import net.minecraft.class_2350;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({AirCurrent.class})
public class AirCurrentMixin {
   @Shadow
   public class_2350 direction;

   @WrapMethod(
      method = {"isPlayerCreativeFlying(Lnet/minecraft/class_1297;)Z"}
   )
   private static boolean simulated$testDivingBoots(class_1297 entity, Operation<Boolean> original) {
      return DivingBootsItem.isWornBy(entity) ? true : (Boolean)original.call(new Object[]{entity});
   }
}
