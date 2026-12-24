package dev.simulated_team.simulated.mixin.catnip_outline;

import com.simibubi.create.foundation.blockEntity.behaviour.ValueBox;
import net.minecraft.class_2338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   value = {ValueBox.class},
   remap = false
)
public interface CreateValueBoxAccessor {
   @Accessor("pos")
   class_2338 simulated$getPos();
}
