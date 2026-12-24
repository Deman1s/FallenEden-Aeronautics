package dev.simulated_team.simulated.mixin.accessor;

import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_465.class})
public interface CreativeModeInventoryScreenAccessor {
   @Accessor("field_2776")
   int getLeftPos();

   @Accessor("field_2800")
   int getTopPos();
}
