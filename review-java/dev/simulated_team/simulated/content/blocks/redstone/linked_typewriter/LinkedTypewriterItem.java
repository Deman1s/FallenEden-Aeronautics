package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter;

import com.simibubi.create.content.redstone.link.RedstoneLinkBlockEntity;
import com.simibubi.create.content.redstone.link.RedstoneLinkNetworkHandler.Frequency;
import com.simibubi.create.foundation.utility.RaycastHelper;
import dev.simulated_team.simulated.content.blocks.redstone.AbstractLinkedReceiverBlockEntity;
import dev.simulated_team.simulated.mixin.accessor.RedstoneLinkBlockEntityAccessor;
import java.util.List;
import net.createmod.catnip.data.Couple;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_9279;
import net.minecraft.class_9334;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_1792.class_9635;
import net.minecraft.class_239.class_240;

public class LinkedTypewriterItem extends class_1747 {
   public LinkedTypewriterItem(class_2248 block, class_1793 properties) {
      super(block, properties);
   }

   public class_1269 method_7884(class_1838 context) {
      class_1937 level = context.method_8045();
      class_2338 clickedPos = context.method_8037();
      Couple<Frequency> frequency = null;
      class_2586 be = level.method_8321(clickedPos);
      if (be instanceof AbstractLinkedReceiverBlockEntity abe) {
         frequency = abe.getFrequency();
      } else if (be instanceof RedstoneLinkBlockEntity lbe) {
         frequency = ((RedstoneLinkBlockEntityAccessor)lbe).getLink().getNetworkKey();
      }

      if (frequency != null) {
         if (!level.field_9236) {
            return class_1269.field_21466;
         } else if (LinkedTypewriterInteractionHandler.getMode() == LinkedTypewriterInteractionHandler.Mode.BINDING_FROM_ITEM) {
            LinkedTypewriterItemBindHandler.reset();
            return class_1269.field_21466;
         } else {
            LinkedTypewriterInteractionHandler.setMode(LinkedTypewriterInteractionHandler.Mode.BINDING_FROM_ITEM);
            LinkedTypewriterItemBindHandler.setClickedPos(clickedPos);
            return class_1269.field_5812;
         }
      } else {
         if (level.field_9236) {
            LinkedTypewriterItemBindHandler.reset();
         }

         return super.method_7884(context);
      }
   }

   public class_1271<class_1799> method_7836(class_1937 level, class_1657 player, class_1268 usedHand) {
      class_3965 blockHitResult = RaycastHelper.rayTraceRange(level, player, player.method_45325(class_5134.field_47758));
      if (blockHitResult.method_17783() == class_240.field_1333 && level.field_9236) {
         LinkedTypewriterItemBindHandler.reset();
      }

      return super.method_7836(level, player, usedHand);
   }

   public void method_7851(class_1799 stack, class_9635 context, List<class_2561> tooltipComponents, class_1836 tooltipFlag) {
      super.method_7851(stack, context, tooltipComponents, tooltipFlag);
      if (stack.method_57826(class_9334.field_49611)) {
         class_2487 tag = ((class_9279)stack.method_57824(class_9334.field_49611)).method_57461();
         if (tag.method_10573("Keys", 9)) {
            int keyCount = tag.method_10554("Keys", 10).size();
            tooltipComponents.add(class_2561.method_43469("simulated.linked_typewriter.key_count", new Object[]{keyCount}).method_27692(class_124.field_1065));
         }
      }
   }
}
