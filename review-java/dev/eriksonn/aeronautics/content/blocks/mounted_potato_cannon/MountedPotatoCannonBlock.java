package dev.eriksonn.aeronautics.content.blocks.mounted_potato_cannon;

import com.simibubi.create.content.kinetics.base.DirectionalAxisKineticBlock;
import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.blockEntity.SyncedBlockEntity;
import dev.eriksonn.aeronautics.index.AeroBlockEntityTypes;
import dev.eriksonn.aeronautics.index.AeroBlockShapes;
import dev.simulated_team.simulated.multiloader.inventory.ContainerSlot;
import dev.simulated_team.simulated.multiloader.inventory.ItemInfoWrapper;
import dev.simulated_team.simulated.util.DirectionalAxisShaper;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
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
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_9062;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class MountedPotatoCannonBlock extends DirectionalAxisKineticBlock implements IBE<MountedPotatoCannonBlockEntity> {
   public static final class_2746 POWERED = class_2741.field_12484;
   public static final class_2746 BLOCKED = class_2746.method_11825("blocked");
   DirectionalAxisShaper MOUNTED_POTATO_CANNON = DirectionalAxisShaper.make(AeroBlockShapes.MOUNTED_POTATO_CANNON);
   DirectionalAxisShaper MOUNTED_POTATO_CANNON_BLOCKED = DirectionalAxisShaper.make(AeroBlockShapes.MOUNTED_POTATO_CANNON_BLOCKED);

   public MountedPotatoCannonBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)this.method_9564().method_11657(BLOCKED, false));
   }

   public Class<MountedPotatoCannonBlockEntity> getBlockEntityClass() {
      return MountedPotatoCannonBlockEntity.class;
   }

   public class_2591<? extends MountedPotatoCannonBlockEntity> getBlockEntityType() {
      return (class_2591<? extends MountedPotatoCannonBlockEntity>)AeroBlockEntityTypes.MOUNTED_POTATO_CANNON.get();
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
      if (level.method_8321(blockPos) instanceof MountedPotatoCannonBlockEntity be) {
         ContainerSlot slot = be.getInventory().slot;
         if (heldItem.method_7960() && slot.isEmpty()) {
            return class_9062.field_47731;
         }

         ItemInfoWrapper info = ItemInfoWrapper.generateFromStack(heldItem);
         if (slot.isEmpty() || slot.getType() == heldItem.method_7909()) {
            long inserted = slot.insertStack(info, Math.min(heldItem.method_7947(), 16), true);
            if (inserted > 0L) {
               if (!level.field_9236) {
                  slot.insertStack(info, Math.min(heldItem.method_7947(), 16), false);
               }

               if (!player.method_56992()) {
                  heldItem.method_7934((int)inserted);
               }

               return class_9062.method_55644(level.method_8608());
            }
         }

         if (slot.getType() != heldItem.method_7909() && slot.canInsert(info)) {
            class_1799 extracted = slot.getStack().method_7972();
            player.method_31548().method_7398(extracted);
            slot.setStack(class_1799.field_8037);
            if (!level.field_9236) {
               long inserted = slot.insertStack(info, Math.min(heldItem.method_7947(), 16), false);
               heldItem.method_7934((int)inserted);
            }

            return class_9062.field_47728;
         }
      }

      return super.method_55765(heldItem, blockState, level, blockPos, player, interactionHand, blockHitResult);
   }

   public void method_9612(class_2680 state, class_1937 level, class_2338 pos, class_2248 block, class_2338 fromPos, boolean isMoving) {
      if (!level.field_9236) {
         boolean previouslyPowered = (Boolean)state.method_11654(POWERED);
         if (previouslyPowered != level.method_49803(pos)) {
            level.method_8652(pos, (class_2680)state.method_28493(POWERED), 2);
         }

         this.withBlockEntityDo(level, pos, SyncedBlockEntity::sendData);
      }
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{POWERED, BLOCKED});
      super.method_9515(builder);
   }

   public class_2680 method_9605(class_1750 context) {
      return (class_2680)super.method_9605(context).method_11657(POWERED, context.method_8045().method_49803(context.method_8037()));
   }

   public class_265 method_9530(class_2680 state, class_1922 getter, class_2338 pos, class_3726 context) {
      return state.method_11654(BLOCKED)
         ? this.MOUNTED_POTATO_CANNON_BLOCKED.get((class_2350)state.method_11654(FACING), (Boolean)state.method_11654(AXIS_ALONG_FIRST_COORDINATE))
         : this.MOUNTED_POTATO_CANNON.get((class_2350)state.method_11654(FACING), (Boolean)state.method_11654(AXIS_ALONG_FIRST_COORDINATE));
   }
}
