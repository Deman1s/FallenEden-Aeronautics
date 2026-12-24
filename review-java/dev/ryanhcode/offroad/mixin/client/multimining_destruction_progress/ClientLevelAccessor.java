package dev.ryanhcode.offroad.mixin.client.multimining_destruction_progress;

import net.minecraft.class_638;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_638.class})
public interface ClientLevelAccessor {
   @Accessor("field_17780")
   class_761 getLevelRenderer();
}
