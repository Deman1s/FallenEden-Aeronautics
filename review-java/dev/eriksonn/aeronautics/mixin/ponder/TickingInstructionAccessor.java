package dev.eriksonn.aeronautics.mixin.ponder;

import net.createmod.ponder.foundation.instruction.TickingInstruction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   value = {TickingInstruction.class},
   remap = false
)
public interface TickingInstructionAccessor {
   @Accessor("remainingTicks")
   void setRemainingTicks(int var1);
}
