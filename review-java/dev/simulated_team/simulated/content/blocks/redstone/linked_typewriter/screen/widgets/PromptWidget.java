package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.widgets;

import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.EntryModifierScreen;
import dev.simulated_team.simulated.data.SimLang;
import net.createmod.catnip.gui.widget.AbstractSimiWidget;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3675;

public class PromptWidget extends AbstractSimiWidget {
   private final EntryModifierScreen entryModifierScreen;
   protected boolean bindingActive = false;

   public PromptWidget(EntryModifierScreen entryModifierScreen, int x, int y, int width, int height) {
      super(x, y, width, height);
      this.entryModifierScreen = entryModifierScreen;
   }

   protected void doRender(class_332 graphics, int mouseX, int mouseY, float partialTicks) {
      super.doRender(graphics, mouseX, mouseY, partialTicks);
      if (this.entryModifierScreen.modifying && this.entryModifierScreen.psuedoEntry != null) {
         class_2561 displayName = class_3675.method_15985(this.entryModifierScreen.psuedoEntry.glfwKeyCode, -1).method_27445();
         if (this.bindingActive) {
            displayName = SimLang.translate("linked_typewriter.bind_screen_prompt").component();
         } else if (this.entryModifierScreen.psuedoEntry.glfwKeyCode == -1) {
            displayName = SimLang.translate("linked_typewriter.bind_new_key").component();
         }

         graphics.method_51448().method_46416(3.0F, 4.0F, 0.0F);
         graphics.method_51439(class_310.method_1551().field_1772, displayName, this.method_46426(), this.method_46427(), 16777215, true);
      }
   }

   public void method_25348(double mouseX, double mouseY) {
      super.method_25348(mouseX, mouseY);
      this.bindingActive ^= true;
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (this.bindingActive && this.entryModifierScreen.psuedoEntry != null) {
         this.entryModifierScreen.psuedoEntry.keyCode(keyCode);
         this.bindingActive = false;
         return true;
      } else {
         this.bindingActive = false;
         return super.method_25404(keyCode, scanCode, modifiers);
      }
   }
}
