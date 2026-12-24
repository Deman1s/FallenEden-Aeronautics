package dev.simulated_team.simulated.mixin.assembly_preventer;

import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.simulated_team.simulated.mixin_interface.assembly_preventer.PrimaryAssemblerExtension;
import net.minecraft.class_2338;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({ServerSubLevel.class})
public class ServerSubLevelMixin implements PrimaryAssemblerExtension {
   @Unique
   private class_2338 simulated$primaryAssembler = null;

   @Nullable
   @Override
   public class_2338 simulated$getPrimaryAssembler() {
      return this.simulated$primaryAssembler;
   }

   @Override
   public void simulated$setPrimaryAssembler(class_2338 pos) {
      this.simulated$primaryAssembler = pos;
   }
}
