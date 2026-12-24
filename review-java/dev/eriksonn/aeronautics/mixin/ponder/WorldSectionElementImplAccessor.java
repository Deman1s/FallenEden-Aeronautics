package dev.eriksonn.aeronautics.mixin.ponder;

import net.createmod.ponder.foundation.element.WorldSectionElementImpl;
import net.minecraft.class_243;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   value = {WorldSectionElementImpl.class},
   remap = false
)
public interface WorldSectionElementImplAccessor {
   @Accessor("centerOfRotation")
   class_243 getCenterOfRotation();
}
