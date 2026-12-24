package dev.eriksonn.aeronautics.mixin.shears_break_envelopes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.eriksonn.aeronautics.index.AeroTags;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.class_1820;
import net.minecraft.class_9424.class_9425;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_1820.class})
public class ShearsItemMixin {
   @WrapOperation(
      method = {"method_58416()Lnet/minecraft/class_9424;"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;of(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;"
      )}
   )
   private static <E> List<E> aeronautics$createToolProperties(E e1, E e2, E e3, E e4, Operation<List<E>> original) {
      ArrayList<E> newList = new ArrayList<>((Collection<? extends E>)original.call(new Object[]{e1, e2, e3, e4}));
      newList.add((E)class_9425.method_58433(AeroTags.BlockTags.ENVELOPE, 5.0F));
      return newList;
   }
}
