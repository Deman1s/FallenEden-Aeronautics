package dev.simulated_team.simulated.content.entities.diagram.screen;

import dev.simulated_team.simulated.index.SimGUITextures;
import dev.simulated_team.simulated.index.SimSoundEvents;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.minecraft.class_1109;
import net.minecraft.class_1144;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_5348;
import net.minecraft.class_6382;

public class DiagramButton extends class_339 {
   private SimGUITextures texture;
   private final Runnable onClick;
   private Supplier<class_2561> diagramTooltip;
   private BooleanSupplier iconSwitch;

   public DiagramButton(SimGUITextures texture, int x, int y, class_2561 message, Runnable onClick) {
      super(x, y, texture.width, texture.height, message);
      this.texture = texture;
      this.onClick = onClick;
      this.iconSwitch = this::method_49606;
   }

   public void method_25348(double mouseX, double mouseY) {
      super.method_25348(mouseX, mouseY);
      this.onClick.run();
   }

   public void setTexture(SimGUITextures texture) {
      this.texture = texture;
   }

   public SimGUITextures getTexture() {
      return this.texture;
   }

   protected void method_48579(class_332 guiGraphics, int mouseX, int mouseY, float partialTicks) {
      this.texture
         .render(
            guiGraphics,
            this.method_46426() - 1,
            this.method_46427() - 1,
            !this.method_49606() && !this.iconSwitch.getAsBoolean() ? DiagramScreen.DULL_BUTTON_COLOR : DiagramScreen.BUTTON_COLOR
         );
      if (this.diagramTooltip != null && this.method_49606()) {
         List<class_5348> lines = List.of((class_5348)this.diagramTooltip.get());
         DiagramScreen.renderTooltip(guiGraphics, mouseX, mouseY, lines);
      }
   }

   public void method_25354(class_1144 handler) {
      handler.method_4873(class_1109.method_4758(SimSoundEvents.DIAGRAM_TAP.event(), 1.0F));
   }

   protected void method_47399(class_6382 narrationElementOutput) {
   }

   public DiagramButton setDiagramTooltip(Supplier<class_2561> diagramTooltip) {
      this.diagramTooltip = diagramTooltip;
      return this;
   }

   public DiagramButton setIconSwitch(BooleanSupplier switcher) {
      this.iconSwitch = switcher;
      return this;
   }
}
