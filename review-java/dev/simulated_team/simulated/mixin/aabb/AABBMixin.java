package dev.simulated_team.simulated.mixin.aabb;

import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_238.class})
public interface AABBMixin {
   @Invoker("method_1007")
   static class_2350 invokeGetDirection(class_238 aABB, class_243 vec3, double[] ds, @Nullable class_2350 direction, double d, double e, double f) {
      throw new AssertionError();
   }
}
