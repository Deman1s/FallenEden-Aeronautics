package dev.simulated_team.simulated.content.blocks.nav_table;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.api.schematic.requirement.SpecialBlockItemRequirement;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import com.simibubi.create.content.schematics.requirement.ItemRequirement.ItemUseType;
import com.simibubi.create.content.schematics.requirement.ItemRequirement.StackRequirement;
import com.simibubi.create.content.schematics.requirement.ItemRequirement.StrictNbtStackRequirement;
import com.simibubi.create.foundation.block.IBE;
import dev.simulated_team.simulated.content.blocks.nav_table.navigation_target.NavigationTarget;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimDataComponents;
import dev.simulated_team.simulated.multiloader.CommonRedstoneBlock;
import dev.simulated_team.simulated.multiloader.inventory.ContainerSlot;
import java.util.List;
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
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2769;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_8235;
import net.minecraft.class_9062;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;

public class NavTableBlock extends class_2318 implements IBE<NavTableBlockEntity>, IWrenchable, CommonRedstoneBlock, SpecialBlockItemRequirement {
   public static final MapCodec<NavTableBlock> CODEC = method_54094(NavTableBlock::new);

   public NavTableBlock(class_2251 pProperties) {
      super(pProperties);
   }

   protected MapCodec<? extends class_2318> method_53969() {
      return CODEC;
   }

   protected void method_9515(class_2690<class_2248, class_2680> pBuilder) {
      super.method_9515(pBuilder.method_11667(new class_2769[]{field_10927}));
   }

   public class_2680 method_9605(class_1750 context) {
      class_2350 clickedFace = context.method_8038();
      return (class_2680)super.method_9605(context).method_11657(field_10927, clickedFace);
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
      if (level.method_8608() && this.canSwitchStacks(itemStack, level, blockPos)) {
         return class_9062.field_47728;
      } else {
         return this.switchStacks(level, blockPos, player, interactionHand)
            ? class_9062.field_47729
            : super.method_55765(itemStack, blockState, level, blockPos, player, interactionHand, blockHitResult);
      }
   }

   private boolean canSwitchStacks(class_1799 heldStack, class_1937 level, class_2338 pos) {
      NavTableBlockEntity blockEntity = (NavTableBlockEntity)level.method_8321(pos);
      return blockEntity == null
         ? false
         : heldStack.method_57826(SimDataComponents.TARGET) || !blockEntity.getHeldItem().method_7960() && heldStack.method_7960();
   }

   private boolean switchStacks(class_1937 level, class_2338 pos, class_1657 player, class_1268 hand) {
      boolean passed = false;
      class_1799 heldItem = player.method_5998(hand);
      NavigationTarget newTarget = NavigationTarget.ofStack(heldItem);
      if (heldItem.method_7960() || newTarget != null) {
         this.withBlockEntityDo(level, pos, nav -> {
            ContainerSlot slot = nav.inventory.slot;
            class_1799 extract = slot.getStack().method_7972();
            class_1799 insert = heldItem.method_46651(1);
            if (!extract.method_7960()) {
               NavigationTarget oldTarget = nav.getNavTableItem();
               if (oldTarget != null) {
                  oldTarget.onExtract(extract, nav, player);
               }
            }

            if (newTarget != null) {
               newTarget.onInsert(insert, nav, player);
            }

            slot.setStack(insert);
            if (!player.method_56992()) {
               heldItem.method_7934(1);
            }

            if (!extract.method_7960()) {
               player.method_31548().method_7398(extract.method_7972());
            }

            class_1799 newSlotItem = slot.getStack();
            nav.method_5431();
            nav.sendData();
            float pitch = 0.8F + level.field_9229.method_43057() * 0.4F;
            float volume = 0.75F;
            if (extract.method_7960() && !newSlotItem.method_7960()) {
               level.method_8396(null, pos, class_3417.field_14667, class_3419.field_15248, 0.75F, pitch);
            } else if (!extract.method_7960() && newSlotItem.method_7960()) {
               level.method_8396(null, pos, class_3417.field_15197, class_3419.field_15248, 0.75F, pitch);
            } else if (!extract.method_7960()) {
               level.method_8396(null, pos, class_3417.field_14667, class_3419.field_15248, 0.75F, pitch);
            }
         });
         passed = true;
      }

      return passed;
   }

   public int method_9524(class_2680 state, class_1922 level, class_2338 pos, class_2350 direction) {
      NavTableBlockEntity be = (NavTableBlockEntity)this.getBlockEntity(level, pos);
      return be != null && direction.method_10166() != ((class_2350)state.method_11654(field_10927)).method_10166() ? be.getRedstoneStrength(direction) : 0;
   }

   public int method_9603(class_2680 state, class_1922 level, class_2338 pos, class_2350 direction) {
      if (direction.method_10166() == ((class_2350)state.method_11654(field_10927)).method_10166()) {
         return 0;
      } else {
         return ((class_2350)state.method_11654(field_10927)).method_10166().method_10179() && direction == class_2350.field_11033
            ? this.method_9524(state, level, pos, direction)
            : 0;
      }
   }

   @Override
   public boolean commonCheckWeakPower(class_2680 state, class_8235 level, class_2338 pos, class_2350 side) {
      return false;
   }

   @Override
   public boolean commonConnectRedstone(class_2680 state, class_1922 level, class_2338 pos, @Nullable class_2350 direction) {
      return direction == null ? false : direction.method_10166() != ((class_2350)state.method_11654(field_10927)).method_10166();
   }

   public boolean method_9506(class_2680 state) {
      return true;
   }

   public void method_9536(class_2680 state, class_1937 level, class_2338 pos, class_2680 newState, boolean movedByPiston) {
      this.withBlockEntityDo(level, pos, NavTableBlockEntity::dropHeldItem);
      IBE.onRemove(state, level, pos, newState);
   }

   public class_265 method_9530(class_2680 state, class_1922 level, class_2338 pos, class_3726 context) {
      return SimBlockShapes.NAV_TABLE.get((class_2350)state.method_11654(field_10927));
   }

   public Class<NavTableBlockEntity> getBlockEntityClass() {
      return NavTableBlockEntity.class;
   }

   public class_2591<? extends NavTableBlockEntity> getBlockEntityType() {
      return (class_2591<? extends NavTableBlockEntity>)SimBlockEntityTypes.NAVIGATION_TABLE.get();
   }

   public ItemRequirement getRequiredItems(class_2680 state, @Nullable class_2586 blockEntity) {
      class_1799 tableStack = SimBlocks.NAVIGATION_TABLE.asStack();
      if (blockEntity instanceof NavTableBlockEntity ntbe) {
         class_1799 heldItem = ntbe.getHeldItem();
         if (!heldItem.method_7960()) {
            return new ItemRequirement(
               List.of(new StackRequirement(tableStack, ItemUseType.CONSUME), new StrictNbtStackRequirement(heldItem, ItemUseType.CONSUME))
            );
         }
      }

      return new ItemRequirement(ItemUseType.CONSUME, tableStack);
   }
}
