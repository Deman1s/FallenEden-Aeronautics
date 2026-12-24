package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import com.simibubi.create.AllKeys;
import com.simibubi.create.foundation.gui.AllGuiTextures;
import com.simibubi.create.foundation.gui.AllIcons;
import com.simibubi.create.foundation.gui.widget.IconButton;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterEntries;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.widgets.ConfirmationWidgetBase;
import dev.simulated_team.simulated.index.SimGUITextures;
import dev.simulated_team.simulated.index.SimIcons;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.createmod.catnip.gui.element.GuiGameElement;
import net.createmod.catnip.gui.element.ScreenElement;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_4587;
import org.jetbrains.annotations.Nullable;

public class KeyEditorScreen {
   private static final SimGUITextures KEY_MENU = SimGUITextures.LINKED_TYPEWRITER_KEYS_MENU;
   private static final SimGUITextures KEY_ENTRY = SimGUITextures.LINKED_TYPEWRITER_KEY_ENTRY;
   private static final int MIN_SCROLL_Y = 50;
   private static final int ENTRY_HEIGHT_PADDING_PIXELS = 3;
   private final LinkedTypewriterScreen parentScreen;
   public boolean active;
   private int scroll = 0;
   private final LerpedFloat lerpedScroll = LerpedFloat.linear();
   ObjectArrayList<KeyEditorScreen.KeyEntryWidget> keyboardEntryWrappers = new ObjectArrayList();
   private final IconButton addWidget;
   private final IconButton confirmWidget;
   private final IconButton removeAllWidget;

   public KeyEditorScreen(LinkedTypewriterScreen parentScreen) {
      this.parentScreen = parentScreen;
      this.addWidget = (IconButton)new IconButton(0, 0, AllIcons.I_ADD).withCallback(() -> this.modifyEntry(null));
      this.confirmWidget = (IconButton)new IconButton(0, 0, AllIcons.I_CONFIRM).withCallback(() -> this.parentScreen.switchScreen(false));
      this.removeAllWidget = (IconButton)new ConfirmationWidgetBase(0, 0, AllIcons.I_TRASH)
         .<ConfirmationWidgetBase>withMessage(class_2561.method_43471("simulated.linked_typewriter.confirm_delete_all"))
         .withCallback(() -> parentScreen.sendNewKeys(true));
      this.resetPositions();
   }

   public void startEditing() {
      this.resetPositions();
      this.addAllWidgets();
      this.rebuildWrappers();
      this.active = true;
   }

   public void endEditing() {
      this.removeAllWidgets();
      this.keyboardEntryWrappers.clear();
      this.active = false;
   }

   public void resetPositions() {
      int widgetHeight = this.topPos() + KEY_MENU.height - 24;
      this.addWidget.method_46421(this.leftPos() + KEY_MENU.width - 54);
      this.addWidget.method_46419(widgetHeight);
      this.confirmWidget.method_46421(this.leftPos() + KEY_MENU.width - 25);
      this.confirmWidget.method_46419(widgetHeight);
      this.removeAllWidget.method_46421(this.leftPos() + 8);
      this.removeAllWidget.method_46419(widgetHeight);
   }

   public void activateAllWidgets() {
      this.addWidget.field_22763 = true;
      this.confirmWidget.field_22763 = true;
      this.removeAllWidget.field_22763 = true;
      ObjectListIterator var1 = this.keyboardEntryWrappers.iterator();

      while (var1.hasNext()) {
         KeyEditorScreen.KeyEntryWidget wrapper = (KeyEditorScreen.KeyEntryWidget)var1.next();
         wrapper.editWidget.field_22763 = true;
         wrapper.deleteWidget.field_22763 = true;
      }
   }

   public void deactivateAllWidgets() {
      this.addWidget.field_22763 = false;
      this.confirmWidget.field_22763 = false;
      this.removeAllWidget.field_22763 = false;
      ObjectListIterator var1 = this.keyboardEntryWrappers.iterator();

      while (var1.hasNext()) {
         KeyEditorScreen.KeyEntryWidget wrapper = (KeyEditorScreen.KeyEntryWidget)var1.next();
         wrapper.editWidget.field_22763 = false;
         wrapper.deleteWidget.field_22763 = false;
      }
   }

