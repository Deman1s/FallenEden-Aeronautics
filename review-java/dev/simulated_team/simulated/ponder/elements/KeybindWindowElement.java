package dev.simulated_team.simulated.ponder.elements;

import com.mojang.blaze3d.systems.RenderSystem;
import javax.annotation.Nullable;
import net.createmod.catnip.gui.element.GuiGameElement;
import net.createmod.catnip.gui.element.ScreenElement;
import net.createmod.catnip.gui.element.GuiGameElement.GuiRenderBuilder;
import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.element.InputElementBuilder;
import net.createmod.ponder.enums.PonderGuiTextures;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.element.InputWindowElement;
import net.createmod.ponder.foundation.ui.PonderUI;
import net.minecraft.class_1799;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.jetbrains.annotations.NotNull;

public class KeybindWindowElement extends InputWindowElement {
   private final class_243 sceneSpace;
   private final Pointing direction;
   @Nullable
   class_2561 keybind;
   @Nullable
   ScreenElement icon;
   class_1799 item = class_1799.field_8037;

   public KeybindWindowElement(class_243 sceneSpace, Pointing direction) {
      super(sceneSpace, direction);
      this.sceneSpace = sceneSpace;
      this.direction = direction;
   }

   @NotNull
   public KeybindWindowElement.Builder builder() {
      return new KeybindWindowElement.Builder();
   }

   public void render(@NotNull PonderScene scene, PonderUI screen, @NotNull class_332 graphics, float partialTicks, float fade) {
      class_327 font = screen.getFontRenderer();
      int width = 0;
      int height = 0;
      float xFade = this.direction == Pointing.RIGHT ? -1.0F : (this.direction == Pointing.LEFT ? 1.0F : 0.0F);
      float yFade = this.direction == Pointing.DOWN ? -1.0F : (this.direction == Pointing.UP ? 1.0F : 0.0F);
      xFade *= 10.0F * (1.0F - fade);
      yFade *= 10.0F * (1.0F - fade);
      boolean hasItem = !this.item.method_7960();
      boolean hasText = this.keybind != null;
      boolean hasIcon = this.icon != null;
      int keyWidth = 0;
      class_2561 text = (class_2561)(hasText ? this.keybind : class_2561.method_43473());
      if (!(fade < 0.0625F)) {
         class_241 sceneToScreen = scene.getTransform().sceneToScreen(this.sceneSpace, partialTicks);
         if (hasIcon) {
            width += 24;
            height = 24;
         }

         if (hasText) {
            keyWidth = font.method_27525(text);
            width += keyWidth;
         }

         if (hasItem) {
            width += 24;
            height = 24;
         }

         class_4587 poseStack = graphics.method_51448();
         poseStack.method_22903();
         poseStack.method_46416(sceneToScreen.field_1343 + xFade, sceneToScreen.field_1342 + yFade, 400.0F);
         PonderUI.renderSpeechBox(graphics, 0, 0, width, height, false, this.direction, true);
         poseStack.method_46416(0.0F, 0.0F, 100.0F);
         if (hasText) {
            graphics.method_51439(font, text, 2, (int)((height - 9) / 2.0F + 2.0F), PonderPalette.WHITE.getColorObject().scaleAlpha(fade).getRGB(), false);
         }

         if (hasIcon) {
            poseStack.method_22903();
            poseStack.method_46416(keyWidth, 0.0F, 0.0F);
            poseStack.method_22905(1.5F, 1.5F, 1.5F);
            this.icon.render(graphics, 0, 0);
            poseStack.method_22909();
         }

         if (hasItem) {
            GuiRenderBuilder itemRenderer = GuiGameElement.of(this.item);
            itemRenderer.at(keyWidth + (hasIcon ? 24 : 0), 0.0F);
            itemRenderer.scale(1.5);
            itemRenderer.render(graphics);
            RenderSystem.disableDepthTest();
         }

         poseStack.method_22909();
      }
   }

   public class Builder implements InputElementBuilder {
      public KeybindWindowElement.Builder withItem(class_1799 stack) {
         KeybindWindowElement.this.item = stack;
         return this;
      }

      public KeybindWindowElement.Builder leftClick() {
         KeybindWindowElement.this.icon = PonderGuiTextures.ICON_LMB;
         return this;
      }

      public KeybindWindowElement.Builder scroll() {
         KeybindWindowElement.this.icon = PonderGuiTextures.ICON_SCROLL;
         return this;
      }

      public KeybindWindowElement.Builder rightClick() {
         KeybindWindowElement.this.icon = PonderGuiTextures.ICON_RMB;
         return this;
      }

      public KeybindWindowElement.Builder showing(ScreenElement icon) {
         KeybindWindowElement.this.icon = icon;
         return this;
      }

      public KeybindWindowElement.Builder whileSneaking() {
         throw new UnsupportedOperationException();
      }

      public KeybindWindowElement.Builder whileCTRL() {
         throw new UnsupportedOperationException();
      }

      public KeybindWindowElement.Builder keybind(String keybind) {
         KeybindWindowElement.this.keybind = class_2561.method_43472(keybind).method_27693(" +");
         return this;
      }
   }
}
