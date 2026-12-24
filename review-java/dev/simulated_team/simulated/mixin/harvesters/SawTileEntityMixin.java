package dev.simulated_team.simulated.mixin.harvesters;

import com.simibubi.create.content.kinetics.saw.SawBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import dev.simulated_team.simulated.content.blocks.auger_shaft.BlockHarvester;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({SawBlockEntity.class})
public abstract class SawTileEntityMixin extends SmartBlockEntity {
   @Unique
   SawBlockEntity simulated$self = (SawBlockEntity)this;

   public SawTileEntityMixin(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   @Inject(
      method = {"dropItemFromCutTree(Lnet/minecraft/class_2338;Lnet/minecraft/class_1799;)V"},
      at = {@At("HEAD")},
      cancellable = true,
      remap = false
   )
   private void checkDeposit(class_2338 pos, class_1799 stack, CallbackInfo ci) {
      if (((BlockHarvester)this.simulated$self).depositItemStack(this.field_11867, stack).method_7960()) {
         ci.cancel();
      }
   }
}
