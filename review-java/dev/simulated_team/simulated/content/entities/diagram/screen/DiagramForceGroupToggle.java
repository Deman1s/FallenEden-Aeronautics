package dev.simulated_team.simulated.content.entities.diagram.screen;

import dev.ryanhcode.sable.api.physics.force.ForceGroup;
import dev.ryanhcode.sable.api.physics.force.ForceGroups;
import dev.ryanhcode.sable.api.physics.force.QueuedForceGroup.PointForce;
import dev.simulated_team.simulated.index.SimGUITextures;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.network.packets.contraption_diagram.DiagramDataPacket;
import java.util.List;
import javax.annotation.Nullable;
import net.createmod.catnip.theme.Color;
import net.minecraft.class_1109;
import net.minecraft.class_1144;
import net.minecraft.class_124;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_4587;
import net.minecraft.class_5250;
import net.minecraft.class_6381;
import net.minecraft.class_6382;

public class DiagramForceGroupToggle extends class_339 {
   private final class_2960 groupId;
   private final ForceGroup group;
   private final DiagramScreen diagramScreen;
   private int forceCount;

   public DiagramForceGroupToggle(DiagramScreen diagramScreen, ForceGroup forceGroup, int x, int y) {
      super(x, y, 90, 10, forceGroup.name());
      this.groupId = ForceGroups.REGISTRY.method_10221(forceGroup);
      this.diagramScreen = diagramScreen;
      this.group = forceGroup;
   }

   private boolean isEnabled() {
      return this.diagramScreen.config.enabledForceGroups().contains(this.groupId);
   }

   private void toggleActive() {
      if (this.isEnabled()) {
         this.diagramScreen.config.enabledForceGroups().remove(this.groupId);
      } else {
         this.diagramScreen.config.enabledForceGroups().add(this.groupId);
      }

      this.diagramScreen.setConfigDirty();
   }

   public void updateForceState(@Nullable DiagramDataPacket serverData) {
      if (serverData == null) {
         this.forceCount = 0;
      } else {
         List<PointForce> forces = serverData.forces().get(this.group);
         this.forceCount = forces != null ? forces.size() : 0;
      }
   }

   public void method_25348(double mouseX, double mouseY) {
      super.method_25348(mouseX, mouseY);
      this.toggleActive();
   }

   public void renderTab(class_332 guiGraphics, int mouseX, int mouseY, float partialTicks) {
      boolean isEnabled = this.isEnabled();
      int groupColor = this.isEnabled() ? 0xFF000000 | this.group.color() : -5592406;
      class_4587 ps = guiGraphics.method_51448();
      ps.method_22903();
      float paperOffset = this.diagramScreen.getPaperOffset(partialTicks);
      ps.method_46416(DiagramScreen.MAX_PAPER_OFFSET - paperOffset, 1.0F, 0.0F);
      float tabHide = 1.0F - this.diagramScreen.getTabOffset(partialTicks);
      tabHide *= 9.0F;
      if (!isEnabled) {
         tabHide = Math.max(tabHide, 3.0F);
      }

      ps.method_46416(tabHide, 0.0F, 0.0F);
      SimGUITextures.DIAGRAM_TAB.render(guiGraphics, this.method_46426() - 1, this.method_46427() - 1, new Color(groupColor));
      ps.method_22909();
   }

   protected void method_48579(class_332 guiGraphics, int mouseX, int mouseY, float partialTicks) {
      class_327 font = class_310.method_1551().field_1772;
      boolean isEnabled = this.isEnabled();
      int groupColor = 0xFF000000 | this.group.color();
      class_4587 ps = guiGraphics.method_51448();
      ps.method_22903();
      float paperOffset = this.diagramScreen.getPaperOffset(partialTicks);
      ps.method_46416(DiagramScreen.MAX_PAPER_OFFSET - paperOffset, 1.0F, 0.0F);
      ps.method_22904(this.method_46426() + 18, this.method_46427() + 1, 0.0);
      ps.method_22905(0.75F, 0.75F, 0.0F);
      class_5250 name = class_5250.method_43477(this.group.name().method_10851());
      if (isEnabled) {
         guiGraphics.method_51439(font, name, 1, 1, -1910333, false);
         guiGraphics.method_51439(font, name, 0, 0, groupColor, false);
      } else {
         name.method_27692(class_124.field_1055);
         guiGraphics.method_51439(font, name, 0, 0, -1431655766, false);
      }

      if (this.forceCount > 0) {
         String forceCountText = String.valueOf(this.forceCount);
         int x = 95 - font.method_1727(forceCountText);
         if (isEnabled) {
            guiGraphics.method_51433(font, forceCountText, x + 1, 1, -1910333, false);
            guiGraphics.method_51433(font, forceCountText, x, 0, groupColor, false);
         } else {
            guiGraphics.method_51433(font, forceCountText, x, 0, -1431655766, false);
         }
      }

      ps.method_22909();
   }

   public void method_25354(class_1144 handler) {
      if (this.isEnabled()) {
         handler.method_4873(class_1109.method_4758(SimSoundEvents.DIAGRAM_ERASE.event(), 1.0F));
      } else {
         handler.method_4873(class_1109.method_4758(SimSoundEvents.DIAGRAM_CHECKMARK.event(), 1.0F));
      }
   }

   protected void method_47399(class_6382 narrationElementOutput) {
      narrationElementOutput.method_37034(class_6381.field_33788, this.method_25369());
   }
}