   public void addAllWidgets() {
      this.parentScreen.method_25429(this.addWidget);
      this.parentScreen.method_25429(this.confirmWidget);
      this.parentScreen.method_25429(this.removeAllWidget);
      ObjectListIterator var1 = this.keyboardEntryWrappers.iterator();

      while (var1.hasNext()) {
         KeyEditorScreen.KeyEntryWidget wrapper = (KeyEditorScreen.KeyEntryWidget)var1.next();
         this.parentScreen.method_25429(wrapper.editWidget);
         this.parentScreen.method_25429(wrapper.deleteWidget);
      }
   }

   public void removeAllWidgets() {
      this.parentScreen.method_37066(this.addWidget);
      this.parentScreen.method_37066(this.confirmWidget);
      this.parentScreen.method_37066(this.removeAllWidget);
      ObjectListIterator var1 = this.keyboardEntryWrappers.iterator();

      while (var1.hasNext()) {
         KeyEditorScreen.KeyEntryWidget wrapper = (KeyEditorScreen.KeyEntryWidget)var1.next();
         this.parentScreen.method_37066(wrapper.editWidget);
         this.parentScreen.method_37066(wrapper.deleteWidget);
      }
   }

   public void tick() {
      this.lerpedScroll.chase(this.scroll, 0.8, Chaser.EXP);
      this.lerpedScroll.tickChaser();
      this.clampScroll();
   }

   protected void shiftEntries(boolean shiftLeft) {
      int shiftBy = shiftLeft ? -1 : 1;
      this.scroll += shiftBy * 19;
      this.clampScroll();
   }

   private void clampScroll() {
      int maxScroll = Math.max(0, (this.parentScreen.getNewEntries().getSize() - 4) * (SimGUITextures.LINKED_TYPEWRITER_KEY_ENTRY.height + 3));
      this.scroll = Math.clamp((long)this.scroll, 0, maxScroll);
   }

   private void addEntry(LinkedTypewriterEntries.KeyboardEntry entryFromModifier) {
      this.parentScreen.getNewEntries().setKey(entryFromModifier.glfwKeyCode, entryFromModifier);
      this.rebuildWrappers();
   }

   private void removeWidget(KeyEditorScreen.KeyEntryWidget wrapper) {
      LinkedTypewriterEntries.KeyboardEntry entry = wrapper.entry;
      if (entry != null) {
         this.parentScreen.getNewEntries().setKey(entry.glfwKeyCode, null);
      }

      this.rebuildWrappers();
   }

   private void modifyEntry(@Nullable KeyEditorScreen.KeyEntryWidget widget) {
      this.parentScreen.modifier.startModifying(widget == null ? null : widget.entry, newEntry -> {
         if (newEntry != null) {
            KeyEditorScreen.KeyEntryWidget alreadyPresent = null;
            ObjectListIterator var3 = this.keyboardEntryWrappers.iterator();

            while (var3.hasNext()) {
               KeyEditorScreen.KeyEntryWidget wrapperEntry = (KeyEditorScreen.KeyEntryWidget)var3.next();
               if (wrapperEntry.entry.glfwKeyCode == newEntry.glfwKeyCode) {
                  alreadyPresent = wrapperEntry;
                  break;
               }
            }

            if (alreadyPresent != null) {
               this.parentScreen.getNewEntries().setKey(newEntry.glfwKeyCode, newEntry);
               alreadyPresent.entry = newEntry;
            } else {
               this.addEntry(newEntry);
            }
         }

         this.activateAllWidgets();
      });
      if (widget != null) {
         this.removeWidget(widget);
      }

      this.deactivateAllWidgets();
   }

