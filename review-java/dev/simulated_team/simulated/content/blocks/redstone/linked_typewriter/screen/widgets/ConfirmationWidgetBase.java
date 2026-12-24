package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.widgets;

import com.simibubi.create.foundation.gui.widget.IconButton;
import java.util.List;
import net.createmod.catnip.gui.element.ScreenElement;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_5250;

public class ConfirmationWidgetBase extends IconButton {
   public boolean confirmation;
   public class_5250 message;

   public ConfirmationWidgetBase(int x, int y, ScreenElement icon) {
      super(x, y, icon);
   }

   public <T extends ConfirmationWidgetBase> T withMessage(class_5250 component) {
      this.message = component;
      return (T)this;
   }

   public void doRender(class_332 graphics, int mouseX, int mouseY, float partialTicks) {
      super.doRender(graphics, mouseX, mouseY, partialTicks);
      if (this.field_22762 && this.field_22764 && this.field_22763 && this.confirmation) {
         this.renderHoveredText(graphics, mouseX, mouseY);
      }
   }

   public void renderHoveredText(class_332 graphics, int mouseX, int mouseY) {
      graphics.method_51434(class_310.method_1551().field_1772, List.of(this.message.method_54663(16711680)), mouseX, mouseY);
   }

   protected boolean method_25361(double mouseX, double mouseY) {
      if (!this.method_25405(mouseX, mouseY)) {
         this.confirmation = false;
      }

      return super.method_25361(mouseX, mouseY);
   }

   public void method_25348(double mouseX, double mouseY) {
      if (this.confirmation) {
         this.runCallback(mouseX, mouseY);
         this.confirmation = false;
      } else {
         this.confirmation = true;
      }
   }
}
