package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen;

import com.simibubi.create.foundation.gui.menu.GhostItemMenu;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterBlock;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterBlockEntity;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimMenuTypes;
import dev.simulated_team.simulated.service.SimMenuService;
import dev.simulated_team.simulated.util.SimRegistryAccess;
import net.minecraft.class_1263;
import net.minecraft.class_1661;
import net.minecraft.class_1735;
import net.minecraft.class_2338;
import net.minecraft.class_2591;
import net.minecraft.class_310;
import net.minecraft.class_3917;
import net.minecraft.class_638;
import net.minecraft.class_9129;

public abstract class LinkedTypewriterMenuCommon extends GhostItemMenu<LinkedTypewriterBlockEntity> {
   public boolean slotsActive = false;

   public LinkedTypewriterMenuCommon(class_3917<?> type, int id, class_1661 inv, class_9129 extraData) {
      super(type, id, inv, extraData);
   }

   public LinkedTypewriterMenuCommon(class_3917<?> type, int id, class_1661 inv, LinkedTypewriterBlockEntity be) {
      super(type, id, inv, be);
   }

   public static LinkedTypewriterMenuCommon create(int id, class_1661 inv, LinkedTypewriterBlockEntity be) {
      return SimMenuService.INSTANCE.getLoaderLinkedTypewriter((class_3917<?>)SimMenuTypes.LINKED_TYPEWRITER.get(), id, inv, be);
   }

   protected LinkedTypewriterBlockEntity createOnClient(class_9129 extraData) {
      class_638 world = class_310.method_1551().field_1687;
      if (extraData == null) {
         if (world != null) {
            class_2338 pos = LinkedTypewriterClientBridge.getPendingPos();
            if (pos != null && world.method_8321(pos) instanceof LinkedTypewriterBlockEntity linkedTypewriter) {
               return linkedTypewriter;
            }
         }

         return new LinkedTypewriterBlockEntity(
            (class_2591<?>)SimBlockEntityTypes.LINKED_TYPEWRITER.get(),
            class_2338.field_10980,
            ((LinkedTypewriterBlock)SimBlocks.LINKED_TYPEWRITER.get()).method_9564()
         );
      } else if (world != null && world.method_8321(extraData.method_10811()) instanceof LinkedTypewriterBlockEntity linkedTypewriter) {
         linkedTypewriter.readClient(extraData.method_10798(), SimRegistryAccess.of(linkedTypewriter.method_10997()));
         return linkedTypewriter;
      } else {
         return null;
      }
   }

   protected void addPlayerSlots(int x, int y) {
      for (int hotbarSlot = 0; hotbarSlot < 9; hotbarSlot++) {
         this.method_7621(new LinkedTypewriterMenuCommon.PlayerSlot(this.playerInventory, hotbarSlot, x + hotbarSlot * 18, y + 58));
      }

      for (int row = 0; row < 3; row++) {
         for (int col = 0; col < 9; col++) {
            this.method_7621(new LinkedTypewriterMenuCommon.PlayerSlot(this.playerInventory, col + row * 9 + 9, x + col * 18, y + row * 18));
         }
      }
   }

   protected void saveData(LinkedTypewriterBlockEntity be) {
   }

   protected boolean allowRepeats() {
      return false;
   }

   private class PlayerSlot extends class_1735 {
      public PlayerSlot(final class_1263 pContainer, final int pIndex, final int pX, final int pY) {
         super(pContainer, pIndex, pX, pY);
      }

      public boolean method_7682() {
         return LinkedTypewriterMenuCommon.this.slotsActive;
      }
   }
}
