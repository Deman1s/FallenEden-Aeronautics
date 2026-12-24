package dev.simulated_team.simulated.mixin.catnip_outline;

import net.createmod.catnip.outliner.AABBOutline;
import net.minecraft.class_238;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   value = {AABBOutline.class},
   remap = false
)
public interface CreateAABBOutlineAccessor {
   @Accessor("bb")
   class_238 simulated$createGetBb();
}