   public void render(class_332 guiGraphics, int mouseX, int mouseY, float pt, class_4587 ps) {
      guiGraphics.method_44379(0, this.topPos() + 20, this.parentScreen.field_22789, this.topPos() + KEY_MENU.height - 35);
      ObjectListIterator fadeOffColor = this.keyboardEntryWrappers.iterator();

      while (fadeOffColor.hasNext()) {
         KeyEditorScreen.KeyEntryWidget wrapper = (KeyEditorScreen.KeyEntryWidget)fadeOffColor.next();
         wrapper.render(guiGraphics, mouseX, mouseY, pt, ps);
      }

      guiGraphics.method_44380();
      this.addWidget.method_25394(guiGraphics, mouseX, mouseY, pt);
      this.confirmWidget.method_25394(guiGraphics, mouseX, mouseY, pt);
      this.removeAllWidget.method_25394(guiGraphics, mouseX, mouseY, pt);
      int fadeOffColorx = 0;
      int fadeFromColor = 1996488704;
      guiGraphics.method_25296(this.leftPos() + 7, this.topPos() + 20, this.leftPos() + 231, this.topPos() + 30, 1996488704, 0);
      guiGraphics.method_25296(this.leftPos() + 7, this.topPos() + 150, this.leftPos() + 231, this.topPos() + 160, 0, 1996488704);
   }

   public void rebuildWrappers() {
      ObjectListIterator entries = this.keyboardEntryWrappers.iterator();

      while (entries.hasNext()) {
         KeyEditorScreen.KeyEntryWidget wrapper = (KeyEditorScreen.KeyEntryWidget)entries.next();
         this.parentScreen.method_37066(wrapper.deleteWidget);
         this.parentScreen.method_37066(wrapper.editWidget);
      }

      this.keyboardEntryWrappers.clear();
      LinkedTypewriterEntries entriesx = this.parentScreen.getNewEntries();

      for (LinkedTypewriterEntries.KeyboardEntry entry : entriesx.getEntries()) {
         KeyEditorScreen.KeyEntryWidget wrapper = new KeyEditorScreen.KeyEntryWidget(entry);
         this.keyboardEntryWrappers.add(wrapper);
         this.parentScreen.method_25429(wrapper.editWidget);
         this.parentScreen.method_25429(wrapper.deleteWidget);
      }
   }

   public void renderBG(class_332 guiGraphics, float v, int i, int i1) {
      KEY_MENU.render(guiGraphics, this.leftPos(), this.topPos());
      guiGraphics.method_44379(0, this.topPos() + 20, this.parentScreen.field_22789, this.topPos() + KEY_MENU.height - 35);
      ObjectListIterator var5 = this.keyboardEntryWrappers.iterator();

      while (var5.hasNext()) {
         KeyEditorScreen.KeyEntryWidget wrapper = (KeyEditorScreen.KeyEntryWidget)var5.next();
         wrapper.renderBackground(guiGraphics, v, i, i1);
      }

      guiGraphics.method_44380();
   }

   private int leftPos() {
      return this.parentScreen.getLeftPos();
   }

   private int topPos() {
      return this.parentScreen.getTopPos() - 40;
   }

   private class KeyEntryWidget {
      private final KeyEditorScreen.NoXYButton editWidget = (KeyEditorScreen.NoXYButton)new KeyEditorScreen.NoXYButton(SimIcons.ADD_OR_EDIT)
         .withCallback(() -> KeyEditorScreen.this.modifyEntry(this));
      private final KeyEditorScreen.NoXYButton deleteWidget = (KeyEditorScreen.NoXYButton)new KeyEditorScreen.NoXYButton(AllIcons.I_TRASH)
         .withCallback(() -> KeyEditorScreen.this.removeWidget(this));
      private LinkedTypewriterEntries.KeyboardEntry entry;

      public KeyEntryWidget(final LinkedTypewriterEntries.KeyboardEntry entry) {
         this.entry = entry;
      }

      private float getCurrentHeight(float partialTick) {
         int index = KeyEditorScreen.this.keyboardEntryWrappers.indexOf(this);
         return KeyEditorScreen.this.parentScreen.getTopPos() - 65 + 50
            - KeyEditorScreen.this.lerpedScroll.getValue(partialTick)
            + index * (SimGUITextures.LINKED_TYPEWRITER_KEY_ENTRY.height + 3);
      }

