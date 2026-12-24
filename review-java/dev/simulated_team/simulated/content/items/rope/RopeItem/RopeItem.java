package dev.simulated_team.simulated.content.items.rope.RopeItem;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import dev.simulated_team.simulated.content.blocks.rope.RopeStrandHolderBehavior;
import dev.simulated_team.simulated.content.blocks.rope.rope_winch.RopeWinchBlockEntity;
import dev.simulated_team.simulated.data.advancements.SimAdvancements;
import dev.simulated_team.simulated.index.SimDataComponents;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_1792.class_1793;

public class RopeItem extends class_1792 {
   public RopeItem(class_1793 properties) {
      super(properties);
   }

   public static boolean isValidRopeAttachment(class_1937 level, class_2338 blockPos) {
      boolean validLocation = false;
      if (level.method_8321(blockPos) instanceof SmartBlockEntity smartBlockEntity) {
         RopeStrandHolderBehavior behavior = (RopeStrandHolderBehavior)smartBlockEntity.getBehaviour(RopeStrandHolderBehavior.TYPE);
         if (behavior != null && !behavior.isAttached()) {
            validLocation = true;
         }
      }

      return validLocation;
   }

   public static RopeStrandHolderBehavior getRopeHolder(class_1937 level, class_2338 blockPos) {
      RopeStrandHolderBehavior holder = null;
      if (level.method_8321(blockPos) instanceof SmartBlockEntity smartBlockEntity) {
         RopeStrandHolderBehavior behavior = (RopeStrandHolderBehavior)smartBlockEntity.getBehaviour(RopeStrandHolderBehavior.TYPE);
         if (behavior != null) {
            holder = behavior;
         }
      }

      return holder;
   }

   public class_1269 method_7884(class_1838 context) {
      class_2338 clickedPos = context.method_8037();
      class_1937 level = context.method_8045();
      class_1799 heldStack = context.method_8041();
      class_1657 player = context.method_8036();
      boolean validLocation = isValidRopeAttachment(level, clickedPos);
      if (player != null && player.method_5715()) {
         heldStack.method_57381(SimDataComponents.ROPE_FIRST_CONNECTION);
         return class_1269.field_5812;
      } else if (validLocation) {
         if (heldStack.method_57826(SimDataComponents.ROPE_FIRST_CONNECTION)) {
            if (!level.field_9236) {
               if (!this.attachRope(level, (class_2338)heldStack.method_57824(SimDataComponents.ROPE_FIRST_CONNECTION), clickedPos, !player.method_56992())) {
                  heldStack.method_57381(SimDataComponents.ROPE_FIRST_CONNECTION);
                  return class_1269.field_5812;
               }

               SimAdvancements.LEARNING_THE_ROPES.awardTo(player);
            }

            heldStack.method_57381(SimDataComponents.ROPE_FIRST_CONNECTION);
            if (!player.method_56992()) {
               context.method_8041().method_7934(1);
            }

            return class_1269.field_5812;
         } else {
            heldStack.method_57379(SimDataComponents.ROPE_FIRST_CONNECTION, clickedPos);
            return class_1269.field_5812;
         }
      } else {
         return super.method_7884(context);
      }
   }

   private boolean attachRope(class_1937 level, class_2338 posA, class_2338 posB, boolean dropItem) {
      RopeStrandHolderBehavior ropeHolderA = getRopeHolder(level, posA);
      if (ropeHolderA == null) {
         return false;
      } else {
         RopeStrandHolderBehavior ropeHolderB = getRopeHolder(level, posB);
         if (ropeHolderB == null) {
            return false;
         } else {
            if (ropeHolderB.blockEntity instanceof RopeWinchBlockEntity && !(ropeHolderA.blockEntity instanceof RopeWinchBlockEntity)) {
               RopeStrandHolderBehavior temp = ropeHolderA;
               ropeHolderA = ropeHolderB;
               ropeHolderB = temp;
            }

            if (ropeHolderA.blockEntity instanceof RopeWinchBlockEntity && ropeHolderB.blockEntity instanceof RopeWinchBlockEntity) {
               return false;
            } else if (ropeHolderA.createRope(ropeHolderB, dropItem)) {
               level.method_8396(null, posA, class_3417.field_15226, class_3419.field_15245, 0.5F, 1.0F);
               level.method_8396(null, posB, class_3417.field_15226, class_3419.field_15245, 0.5F, 1.0F);
               return true;
            } else {
               return false;
            }
         }
      }
   }
}
