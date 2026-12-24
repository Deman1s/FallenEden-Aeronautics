package dev.simulated_team.simulated.mixin.harvesters;

import com.simibubi.create.content.kinetics.base.BlockBreakingKineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import dev.simulated_team.simulated.content.blocks.auger_shaft.BlockHarvester;
import dev.simulated_team.simulated.content.blocks.auger_shaft.auger_groups.AugerDistributor;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({BlockBreakingKineticBlockEntity.class})
public abstract class BlockBreakingTileEntityMixin extends SmartBlockEntity implements BlockHarvester {
   @Unique
   AugerDistributor simulated$attachedGroup;

   public BlockBreakingTileEntityMixin(class_2591<?> type, class_2338 pos, class_2680 state) {
      super(type, pos, state);
   }

   @Override
   public AugerDistributor simulated$getAssociatedDistributor() {
      return this.simulated$attachedGroup;
   }

   @Override
   public void simulated$setDistributor(AugerDistributor distributor) {
      this.simulated$attachedGroup = distributor;
   }

   @Inject(
      method = {"lambda$onBlockBroken$0(Lnet/minecraft/class_243;Lnet/minecraft/class_1799;)V"},
      at = {@At("HEAD")},
      cancellable = true,
      remap = false
   )
   private void checkIfDepositable(class_243 vec, class_1799 stack, CallbackInfo ci) {
      if (this.depositItemStack(this.field_11867, stack).method_7960()) {
         ci.cancel();
      }
   }
}
