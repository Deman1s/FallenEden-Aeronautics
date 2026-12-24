package dev.simulated_team.simulated.mixin.accessor;

import net.createmod.ponder.foundation.element.ParrotElementImpl;
import net.minecraft.class_1453;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ParrotElementImpl.class})
public interface ParrotElementAccessor {
   @Accessor("entity")
   class_1453 getEntity();
}
