package dev.simulated_team.simulated.mixin.accessor;

import net.minecraft.class_265;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_761.class})
public interface LevelRendererAccessor {
   @Invoker("method_3291")
   static void invokeRenderShape(
      class_4587 poseStack, class_4588 consumer, class_265 shape, double x, double y, double z, float red, float green, float blue, float alpha
   ) {
   }
}
