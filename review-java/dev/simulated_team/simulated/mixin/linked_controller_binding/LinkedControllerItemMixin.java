package dev.simulated_team.simulated.mixin.linked_controller_binding;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.simibubi.create.content.redstone.link.controller.LinkedControllerItem;
import com.tterrag.registrate.util.entry.BlockEntry;
import dev.simulated_team.simulated.index.SimBlocks;
import net.minecraft.class_2248;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({LinkedControllerItem.class})
public abstract class LinkedControllerItemMixin {
   @WrapOperation(
      method = {"onItemUseFirst(Lnet/minecraft/class_1799;Lnet/minecraft/class_1838;)Lnet/minecraft/class_1269;"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/tterrag/registrate/util/entry/BlockEntry;has(Lnet/minecraft/class_2680;)Z",
         ordinal = 1
      )}
   )
   private <T extends class_2248> boolean simulated$onItemUseFirst(BlockEntry<T> instance, class_2680 state, Operation<Boolean> original) {
      return (Boolean)original.call(new Object[]{instance, state})
         || SimBlocks.MODULATING_LINKED_RECEIVER.has(state)
         || SimBlocks.DIRECTIONAL_LINKED_RECEIVER.has(state);
   }
}
