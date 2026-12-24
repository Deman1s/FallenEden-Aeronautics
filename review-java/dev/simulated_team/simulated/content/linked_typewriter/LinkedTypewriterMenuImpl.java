package dev.simulated_team.simulated.content.linked_typewriter;

import com.simibubi.create.foundation.transfer.item.IItemHandler;
import com.simibubi.create.foundation.transfer.item.ItemStackHandler;
import com.simibubi.create.foundation.transfer.item.SlotItemHandler;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterBlockEntity;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.LinkedTypewriterMenuCommon;
import net.minecraft.class_1661;
import net.minecraft.class_3917;
import net.minecraft.class_9129;

public class LinkedTypewriterMenuImpl extends LinkedTypewriterMenuCommon {
   public LinkedTypewriterMenuImpl(class_3917<?> type, int id, class_1661 inv, class_9129 extraData) {
      super(type, id, inv, extraData);
   }

   public LinkedTypewriterMenuImpl(class_3917<?> type, int id, class_1661 inv, LinkedTypewriterBlockEntity be) {
      super(type, id, inv, be);
   }

   protected ItemStackHandler createGhostInventory() {
      return new ItemStackHandler(2);
   }

   protected void addSlots() {
      this.addPlayerSlots(38, 59);

      for (int i = 0; i < 2; i++) {
         this.method_7621(new LinkedTypewriterMenuImpl.GhostSlotHandler(this.ghostInventory, i, 105 + i * 18, 1));
      }
   }

   private class GhostSlotHandler extends SlotItemHandler {
      public GhostSlotHandler(final IItemHandler itemHandler, final int index, final int xPosition, final int yPosition) {
         super(itemHandler, index, xPosition, yPosition);
      }

      public boolean method_55059() {
         return true;
      }

      public boolean method_7682() {
         return LinkedTypewriterMenuImpl.this.slotsActive;
      }
   }
}
