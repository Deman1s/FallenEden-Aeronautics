package dev.eriksonn.aeronautics.mixin.levitite;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.eriksonn.aeronautics.index.AeroTags;
import net.minecraft.class_1920;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_776;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({class_776.class})
public class BlockRenderDispatcherMixin {
   @WrapMethod(
      method = {"method_23071(Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;Lnet/minecraft/class_1920;Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;)V"}
   )
   private void aeronautics$renderBreakingTexture(
      class_2680 state, class_2338 pos, class_1920 level, class_4587 poseStack, class_4588 consumer, Operation<Void> original
   ) {
      if (state.method_26164(AeroTags.BlockTags.LEVITITE)) {
         poseStack.method_22903();
         float s = 1.0E-4F;
         poseStack.method_46416(-s, -s, -s);
         s *= 2.0F;
         poseStack.method_22905(1.0F + s, 1.0F + s, 1.0F + s);
         original.call(new Object[]{state, pos, level, poseStack, consumer});
         poseStack.method_22909();
      } else {
         original.call(new Object[]{state, pos, level, poseStack, consumer});
      }
   }
}
