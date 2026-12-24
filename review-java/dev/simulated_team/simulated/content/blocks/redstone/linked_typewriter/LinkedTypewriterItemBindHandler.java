package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter;

import com.simibubi.create.content.redstone.link.RedstoneLinkBlockEntity;
import com.simibubi.create.content.redstone.link.RedstoneLinkNetworkHandler.Frequency;
import com.simibubi.create.foundation.item.TooltipHelper;
import com.simibubi.create.foundation.utility.CreateLang;
import dev.simulated_team.simulated.content.blocks.redstone.AbstractLinkedReceiverBlockEntity;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.mixin.accessor.RedstoneLinkBlockEntityAccessor;
import dev.simulated_team.simulated.network.packets.linked_typewriter.TypewriterSaveKeyToItemPacket;
import dev.simulated_team.simulated.util.SimColors;
import foundry.veil.api.network.VeilPacketManager;
import java.util.ArrayList;
import java.util.List;
import net.createmod.catnip.data.Couple;
import net.createmod.catnip.lang.FontHelper.Palette;
import net.createmod.catnip.outliner.Outliner;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_5250;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_8710;
import net.minecraft.class_9779;
import net.minecraft.class_9080.class_9081;

public class LinkedTypewriterItemBindHandler {
   public static final class_9081 OVERLAY = LinkedTypewriterItemBindHandler::renderOverlay;
   private static class_2338 clickedPos;
   private static final List<class_238> outlines = new ArrayList<>();
   private static boolean firstTick = false;

   public static void setClickedPos(class_2338 pos) {
      clickedPos = pos;
      if (pos != null) {
         firstTick = true;
      } else {
         reset();
      }
   }

   public static void tick() {
      class_638 level = class_310.method_1551().field_1687;
      class_746 player = class_310.method_1551().field_1724;
      class_1799 mainHandItem = player.method_6047();
      class_1799 offhandItem = player.method_6079();
      if (class_310.method_1551().field_1755 == null
         && (mainHandItem.method_7909() instanceof LinkedTypewriterItem || offhandItem.method_7909() instanceof LinkedTypewriterItem)) {
         if (firstTick || level.method_8510() % 5L == 0L) {
            firstTick = false;
            outlines.clear();
            Couple<Frequency> frequencies = isPosValid(level);
            if (frequencies == null) {
               reset();
            } else {
               class_2680 state = level.method_8320(clickedPos);
               class_265 collisionShape = state.method_26218(level, clickedPos);
               if (!collisionShape.method_1110()) {
                  outlines.addAll(collisionShape.method_1090());
               }
            }
         }

         if (clickedPos != null) {
            for (class_238 outline : outlines) {
               Outliner.getInstance()
                  .showAABB("linked_typewriter_outliner" + clickedPos + outline, outline.method_996(clickedPos))
                  .colored(SimColors.GROSS_BINDING_BROWN)
                  .lineWidth(0.0625F);
            }
         }
      } else {
         reset();
      }
   }

   public static void keyPress(int key, int scanCode, int action, int modifiers) {
      class_638 level = class_310.method_1551().field_1687;
      Couple<Frequency> frequency = isPosValid(level);
      if (frequency == null) {
         reset();
      } else {
         if (key != 256) {
            class_1268 hand = getHand();
            if (hand != null) {
               VeilPacketManager.server()
                  .sendPacket(
                     new class_8710[]{
                        new TypewriterSaveKeyToItemPacket(
                           hand,
                           new LinkedTypewriterEntries.KeyboardEntry(
                              (Frequency)frequency.getFirst(), (Frequency)frequency.getSecond(), key, class_2338.field_10980
                           )
                        )
                     }
                  );
               LinkedTypewriterInteractionHandler.preventPress(key, scanCode);
               SimLang.builder()
                  .translate("linked_typewriter.bind_success", new Object[]{class_3675.method_15985(key, scanCode).method_27445().getString()})
                  .sendStatus(class_310.method_1551().field_1724);
            }
         }

         reset();
      }
   }

   public static void renderOverlay(class_332 guiGraphics, class_9779 deltaTracker) {
      if (LinkedTypewriterInteractionHandler.getMode() == LinkedTypewriterInteractionHandler.Mode.BINDING_FROM_ITEM) {
         class_310 mc = class_310.method_1551();
         if (!mc.field_1690.field_1842) {
            guiGraphics.method_51448().method_22903();
            List<class_2561> list = new ArrayList<>();
            list.add(CreateLang.translateDirect("linked_controller.bind_mode", new Object[0]).method_27692(class_124.field_1065));
            class_5250 component = SimLang.translate("linked_typewriter.bind_item").component();
            list.addAll(TooltipHelper.cutTextComponent(component, Palette.ALL_GRAY));
            int width = 0;
            int height = list.size() * 9;

            for (class_2561 iTextComponent : list) {
               width = Math.max(width, mc.field_1772.method_27525(iTextComponent));
            }

            int x = guiGraphics.method_51421() / 3 - width / 2;
            int y = guiGraphics.method_51443() - height - 24;
            guiGraphics.method_51434(class_310.method_1551().field_1772, list, x, y);
            guiGraphics.method_51448().method_22909();
         }
      }
   }

   private static Couple<Frequency> isPosValid(class_1937 level) {
      Couple<Frequency> frequency = null;
      if (clickedPos != null) {
         class_2586 be = level.method_8321(clickedPos);
         if (be instanceof AbstractLinkedReceiverBlockEntity abe) {
            frequency = abe.getFrequency();
         }

         if (be instanceof RedstoneLinkBlockEntity lbe) {
            frequency = ((RedstoneLinkBlockEntityAccessor)lbe).getLink().getNetworkKey();
         }
      }

      return frequency;
   }

   private static class_1268 getHand() {
      class_746 player = class_310.method_1551().field_1724;
      class_1792 item = SimBlocks.LINKED_TYPEWRITER.method_8389();
      if (player.method_6047().method_31574(item)) {
         return class_1268.field_5808;
      } else {
         return player.method_6079().method_31574(item) ? class_1268.field_5810 : null;
      }
   }

   public static void reset() {
      outlines.clear();
      LinkedTypewriterInteractionHandler.setMode(LinkedTypewriterInteractionHandler.Mode.IDLE);
      clickedPos = null;
   }
}
