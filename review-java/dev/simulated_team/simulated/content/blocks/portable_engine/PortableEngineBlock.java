package dev.simulated_team.simulated.content.blocks.portable_engine;

import com.simibubi.create.AllItems;
import com.simibubi.create.content.kinetics.base.HorizontalKineticBlock;
import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.utility.BlockHelper;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimStats;
import dev.simulated_team.simulated.multiloader.inventory.ContainerSlot;
import dev.simulated_team.simulated.multiloader.inventory.ItemInfoWrapper;
import dev.simulated_team.simulated.service.SimItemService;
import net.createmod.catnip.data.Couple;
import net.minecraft.class_1264;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1767;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2769;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class PortableEngineBlock extends HorizontalKineticBlock implements IBE<PortableEngineBlockEntity> {
   private static final int BURN_TIME_THRESHOLD = 200;
   protected final class_1767 color;

   public PortableEngineBlock(class_2251 properties, class_1767 color) {
      super(properties);
      this.method_9590((class_2680)this.method_9564().method_11657(class_2741.field_12548, false));
      this.color = color;
   }

   public static boolean isLitState(class_2680 blockState) {
      return (Boolean)blockState.method_11654(class_2741.field_12548);
   }

   public static Couple<Integer> getSpeedRange() {
      return Couple.create(32, 32);
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{class_2741.field_12548});
      super.method_9515(builder);
   }

   public void method_9536(class_2680 state, class_1937 level, class_2338 pos, class_2680 newState, boolean isMoving) {
      if (state.method_31709() && !SimBlocks.PORTABLE_ENGINES.contains(newState.method_26204())) {
         PortableEngineBlockEntity be = (PortableEngineBlockEntity)level.method_8321(pos);
         if (be != null && !be.inventory.method_5442()) {
            class_1264.method_5449(level, pos.method_10263(), pos.method_10264(), pos.method_10260(), be.inventory.method_5438(0));
         }

         level.method_8544(pos);
      }
   }

   public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
      return face == state.method_11654(HORIZONTAL_FACING);
   }

   public class_2351 getRotationAxis(class_2680 state) {
      return ((class_2350)state.method_11654(HORIZONTAL_FACING)).method_10166();
   }

   public class_2680 method_9605(class_1750 context) {
      class_2350 preferred = this.getPreferredHorizontalFacing(context);
      if (preferred == null || context.method_8036() != null && context.method_8036().method_5715()) {
         class_2350 horizontalDirection = context.method_8042();
         return (class_2680)this.method_9564()
            .method_11657(
               HORIZONTAL_FACING,
               context.method_8036() != null && context.method_8036().method_5715() ? horizontalDirection.method_10153() : horizontalDirection
            );
      } else {
         return (class_2680)this.method_9564().method_11657(HORIZONTAL_FACING, preferred);
      }
   }

   protected class_9062 method_55765(
      class_1799 heldItem,
      class_2680 blockState,
      class_1937 level,
      class_2338 blockPos,
      class_1657 player,
      class_1268 interactionHand,
      class_3965 blockHitResult
   ) {
      PortableEngineBlockEntity be = (PortableEngineBlockEntity)level.method_8321(blockPos);
      PortableEngineInventory inventory = be.inventory;
      ContainerSlot slot = inventory.slot;
      class_1799 currentItemStack = slot.getStack().method_7972();
      if (currentItemStack.method_7960() && heldItem.method_7960()) {
         return class_9062.field_47731;
      } else {
         class_1767 color = SimItemService.getDyeColor(heldItem);
         if (color != null) {
            if (!level.field_9236) {
               level.method_8396(null, blockPos, class_3417.field_28391, class_3419.field_15245, 1.0F, 1.1F - level.field_9229.method_43057() * 0.2F);
            }

            class_2680 newState = BlockHelper.copyProperties(blockState, SimBlocks.PORTABLE_ENGINES.get(color).getDefaultState());
            level.method_8501(blockPos, newState);
            return class_9062.field_47728;
         } else {
            if (AllItems.CREATIVE_BLAZE_CAKE.isIn(heldItem)) {
               if (!level.field_9236) {
                  if (be.isCurrentFuelInfinite()) {
                     if (be.isSuperHeated()) {
                        be.setCurrentBurnTime(0);
                        be.setSuperHeated(false);
                     } else {
                        be.setSuperHeated(true);
                     }
                  } else {
                     be.setCurrentBurnTime(PortableEngineBlockEntity.INFINITE_THRESHOLD);
                  }
               }
            } else {
               if (!heldItem.method_7960() && !inventory.canInsertItem(ItemInfoWrapper.generateFromStack(heldItem))) {
                  return class_9062.field_47733;
               }

               if (currentItemStack.method_7960()) {
                  slot.setStack(heldItem);
                  player.method_6122(interactionHand, class_1799.field_8037);
                  if (be.getCurrentBurnTime() <= 0) {
                     SimStats.PORTABLE_ENGINES_FED.awardTo(player);
                  }
               } else if (class_1799.method_7984(heldItem, currentItemStack) && class_1799.method_31577(heldItem, currentItemStack)) {
                  int targetAmount = currentItemStack.method_7947() + heldItem.method_7947();
                  targetAmount = Math.min(targetAmount, currentItemStack.method_7914());
                  int transferAmount = Math.min(targetAmount - currentItemStack.method_7947(), heldItem.method_7947());
                  if (transferAmount <= 0) {
                     return class_9062.method_55644(level.field_9236);
                  }

                  slot.shrink(-transferAmount);
                  heldItem.method_7934(transferAmount);
                  player.method_6122(interactionHand, heldItem);
               } else {
                  slot.setStack(class_1799.field_8037);
                  player.method_31548().method_7398(currentItemStack);
                  level.method_8396(null, blockPos, class_3417.field_15197, class_3419.field_15248, 0.2F, 1.0F + level.method_8409().method_43057());
               }

               if (be.getTotalBurnTime() >= 720000 && !be.isTotalFuelInfinite()) {
                  SimAdvancements.THAT_SHOULD_DO_FOR_NOW.awardTo(player);
               }
            }

            if (!slot.isEmpty()) {
               SimAdvancements.STEAMLESS_ENGINE.awardTo(player);
            }

            be.notifyUpdate();
            return class_9062.method_55644(level.field_9236);
         }
      }
   }

   public boolean method_9498(class_2680 pState) {
      return true;
   }

   public static int analogPower(int burnTime) {
      return burnTime > 0 ? Math.min(burnTime / 200, 14) + 1 : 0;
   }

   public int method_9572(class_2680 pState, class_1937 pLevel, class_2338 pPos) {
      PortableEngineBlockEntity be = (PortableEngineBlockEntity)this.getBlockEntity(pLevel, pPos);
      int power = 0;
      if (be != null) {
         return be.isTotalFuelInfinite() ? 15 : analogPower(be.getTotalBurnTime());
      } else {
         return 0;
      }
   }

   public class_1767 getColor() {
      return this.color;
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 ctx) {
      return SimBlockShapes.PORTABLE_ENGINE.get((class_2350)pState.method_11654(HORIZONTAL_FACING));
   }

   public Class<PortableEngineBlockEntity> getBlockEntityClass() {
      return PortableEngineBlockEntity.class;
   }

   public class_2591<? extends PortableEngineBlockEntity> getBlockEntityType() {
      return (class_2591<? extends PortableEngineBlockEntity>)SimBlockEntityTypes.PORTABLE_ENGINE.get();
   }
}
