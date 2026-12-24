package dev.simulated_team.simulated.mixin.accessor;

import net.createmod.ponder.foundation.element.WorldSectionElementImpl;
import net.minecraft.class_243;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({WorldSectionElementImpl.class})
public interface WorldSectionElementAccessor {
   @Accessor("centerOfRotation")
   class_243 getCenterOfRotation();
}