      public void render(class_332 guiGraphics, int mouseX, int mouseY, float pt, class_4587 ps) {
         ps.method_22903();
         int x = KeyEditorScreen.this.leftPos() + 12;
         float y = this.getCurrentHeight(pt);
         ps.method_46416(x, y, 0.0F);
         int editIconOffset = 167;
         float iconY = KeyEditorScreen.KEY_ENTRY.height / 2.0F;
         this.updateWidgetPositions(x, 167, y, iconY);
         this.renderItems(guiGraphics, ps);
         ps.method_22909();
      }

      public void renderBackground(class_332 guiGraphics, float pt, int mouseX, int mouseY) {
         class_4587 ps = guiGraphics.method_51448();
         int editIconOffset = 167;
         float iconY = KeyEditorScreen.KEY_ENTRY.height / 2.0F;
         ps.method_22903();
         int x = KeyEditorScreen.this.leftPos() + 12;
         float y = this.getCurrentHeight(pt);
         ps.method_46416(x, y, 0.0F);
         KeyEditorScreen.KEY_ENTRY.render(guiGraphics, 0, 0);
         this.renderText(guiGraphics, ps);
         this.renderWidgets(guiGraphics, mouseX, mouseY, pt, ps, 167, iconY);
         ps.method_22909();
      }

      private void updateWidgetPositions(int x, int editIconOffset, float y, float iconY) {
         this.editWidget.method_46421(x + editIconOffset);
         this.editWidget.method_46419((int)(y + iconY - 9.0F));
         this.deleteWidget.method_46421(x + editIconOffset + 23);
         this.deleteWidget.method_46419((int)(y + iconY - 9.0F));
      }

      private void renderItems(class_332 guiGraphics, class_4587 ps) {
         if (!KeyEditorScreen.this.parentScreen.modifier.modifying) {
            ps.method_22903();
            ps.method_46416(0.0F, KeyEditorScreen.KEY_ENTRY.height / 2.0F - 8.0F, 0.0F);
            ps.method_46416(82.0F, 0.0F, 0.0F);
            GuiGameElement.of(this.entry.getFirstAsItemStack()).render(guiGraphics);
            ps.method_46416(18.0F, 0.0F, 0.0F);
            GuiGameElement.of(this.entry.getSecondAsItemStack()).render(guiGraphics);
            ps.method_22909();
         }
      }

      private void renderText(class_332 guiGraphics, class_4587 ps) {
         ps.method_22903();
         ps.method_46416(9.0F, 11.0F, 0.0F);
         guiGraphics.method_51439(class_310.method_1551().field_1772, class_3675.method_15985(this.entry.glfwKeyCode, -1).method_27445(), 0, 0, 16777215, true);
         ps.method_22909();
      }

      private void renderWidgets(class_332 guiGraphics, int mouseX, int mouseY, float pt, class_4587 ps, int editIconOffset, float iconY) {
         ps.method_22903();
         ps.method_46416(editIconOffset, iconY - 9.0F, 0.0F);
         this.editWidget.method_25394(guiGraphics, mouseX, mouseY, pt);
         ps.method_46416(23.0F, 0.0F, 0.0F);
         this.deleteWidget.method_25394(guiGraphics, mouseX, mouseY, pt);
         ps.method_22909();
      }
   }

   public static class NoXYButton extends IconButton {
      public NoXYButton(ScreenElement icon) {
         super(0, 0, icon);
      }

      public void doRender(class_332 graphics, int mouseX, int mouseY, float partialTicks) {
         if (this.field_22764) {
            this.field_22762 = mouseX >= this.method_46426()
               && mouseY >= this.method_46427()
               && mouseX < this.method_46426() + this.field_22758
               && mouseY < this.method_46427() + this.field_22759;
            AllGuiTextures button = !this.field_22763
               ? AllGuiTextures.BUTTON
               : (
                  this.field_22762 && AllKeys.isMouseButtonDown(0)
                     ? AllGuiTextures.BUTTON_DOWN
                     : (this.field_22762 ? AllGuiTextures.BUTTON_HOVER : AllGuiTextures.BUTTON)
               );
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            graphics.method_25302(button.location, 0, 0, button.getStartX(), button.getStartY(), button.getWidth(), button.getHeight());
            this.icon.render(graphics, 1, 1);
         }
      }
   }
}
