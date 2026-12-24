package dev.simulated_team.simulated.content.blocks.nameplate;

import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.network.packets.name_plate.NameplateChangeNamePacket;
import foundry.veil.api.network.VeilPacketManager;
import javax.annotation.Nullable;
import net.minecraft.class_1921;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_308;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3728;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_5244;
import net.minecraft.class_8710;

public class NameplateScreen extends class_437 {
   public static final int MAX_WIDTH = 122;
   private final NameplateBlockEntity be;
   private String message;
   private int frame;
   @Nullable
   private class_3728 nameField;
   private class_4185 button;

   public NameplateScreen(NameplateBlockEntity pSign) {
      this(pSign, SimLang.translate("nameplate.edit").component());
   }

   public NameplateScreen(NameplateBlockEntity pSign, class_2561 pTitle) {
      super(pTitle);
      this.be = pSign;
      this.message = pSign.getName();
   }

   protected void method_25426() {
      this.button = (class_4185)this.method_25429(
         class_4185.method_46430(class_5244.field_24334, button -> this.onDone())
            .method_46434(this.field_22789 / 2 - 100, this.field_22790 / 4 + 144, 200, 20)
            .method_46431()
      );
      this.nameField = new class_3728(
         () -> this.message,
         this::setMessage,
         class_3728.method_27550(this.field_22787),
         class_3728.method_27561(this.field_22787),
         string -> this.field_22787.field_1772.method_1727(string) <= 122
      );
   }

   private void setMessage(String s) {
      this.message = s;
   }

   public void method_25393() {
      this.frame++;
      if (!this.isValid()) {
         this.onDone();
      }
   }

   private boolean isValid() {
      return this.field_22787 != null
         && this.field_22787.field_1724 != null
         && !this.be.method_11015()
         && NameplateBlockEntity.canPlayerReach(this.be, this.field_22787.field_1724);
   }

   public boolean method_25404(int pKeyCode, int pScanCode, int pModifiers) {
      return pKeyCode != 264 && pKeyCode != 257 && pKeyCode != 335
         ? this.nameField.method_16202(pKeyCode) || super.method_25404(pKeyCode, pScanCode, pModifiers)
         : false;
   }

   public boolean method_25400(char pCodePoint, int pModifiers) {
      this.nameField.method_16199(pCodePoint);
      return true;
   }

   public void method_25394(class_332 gui, int pMouseX, int pMouseY, float pPartialTick) {
      class_308.method_24210();
      this.method_25420(gui, pMouseX, pMouseY, pPartialTick);
      gui.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 40, 16777215);
      this.renderSign(gui);
      class_308.method_24211();
      this.button.method_25394(gui, pMouseX, pMouseY, pPartialTick);
   }

   public void method_25419() {
      this.onDone();
   }

   public void method_25432() {
      VeilPacketManager.server().sendPacket(new class_8710[]{new NameplateChangeNamePacket(this.be.findController().method_11016(), this.message)});
   }

   public boolean method_25421() {
      return false;
   }

   protected void renderSignBackground(class_332 gui, class_2680 pState) {
      String color = ((NameplateBlock)pState.method_26204()).getColor().method_15434();
      class_4587 ps = gui.method_51448();
      ps.method_22903();
      float sy = 1.25F;
      ps.method_22905(1.25F, 1.25F, 1.0F);
      ps.method_22904(-56.0, 5.7, 0.0);
      gui.method_25290(Simulated.path("textures/block/nameplate/" + color + "_nameplate.png"), -8, -8, 0.0F, 12.0F, 16, 10, 32, 32);

      for (int i = 0; i < 6; i++) {
         ps.method_22904(16.0, 0.0, 0.0);
         gui.method_25290(Simulated.path("textures/block/nameplate/" + color + "_nameplate.png"), -8, -8, 8.0F, 12.0F, 16, 10, 32, 32);
      }

      ps.method_22904(16.0, 0.0, 0.0);
      gui.method_25290(Simulated.path("textures/block/nameplate/" + color + "_nameplate.png"), -8, -8, 16.0F, 12.0F, 16, 10, 32, 32);
      ps.method_22909();
   }

   protected void offsetSign(class_332 pGuiGraphics, class_2680 pState) {
      pGuiGraphics.method_51448().method_46416(this.field_22789 / 2.0F, this.field_22790 / 2.0F - 26.0F, 50.0F);
   }

   private void renderSign(class_332 pGuiGraphics) {
      class_4587 ps = pGuiGraphics.method_51448();
      ps.method_22903();
      class_2680 blockstate = this.be.method_11010();
      pGuiGraphics.method_51448().method_22903();
      this.offsetSign(pGuiGraphics, blockstate);
      float scale = 2.0F;
      ps.method_22905(2.0F, 2.0F, 2.0F);
      pGuiGraphics.method_51448().method_22903();
      this.renderSignBackground(pGuiGraphics, blockstate);
      pGuiGraphics.method_51448().method_22909();
      this.renderSignText(pGuiGraphics);
      pGuiGraphics.method_51448().method_22909();
      ps.method_22909();
   }

   private void renderSignText(class_332 pGuiGraphics) {
      int lineHeight = 8;
      pGuiGraphics.method_51448().method_46416(0.0F, 0.0F, 4.0F);
      int color = this.be.getDarkColor(this.be.getTextColor());
      boolean cursorFlash = this.frame / 6 % 2 == 0;
      int cursorPos = this.nameField.method_16201();
      int selectionPos = this.nameField.method_16203();
      if (this.message != null) {
         if (this.field_22793.method_1726()) {
            this.message = this.field_22793.method_1721(this.message);
         }

         int w = -this.field_22793.method_1727(this.message) / 2;
         pGuiGraphics.method_51433(this.field_22793, this.message, w, 0, color, false);
         if (cursorPos >= 0 && cursorFlash) {
            int l1 = this.field_22793.method_1727(this.message.substring(0, Math.max(Math.min(cursorPos, this.message.length()), 0)));
            int i2 = l1 - this.field_22793.method_1727(this.message) / 2;
            if (cursorPos >= this.message.length()) {
               pGuiGraphics.method_51433(this.field_22793, "_", i2, 0, color, false);
            }
         }
      }

      if (this.message != null && cursorPos >= 0) {
         int width = this.field_22793.method_1727(this.message.substring(0, Math.max(Math.min(cursorPos, this.message.length()), 0)));
         int cen = width - this.field_22793.method_1727(this.message) / 2;
         if (cursorFlash && cursorPos < this.message.length()) {
            pGuiGraphics.method_25294(cen, -1, cen + 1, 8, 0xFF000000 | color);
         }

         if (selectionPos != cursorPos) {
            int min = Math.min(cursorPos, selectionPos);
            int max = Math.max(cursorPos, selectionPos);
            int minWidth = this.field_22793.method_1727(this.message.substring(0, min)) - this.field_22793.method_1727(this.message) / 2;
            int maxWith = this.field_22793.method_1727(this.message.substring(0, max)) - this.field_22793.method_1727(this.message) / 2;
            int selMin = Math.min(minWidth, maxWith);
            int selMax = Math.max(minWidth, maxWith);
            pGuiGraphics.method_51739(class_1921.method_51786(), selMin, -1, selMax, 8, -16776961);
         }
      }
   }

   private void onDone() {
      this.field_22787.method_1507(null);
   }

   public static void setScreen(NameplateBlockEntity be) {
      if (be != null && NameplateBlockEntity.canPlayerReach(be, class_310.method_1551().field_1724)) {
         NameplateScreen screen = new NameplateScreen(be.findController());
         class_310.method_1551().method_1507(screen);
      }
   }
}
