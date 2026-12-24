package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen;

import com.simibubi.create.content.redstone.link.RedstoneLinkNetworkHandler.Frequency;
import com.simibubi.create.foundation.gui.AllIcons;
import com.simibubi.create.foundation.gui.widget.IconButton;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterEntries;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.widgets.ConfirmationWidgetBase;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.widgets.PromptWidget;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimGUITextures;
import dev.simulated_team.simulated.network.packets.linked_typewriter.TypewriterMenuModifySlots;
import foundry.veil.api.network.VeilPacketManager;
import java.util.function.Consumer;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_8710;
import org.jetbrains.annotations.Nullable;

public class EntryModifierScreen {
   public static final SimGUITextures MODIFICATION_MENU = SimGUITextures.LINKED_TYPEWRITER_KEY_MODIFICATION_MENU;
   public static final SimGUITextures MODIFICATION_ENTRY = SimGUITextures.LINKED_TYPEWRITER_BIND;
   public final LinkedTypewriterScreen parentScreen;
   private Consumer<LinkedTypewriterEntries.KeyboardEntry> finishedEntryCallback;
   public EntryModifierScreen.PsuedoKeyboardEntry psuedoEntry = null;
   public boolean modifying = false;
   public PromptWidget promptWidget;
   public IconButton confirmationWidget;
   public ConfirmationWidgetBase cancelEntryWidget;

   public EntryModifierScreen(LinkedTypewriterScreen screen) {
      this.parentScreen = screen;
   }

   public void init() {
      this.promptWidget = new PromptWidget(this, 0, 0, 68, 16);
      this.cancelEntryWidget = (ConfirmationWidgetBase)new ConfirmationWidgetBase(0, 0, AllIcons.I_TRASH)
         .<ConfirmationWidgetBase>withMessage(SimLang.translate("linked_typewriter.delete.key").component())
         .withCallback(this::finishWithoutEntry);
      this.confirmationWidget = (IconButton)new IconButton(0, 0, AllIcons.I_CONFIRM).withCallback(() -> {
         if (this.psuedoEntry != null) {
            this.psuedoEntry.finishModifications();
         }
      });
      this.resetXYPositions();
   }

   public void resetXYPositions() {
      int widgetHeight = this.getCenterHeight() + 32;
      this.promptWidget.method_46421(this.getCenterWidth() + 19);
      this.promptWidget.method_46419(widgetHeight);
      this.confirmationWidget.method_46421(this.getCenterWidth() + MODIFICATION_ENTRY.width - 56);
      this.confirmationWidget.method_46419(widgetHeight - 1);
      this.cancelEntryWidget.method_46421(this.getCenterWidth() + MODIFICATION_ENTRY.width - 33);
      this.cancelEntryWidget.method_46419(widgetHeight - 1);
   }

   public EntryModifierScreen.PsuedoKeyboardEntry startModifying(
      @Nullable LinkedTypewriterEntries.KeyboardEntry toModify, Consumer<LinkedTypewriterEntries.KeyboardEntry> onFinish
   ) {
      EntryModifierScreen.PsuedoKeyboardEntry psuedoEntry = new EntryModifierScreen.PsuedoKeyboardEntry();
      if (toModify != null) {
         psuedoEntry.keyCode(toModify.glfwKeyCode).first(toModify.getFirst()).second(toModify.getSecond());
         this.parentScreen.getNewEntries().getKeyMap().remove(toModify.glfwKeyCode);
      } else {
         psuedoEntry.first = Frequency.EMPTY;
         psuedoEntry.second = Frequency.EMPTY;
      }

      this.parentScreen.method_25429(this.cancelEntryWidget);
      this.parentScreen.method_25429(this.confirmationWidget);
      this.parentScreen.method_25429(this.promptWidget);
      this.finishedEntryCallback = onFinish;
      this.modifying = true;
      this.psuedoEntry = psuedoEntry;
      LinkedTypewriterMenuCommon menu = (LinkedTypewriterMenuCommon)this.parentScreen.method_17577();
      menu.slotsActive = true;
      class_1799 first = psuedoEntry.first.getStack();
      class_1799 second = psuedoEntry.second.getStack();
      menu.ghostInventory.setStackInSlot(0, first);
      menu.ghostInventory.setStackInSlot(1, second);
      VeilPacketManager.server().sendPacket(new class_8710[]{new TypewriterMenuModifySlots(first, second)});
      return psuedoEntry;
   }

