package dev.simulated_team.simulated.mixin.hold_interaction;

import net.minecraft.class_304;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_304.class})
public interface KeyMappingInvoker {
   @Invoker("method_1425")
   void invokeRelease();
}
