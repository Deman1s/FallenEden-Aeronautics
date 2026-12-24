package dev.simulated_team.simulated.content.blocks.redstone.modulating_receiver;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.api.contraption.BlockMovementChecks;
import com.simibubi.create.api.contraption.BlockMovementChecks.CheckResult;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.block.WrenchableDirectionalBlock;
import dev.simulated_team.simulated.content.blocks.redstone.AbstractLinkedReceiverBlockEntity;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.multiloader.CommonRedstoneBlock;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2318;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class ModulatingLinkedReceiverBlock
   extends WrenchableDirectionalBlock
   implements IBE<ModulatingLinkedReceiverBlockEntity>,
   IWrenchable,
   CommonRedstoneBlock {
   public static final MapCodec<ModulatingLinkedReceiverBlock> CODEC = method_54094(ModulatingLinkedReceiverBlock::new);
   public static final class_2746 POWERED = class_2741.field_12484;

   public ModulatingLinkedReceiverBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)this.method_9564().method_11657(POWERED, false));
   }

   protected MapCodec<? extends class_2318> method_53969() {
      return CODEC;
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{POWERED});
      super.method_9515(builder);
   }

   public Class<ModulatingLinkedReceiverBlockEntity> getBlockEntityClass() {
      return ModulatingLinkedReceiverBlockEntity.class;
   }

   public class_2591<? extends ModulatingLinkedReceiverBlockEntity> getBlockEntityType() {
      return (class_2591<? extends ModulatingLinkedReceiverBlockEntity>)SimBlockEntityTypes.MODULATING_LINKED_RECEIVER.get();
   }

   public class_2680 method_9605(class_1750 context) {
      class_2680 state = this.method_9564();
      return (class_2680)state.method_11657(field_10927, context.method_8038());
   }

   public boolean method_9506(class_2680 state) {
      return (Boolean)state.method_11654(POWERED);
   }

   public int method_9603(class_2680 blockState, class_1922 blockAccess, class_2338 pos, class_2350 side) {
      return side != blockState.method_11654(field_10927) ? 0 : this.method_9524(blockState, blockAccess, pos, side);
   }

   public int method_9524(class_2680 state, class_1922 blockAccess, class_2338 pos, class_2350 side) {
      return this.getBlockEntityOptional(blockAccess, pos).map(AbstractLinkedReceiverBlockEntity::getReceivedSignal).orElse(0);
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 pContext) {
      return SimBlockShapes.MODULATING_DIRECTIONAL_LINK.get((class_2350)pState.method_11654(field_10927));
   }

   public void method_9612(class_2680 state, class_1937 level, class_2338 pos, class_2248 blockIn, class_2338 fromPos, boolean isMoving) {
      if (!level.field_9236) {
         class_2350 blockFacing = (class_2350)state.method_11654(field_10927);
         if (fromPos.equals(pos.method_10093(blockFacing.method_10153())) && !this.method_9558(state, level, pos)) {
            level.method_22352(pos, true);
         }
      }
   }

   public boolean method_9558(class_2680 state, class_4538 level, class_2338 pos) {
      class_2338 neighbourPos = pos.method_10093(((class_2350)state.method_11654(field_10927)).method_10153());
      class_2680 neighbour = level.method_8320(neighbourPos);
      return !neighbour.method_45474();
   }

   @Override
   public boolean commonConnectRedstone(class_2680 state, class_1922 world, class_2338 pos, class_2350 side) {
      return side != null;
   }

   protected class_9062 method_55765(
      class_1799 itemStack,
      class_2680 blockState,
      class_1937 level,
      class_2338 blockPos,
      class_1657 player,
      class_1268 interactionHand,
      class_3965 blockHitResult
   ) {
      if (!player.method_6047().method_31574(SimBlocks.LINKED_TYPEWRITER.method_8389())) {
         if (level.method_8608()) {
            this.withBlockEntityDo(level, blockPos, ModulatingLinkedReceiverScreen::open);
         }

         return class_9062.field_47728;
      } else {
         return class_9062.field_47731;
      }
   }

   static {
      BlockMovementChecks.registerAttachedCheck(
         (state, world, pos, direction) -> {
            class_2680 relativeState = world.method_8320(pos.method_10093(direction));
            if (state.method_26204() instanceof ModulatingLinkedReceiverBlock && state.method_11654(field_10927) == direction.method_10153()) {
               return CheckResult.SUCCESS;
            } else {
               return relativeState.method_26204() instanceof ModulatingLinkedReceiverBlock && relativeState.method_11654(field_10927) == direction
                  ? CheckResult.SUCCESS
                  : CheckResult.PASS;
            }
         }
      );
   }
}