   public void render(class_332 guiGraphics, int mouseX, int mouseY, float pt, class_4587 ps) {
      if (this.modifying) {
         ps.method_22903();
         this.confirmationWidget.method_25394(guiGraphics, mouseX, mouseY, pt);
         this.promptWidget.method_25394(guiGraphics, mouseX, mouseY, pt);
         this.cancelEntryWidget.method_25394(guiGraphics, mouseX, mouseY, pt);
         ps.method_22909();
      }
   }

   public void renderBG(class_332 guiGraphics) {
      class_4587 ps = guiGraphics.method_51448();
      ps.method_22903();
      guiGraphics.method_33284(0, 0, this.parentScreen.field_22789, this.parentScreen.field_22790, 1, -1072689136, -804253680);
      ps.method_46416(0.0F, 0.0F, 2.0F);
      MODIFICATION_MENU.render(guiGraphics, this.getCenterWidth(), this.getCenterHeight());
      this.parentScreen.renderPlayerInventory(guiGraphics, this.getCenterWidth() + 19, this.getCenterHeight() + 72);
      ps.method_22909();
   }

   public int getCenterWidth() {
      return this.parentScreen.getLeftPos() + 11;
   }

   public int getCenterHeight() {
      return this.parentScreen.getTopPos() - 31;
   }

   public void finishWithoutEntry() {
      this.finishedEntryCallback.accept(null);
      this.disable();
   }

   public void disable() {
      LinkedTypewriterMenuCommon menu = (LinkedTypewriterMenuCommon)this.parentScreen.method_17577();
      this.modifying = false;
      this.psuedoEntry = null;
      this.parentScreen.method_37066(this.cancelEntryWidget);
      this.parentScreen.method_37066(this.promptWidget);
      this.parentScreen.method_37066(this.confirmationWidget);
      this.finishedEntryCallback = null;
      menu.slotsActive = false;
      menu.ghostInventory.setStackInSlot(0, class_1799.field_8037);
      menu.ghostInventory.setStackInSlot(1, class_1799.field_8037);
      VeilPacketManager.server().sendPacket(new class_8710[]{new TypewriterMenuModifySlots(class_1799.field_8037, class_1799.field_8037)});
   }

   public class PsuedoKeyboardEntry {
      public int glfwKeyCode = -1;
      private Frequency first;
      private Frequency second;

      public EntryModifierScreen.PsuedoKeyboardEntry keyCode(int newCode) {
         this.glfwKeyCode = newCode;
         return this;
      }

      public EntryModifierScreen.PsuedoKeyboardEntry first(Frequency newFrequency) {
         this.first = newFrequency;
         return this;
      }

      public EntryModifierScreen.PsuedoKeyboardEntry second(Frequency newFrequency) {
         this.second = newFrequency;
         return this;
      }

      public void finishModifications() {
         if (this.glfwKeyCode != -1) {
            this.first(Frequency.of(((LinkedTypewriterMenuCommon)EntryModifierScreen.this.parentScreen.method_17577()).ghostInventory.getStackInSlot(0)));
            this.second(Frequency.of(((LinkedTypewriterMenuCommon)EntryModifierScreen.this.parentScreen.method_17577()).ghostInventory.getStackInSlot(1)));
            LinkedTypewriterEntries.KeyboardEntry entry = new LinkedTypewriterEntries.KeyboardEntry(
               EntryModifierScreen.this.psuedoEntry.first,
               EntryModifierScreen.this.psuedoEntry.second,
               EntryModifierScreen.this.psuedoEntry.glfwKeyCode,
               EntryModifierScreen.this.parentScreen.clientBe.method_11016()
            );
            EntryModifierScreen.this.finishedEntryCallback.accept(entry);
         } else {
            EntryModifierScreen.this.finishWithoutEntry();
         }

         EntryModifierScreen.this.disable();
      }
   }
}
