package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.widgets;

import com.mojang.blaze3d.systems.RenderSystem;
import com.simibubi.create.content.redstone.link.RedstoneLinkNetworkHandler.Frequency;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterEntries;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.LinkedTypewriterScreen;
import dev.simulated_team.simulated.index.SimGUITextures;
import net.createmod.catnip.data.Couple;
import net.createmod.catnip.gui.element.ScreenElement;
import net.createmod.catnip.gui.widget.AbstractSimiWidget;
import net.minecraft.class_1767;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

public class KeyWidget extends AbstractSimiWidget {
   private final LinkedTypewriterEntries.KeyboardEntry EMPTY;
   public int keyNum;
   public boolean bound;
   public boolean keyboardActive;
   private final ScreenElement icon;
   private final LinkedTypewriterScreen screen;

   public KeyWidget(int pX, int pY, int pWidth, int key, ScreenElement keyIcon, LinkedTypewriterScreen screen) {
      super(pX, pY, pWidth, 14, class_2561.method_43473());
      this.EMPTY = new LinkedTypewriterEntries.KeyboardEntry(Frequency.EMPTY, Frequency.EMPTY, this.keyNum, class_2338.field_10980);
      this.bound = false;
      this.keyNum = key;
      this.icon = keyIcon;
      this.screen = screen;
   }

   public void render(class_332 pGuiGraphics, int x, int y, int pMouseX, int pMouseY, float pPartialTick, boolean keyboardActive) {
      this.bound = this.screen.getNewEntries().getKeyMap().containsKey(this.keyNum);
      this.method_46421(x);
      this.method_46419(y);
      this.keyboardActive = keyboardActive;
      this.method_25394(pGuiGraphics, pMouseX, pMouseY, pPartialTick);
   }

   public void method_48579(@NotNull class_332 graphics, int mouseX, int mouseY, float partialTicks) {
      SimGUITextures start = this.bound ? SimGUITextures.KEY_START : SimGUITextures.INACTIVE_KEY_START;
      SimGUITextures middle = this.bound ? SimGUITextures.KEY_MIDDLE : SimGUITextures.INACTIVE_KEY_MIDDLE;
      SimGUITextures end = this.bound ? SimGUITextures.KEY_END : SimGUITextures.INACTIVE_KEY_END;
      int midWidth = this.field_22758 - start.width - end.width;
      int endX = start.width + midWidth;
      boolean mouseHover = this.method_25405(mouseX, mouseY);
      int y = this.method_46427() + (mouseHover && this.keyboardActive ? 2 : 0);
      start.render(graphics, this.method_46426(), y);

      for (int i = 0; i < midWidth / 2; i++) {
         middle.render(graphics, this.method_46426() + start.width + i * 2, y);
      }

      end.render(graphics, this.method_46426() + endX, y);
      if (this.icon != null) {
         if (this.bound) {
            RenderSystem.setShaderColor(0.447F, 0.278F, 0.192F, 1.0F);
         } else {
            RenderSystem.setShaderColor(0.318F, 0.125F, 0.094F, 1.0F);
         }

         this.icon.render(graphics, this.method_46426() + 3, y + 4);
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      }

      if (this.field_22762) {
         this.renderHover(graphics, mouseX, mouseY, partialTicks);
      }
   }

   protected void renderHover(@NotNull class_332 pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
      LinkedTypewriterEntries.KeyboardEntry keyboardEntry = this.screen.getNewEntries().getEntry(this.keyNum);
      if (keyboardEntry == null) {
         keyboardEntry = this.EMPTY;
      }

      if (this.keyboardActive) {
         SimGUITextures arrow = SimGUITextures.LINKED_TYPEWRITER_TOOLTIP_ARROW;
         SimGUITextures freq = SimGUITextures.LINKED_TYPEWRITER_FREQUENCY;
         class_2561 keyName = this.keyName();
         int textLength = class_310.method_1551().field_1772.method_1727(keyName.getString());
         int textHeight = 9;
         int freqWidth = 20;
         int freqHeight = 20;
         int minWidth = arrow.width + 4 + 20;
         int bgWidth = Math.max(minWidth, textLength + 8);
         int bgHeight = textHeight + 12 + 20;
         int yOffset = 8;
         int textX = this.field_22758 / 2 - textLength / 2 + 1;
         int bgX = this.field_22758 / 2 - bgWidth / 2;
         int arrowX = this.field_22758 / 2 - arrow.width / 2;
         int freqX = this.field_22758 / 2 - freq.width / 2;
         this.renderBackground(pGuiGraphics, this.method_46426() + bgX, this.method_46427() - bgHeight - 8, bgWidth, bgHeight);
         arrow.render(pGuiGraphics, this.method_46426() + arrowX, this.method_46427() - 8 - 2);
         freq.render(pGuiGraphics, this.method_46426() + freqX, this.method_46427() - 8 - bgHeight + 4);
         Couple<Frequency> coupled = keyboardEntry.getAsCouple();
         pGuiGraphics.method_51427(((Frequency)coupled.getFirst()).getStack(), this.method_46426() + freqX + 1, this.method_46427() - 8 - bgHeight + 5);
         pGuiGraphics.method_51427(((Frequency)coupled.getSecond()).getStack(), this.method_46426() + freqX + 19, this.method_46427() - 8 - bgHeight + 5);
         pGuiGraphics.method_51433(
            class_310.method_1551().field_1772,
            keyName.getString(),
            this.method_46426() + textX - 1,
            this.method_46427() - 8 - textHeight - 2,
            class_1767.field_7963.method_16357(),
            false
         );
      }
   }

   private class_2561 keyName() {
      return class_3675.method_15985(this.keyNum, GLFW.glfwGetKeyScancode(this.keyNum)).method_27445();
   }

   private void renderBackground(@NotNull class_332 pGuiGraphics, int x, int y, int w, int h) {
      SimGUITextures bg = SimGUITextures.LINKED_TYPEWRITER_TOOLTIP_BACKGROUND;
      pGuiGraphics.method_52707(bg.location, x, y, 0, w, h);
   }
}
