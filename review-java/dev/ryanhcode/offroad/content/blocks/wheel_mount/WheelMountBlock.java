package dev.ryanhcode.offroad.content.blocks.wheel_mount;

import com.simibubi.create.api.schematic.requirement.SpecialBlockItemRequirement;
import com.simibubi.create.content.kinetics.base.HorizontalKineticBlock;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import com.simibubi.create.content.schematics.requirement.ItemRequirement.ItemUseType;
import com.simibubi.create.content.schematics.requirement.ItemRequirement.StackRequirement;
import com.simibubi.create.content.schematics.requirement.ItemRequirement.StrictNbtStackRequirement;
import com.simibubi.create.foundation.block.IBE;
import dev.ryanhcode.offroad.content.components.TireLike;
import dev.ryanhcode.offroad.index.OffroadBlockEntityTypes;
import dev.ryanhcode.offroad.index.OffroadBlocks;
import dev.ryanhcode.offroad.index.OffroadDataComponents;
import dev.simulated_team.simulated.multiloader.inventory.ContainerSlot;
import java.util.List;
import net.minecraft.class_1264;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2586;
import net.minecraft.class_259;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;

public class WheelMountBlock extends HorizontalKineticBlock implements IBE<WheelMountBlockEntity>, SpecialBlockItemRequirement {
   public WheelMountBlock(class_2251 properties) {
      super(properties);
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder);
   }

   public void method_9536(class_2680 state, class_1937 level, class_2338 pos, class_2680 newState, boolean isMoving) {
      if (state.method_31709() && state.method_26204() != newState.method_26204()) {
         WheelMountBlockEntity be = (WheelMountBlockEntity)level.method_8321(pos);
         if (be != null && !be.getHeldItem().method_7960()) {
            class_2350 facing = (class_2350)state.method_11654(HORIZONTAL_FACING);
            class_2338 dropPos = pos;
            if (facing != null) {
               dropPos = pos.method_10093(facing);
            }

            class_1264.method_5449(level, dropPos.method_10263(), dropPos.method_10264(), dropPos.method_10260(), be.getHeldItem());
         }

         level.method_8544(pos);
      }
   }

   public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
      return face == ((class_2350)state.method_11654(HORIZONTAL_FACING)).method_10153();
   }

   public class_2351 getRotationAxis(class_2680 state) {
      return ((class_2350)state.method_11654(HORIZONTAL_FACING)).method_10166();
   }

   public class_2680 method_9605(class_1750 context) {
      class_2350 preferred = this.getPreferredHorizontalFacing(context);
      boolean crouching = context.method_8036() != null && context.method_8036().method_5715();
      if (preferred != null && !crouching) {
         return (class_2680)this.method_9564().method_11657(HORIZONTAL_FACING, preferred.method_10153());
      } else {
         class_2350 horizontalDirection = context.method_8042();
         return (class_2680)this.method_9564().method_11657(HORIZONTAL_FACING, crouching ? horizontalDirection : horizontalDirection.method_10153());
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
      class_2350 hitDirection = blockHitResult.method_17780();
      if (!hitDirection.equals(blockState.method_11654(HORIZONTAL_FACING)) && hitDirection != class_2350.field_11033) {
         return super.method_55765(heldItem, blockState, level, blockPos, player, interactionHand, blockHitResult);
      } else if (level.method_8608()) {
         return this.onBlockEntityUseItemOn(
            level,
            blockPos,
            mount -> {
               class_1799 potentialTire = mount.getHeldItem();
               return heldItem.method_7960() && potentialTire.method_57826(OffroadDataComponents.TIRE)
                     || heldItem.method_57826(OffroadDataComponents.TIRE) && potentialTire.method_57826(OffroadDataComponents.TIRE)
                     || heldItem.method_57826(OffroadDataComponents.TIRE) && potentialTire.method_7960()
                  ? class_9062.field_47728
                  : super.method_55765(heldItem, blockState, level, blockPos, player, interactionHand, blockHitResult);
            }
         );
      } else {
         return this.switchStacks(level, blockPos, player, interactionHand)
            ? class_9062.field_47729
            : super.method_55765(heldItem, blockState, level, blockPos, player, interactionHand, blockHitResult);
      }
   }

   private boolean switchStacks(class_1937 level, class_2338 pos, class_1657 player, class_1268 hand) {
      boolean[] passed = new boolean[]{false};
      class_1799 heldItem = player.method_5998(hand);
      TireLike tireLike = (TireLike)heldItem.method_57824(OffroadDataComponents.TIRE);
      if (heldItem.method_7960() || tireLike != null) {
         this.withBlockEntityDo(level, pos, mount -> {
            ContainerSlot slot = mount.getInventory().slot;
            class_1799 save = slot.getStack().method_7972();
            class_1799 oldSlotItem = save.method_7972();
            slot.setStack(heldItem.method_46651(1));
            if (!player.method_56992()) {
               heldItem.method_7934(1);
            }

            player.method_31548().method_7398(save);
            class_1799 newSlotItem = slot.getStack();
            mount.method_5431();
            mount.sendData();
            passed[0] = true;
            float pitch = 0.8F + level.field_9229.method_43057() * 0.4F;
            float volume = 0.75F;
            if (oldSlotItem.method_7960() && !newSlotItem.method_7960()) {
               level.method_8396(null, pos, class_3417.field_14667, class_3419.field_15248, 0.75F, pitch);
            } else if (!oldSlotItem.method_7960() && newSlotItem.method_7960()) {
               level.method_8396(null, pos, class_3417.field_15197, class_3419.field_15248, 0.75F, pitch);
            } else if (!oldSlotItem.method_7960()) {
               level.method_8396(null, pos, class_3417.field_14667, class_3419.field_15248, 0.75F, pitch);
            }
         });
      }

      return passed[0];
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 ctx) {
      return class_259.method_1077();
   }

   public Class<WheelMountBlockEntity> getBlockEntityClass() {
      return WheelMountBlockEntity.class;
   }

   public class_2591<? extends WheelMountBlockEntity> getBlockEntityType() {
      return (class_2591<? extends WheelMountBlockEntity>)OffroadBlockEntityTypes.WHEEL_MOUNT.get();
   }

   public ItemRequirement getRequiredItems(class_2680 state, @Nullable class_2586 blockEntity) {
      class_1799 mountStack = OffroadBlocks.WHEEL_MOUNT.asStack();
      if (blockEntity instanceof WheelMountBlockEntity wmbe) {
         class_1799 heldItem = wmbe.getHeldItem();
         if (!heldItem.method_7960()) {
            return new ItemRequirement(
               List.of(new StackRequirement(mountStack, ItemUseType.CONSUME), new StrictNbtStackRequirement(heldItem, ItemUseType.CONSUME))
            );
         }
      }

      return new ItemRequirement(ItemUseType.CONSUME, mountStack);
   }
}
