package dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen;

import com.google.common.collect.ImmutableList;
import com.simibubi.create.foundation.gui.AllIcons;
import com.simibubi.create.foundation.gui.menu.AbstractSimiContainerScreen;
import com.simibubi.create.foundation.gui.widget.IconButton;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterBlock;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterBlockEntity;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterEntries;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterInteractionHandler;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.widgets.ConfirmationWidgetBase;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen.widgets.KeyWidget;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimGUITextures;
import dev.simulated_team.simulated.index.SimIcons;
import dev.simulated_team.simulated.network.packets.linked_typewriter.TypewriterDisconnectUser;
import dev.simulated_team.simulated.network.packets.linked_typewriter.TypewriterKeySavePacket;
import dev.simulated_team.simulated.util.SimColors;
import foundry.veil.api.network.VeilPacketManager;
import java.util.ArrayList;
import java.util.List;
import net.createmod.catnip.gui.element.GuiGameElement;
import net.createmod.catnip.gui.element.ScreenElement;
import net.minecraft.class_1661;
import net.minecraft.class_2350;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_364;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_6379;
import net.minecraft.class_768;
import net.minecraft.class_8710;
import org.joml.Vector2i;

public class LinkedTypewriterScreen extends AbstractSimiContainerScreen<LinkedTypewriterMenuCommon> {
   public final LinkedTypewriterBlockEntity clientBe;
   private final LinkedTypewriterEntries newEntries;
   private final KeyEditorScreen keyEditorScreen;
   public final EntryModifierScreen modifier;
   private List<class_768> extraAreasMain;
   private final List<class_768> emptyExtraAreas = List.of();
   protected SimGUITextures backgroundMain;
   protected SimGUITextures backgroundBind;
   private IconButton mainScreenConfirm;
   public ConfirmationWidgetBase mainScreenResetAll;
   private IconButton mainScreenEditBinding;
   private boolean confirmingReset;
   private LinkedTypewriterScreen.KeyRow firstKeyRow;
   private LinkedTypewriterScreen.KeyRow secondKeyRow;
   private LinkedTypewriterScreen.KeyRow thirdKeyRow;
   private LinkedTypewriterScreen.KeyRow fourthKeyRow;
   private LinkedTypewriterScreen.KeyRow fifthKeyRow;
   private final List<LinkedTypewriterScreen.KeyRow> allKeys = new ArrayList<>();

   public LinkedTypewriterScreen(LinkedTypewriterMenuCommon container, class_1661 inv, class_2561 title) {
      super(container, inv, title);
      this.clientBe = (LinkedTypewriterBlockEntity)container.contentHolder;
      this.newEntries = new LinkedTypewriterEntries();
      this.newEntries.addAll(this.clientBe.getTypewriterEntries().getKeyMap());
      this.keyEditorScreen = new KeyEditorScreen(this);
      this.modifier = new EntryModifierScreen(this);
   }

   protected void method_25426() {
      this.backgroundMain = SimGUITextures.LINKED_TYPEWRITER_MAIN;
      this.backgroundBind = SimGUITextures.LINKED_TYPEWRITER_BIND;
      this.setWindowSize(this.backgroundMain.width, this.backgroundMain.height);
      super.method_25426();
      this.rebuildExtraAreas();
      Vector2i pos = new Vector2i(145, 102);
      int spacing = 8;
      this.firstKeyRow = new LinkedTypewriterScreen.KeyRow(pos.x(), pos.y(), this.clientBe);
      this.secondKeyRow = new LinkedTypewriterScreen.KeyRow(pos.x(), pos.y() + 8, this.clientBe);
      this.thirdKeyRow = new LinkedTypewriterScreen.KeyRow(pos.x(), pos.y() + 16, this.clientBe);
      this.fourthKeyRow = new LinkedTypewriterScreen.KeyRow(pos.x(), pos.y() + 24, this.clientBe);
      this.fifthKeyRow = new LinkedTypewriterScreen.KeyRow(pos.x(), pos.y() + 32, this.clientBe);
      this.setRows();
      this.modifier.init();
      this.mainScreenResetAll = (ConfirmationWidgetBase)new ConfirmationWidgetBase(
            this.getLeftPos() + 8, this.getTopPos() + this.backgroundMain.height - 24, AllIcons.I_TRASH
         )
         .<ConfirmationWidgetBase>withMessage(SimLang.translate("linked_typewriter.confirm_delete_all").component())
         .withCallback(() -> this.sendNewKeys(true));
      this.mainScreenConfirm = (IconButton)new IconButton(
            this.getLeftPos() + this.backgroundMain.width - 33, this.getTopPos() + this.backgroundMain.height - 24, AllIcons.I_CONFIRM
         )
         .withCallback(this::method_25419);
      this.mainScreenEditBinding = (IconButton)new IconButton(
            this.getLeftPos() + this.backgroundMain.width - 62, this.getTopPos() + this.backgroundMain.height - 24, SimIcons.HAMBURGER
         )
         .withCallback(() -> this.switchScreen(true));
      this.method_25429(this.mainScreenResetAll);
      this.method_25429(this.mainScreenConfirm);
      this.method_25429(this.mainScreenEditBinding);

      for (LinkedTypewriterScreen.KeyRow keyRow : this.allKeys) {
         for (KeyWidget kwid : keyRow) {
            this.method_25429(kwid);
         }
      }
   }

   protected void method_41843() {
      this.method_48267();
      this.rescaleWindow();
      this.keyEditorScreen.resetPositions();
      this.modifier.resetXYPositions();
      this.method_56131();
   }

   private void rebuildExtraAreas() {
      this.extraAreasMain = ImmutableList.of(this.getTypewriterBlockRect());
   }

   public class_768 getTypewriterBlockRect() {
      return new class_768(this.field_2776 + this.backgroundMain.width - 30, this.field_2800 + this.backgroundMain.height - 30, 94, 94);
   }

   public void rescaleWindow() {
      this.field_2776 = (this.field_22789 - this.field_2792) / 2;
      this.field_2800 = (this.field_22790 - this.field_2779) / 2;
      this.backgroundMain = SimGUITextures.LINKED_TYPEWRITER_MAIN;
      this.backgroundBind = SimGUITextures.LINKED_TYPEWRITER_BIND;
      this.setWindowSize(this.backgroundMain.width, this.backgroundMain.height);
      this.rebuildExtraAreas();
      int widgetHeight = this.getTopPos() + this.backgroundMain.height - 24;
      this.mainScreenConfirm.method_46421(this.getLeftPos() + this.backgroundMain.width - 33);
      this.mainScreenConfirm.method_46419(widgetHeight);
      this.mainScreenEditBinding.method_46421(this.getLeftPos() + this.backgroundMain.width - 62);
      this.mainScreenEditBinding.method_46419(widgetHeight);
   }

   public void switchScreen(boolean subScreen) {
      this.method_37067();
      if (subScreen) {
         this.keyEditorScreen.startEditing();
      } else {
         this.keyEditorScreen.endEditing();

         for (LinkedTypewriterScreen.KeyRow keyRow : this.allKeys) {
            for (KeyWidget kwid : keyRow) {
               this.method_25429(kwid);
            }
         }

         this.method_25429(this.mainScreenResetAll);
         this.mainScreenResetAll.confirmation = false;
         this.mainScreenResetAll.method_46421(this.getLeftPos() + 8);
         this.mainScreenResetAll.method_46419(this.getTopPos() + this.backgroundMain.height - 24);
         this.method_25429(this.mainScreenConfirm);
         this.method_25429(this.mainScreenEditBinding);
      }
   }

   public <T extends class_364 & class_6379> T method_25429(T listener) {
      return (T)super.method_25429(listener);
   }

   public void method_37066(class_364 listener) {
      super.method_37066(listener);
   }

   public void method_25419() {
      if (this.modifier.psuedoEntry != null) {
         this.modifier.psuedoEntry.finishModifications();
      }

      this.sendNewKeys(false);
      LinkedTypewriterInteractionHandler.setMode(LinkedTypewriterInteractionHandler.Mode.IDLE);
      LinkedTypewriterInteractionHandler.associateTypewriter(null);
      VeilPacketManager.server().sendPacket(new class_8710[]{new TypewriterDisconnectUser(this.clientBe.method_11016())});
      super.method_25419();
   }

   public void sendNewKeys(boolean clearServer) {
      if (clearServer) {
         this.newEntries.clearAll();
      }

      VeilPacketManager.server().sendPacket(new class_8710[]{new TypewriterKeySavePacket(this.newEntries, this.clientBe.method_11016(), clearServer)});
   }

   public boolean method_25401(double mouseX, double mouseY, double scrollX, double scrollY) {
      if (this.keyEditorScreen.active && !this.modifier.modifying) {
         this.keyEditorScreen.shiftEntries(scrollY > 0.0);
      }

      return super.method_25401(mouseX, mouseY, scrollX, scrollY);
   }

   protected void method_37432() {
      super.method_37432();
      if (this.keyEditorScreen.active) {
         this.keyEditorScreen.tick();
      }
   }

   public void method_25394(class_332 guiGraphics, int mouseX, int mouseY, float pt) {
      class_4587 ps = guiGraphics.method_51448();
      ps.method_22903();
      ps.method_46416(0.0F, 0.0F, -1.0F);
      super.method_25394(guiGraphics, mouseX, mouseY, pt);
      if (this.field_2787 != null && this.field_2787.method_7682() && this.field_2787.method_7681()) {
         guiGraphics.method_51446(this.field_22793, this.field_2787.method_7677(), mouseX, mouseY);
      }

      ps.method_22903();
      if (this.keyEditorScreen.active) {
         this.keyEditorScreen.render(guiGraphics, mouseX, mouseY, pt, ps);
      }

      ps.method_22909();
      ps.method_22909();
   }

   protected void renderForeground(class_332 graphics, int mouseX, int mouseY, float partialTicks) {
      class_4587 ps = graphics.method_51448();
      ps.method_22903();
      if (this.modifier.modifying) {
         ps.method_46416(0.0F, 0.0F, 200.0F);
         this.modifier.render(graphics, mouseX, mouseY, partialTicks, ps);
      }

      ps.method_22909();
   }

   protected void method_2389(class_332 guiGraphics, float pt, int mx, int my) {
      int titleX = this.backgroundMain.width / 2 - class_310.method_1551().field_1772.method_27525(this.method_25440()) / 2;
      if (!this.keyEditorScreen.active) {
         this.backgroundMain.render(guiGraphics, this.getLeftPos(), this.getTopPos());
         guiGraphics.method_51439(
            class_310.method_1551().field_1772, this.method_25440(), this.getLeftPos() + titleX, this.getTopPos() + 4, SimColors.TITLE_DARK_RED, false
         );
         int x = this.field_2776;
         int y = this.field_2800;
         int rx = x + 8;
         int ry = y + 21;
         if (!this.modifier.modifying) {
            this.renderTypeWriter(guiGraphics, x, y);
         }

         int i = 0;

         for (LinkedTypewriterScreen.KeyRow keyRow : this.allKeys) {
            keyRow.render(guiGraphics, rx, ry + i * 14, mx, my, pt, true);
            i++;
         }

         this.mainScreenResetAll.method_25394(guiGraphics, mx, my, pt);
         this.mainScreenConfirm.method_25394(guiGraphics, mx, my, pt);
         this.mainScreenEditBinding.method_25394(guiGraphics, mx, my, pt);
      } else {
         this.keyEditorScreen.renderBG(guiGraphics, pt, mx, my);
      }

      if (this.modifier.modifying) {
         this.modifier.renderBG(guiGraphics);
      }
   }

   private void renderTypeWriter(class_332 graphics, int x, int y) {
      class_4587 ps = graphics.method_51448();
      TransformStack<PoseTransformStack> msr = TransformStack.of(ps);
      ps.method_22903();
      ((PoseTransformStack)((PoseTransformStack)((PoseTransformStack)msr.pushPose())
               .translate(x + this.backgroundMain.width + 4, y + this.backgroundMain.height + 4, 100.0F)
               .scale(40.0F))
            .rotateXDegrees(-22.0F))
         .rotateYDegrees(63.0F);
      GuiGameElement.of((class_2680)this.clientBe.method_11010().method_11657(LinkedTypewriterBlock.HORIZONTAL_FACING, class_2350.field_11039))
         .render(graphics);
      msr.scale(-1.0F);
      msr.translate(-1.0F, 0.0F, -1.0F);
      msr.rotateCentered((float) (-Math.PI / 2), class_2350.field_11036);
      float yRot = ((class_2350)this.clientBe.method_11010().method_11654(LinkedTypewriterBlock.field_11177)).method_10153().method_10144();
      msr.rotateCentered((float)Math.toRadians(yRot), class_2350.field_11036);
      class_310.method_1551().method_31975().method_23077(this.clientBe, ps, graphics.method_51450(), 255, class_4608.field_21444);
      msr.popPose();
      ps.method_22909();
   }

   private void switchStates(boolean newState) {
      for (LinkedTypewriterScreen.KeyRow allKey : this.allKeys) {
         for (KeyWidget key : allKey) {
            key.setActive(newState);
         }
      }

      this.mainScreenEditBinding.field_22763 = newState;
      this.mainScreenResetAll.field_22763 = newState;
      this.mainScreenConfirm.field_22763 = newState;
   }

   public boolean method_25402(double pMouseX, double pMouseY, int pButton) {
      int x = this.field_2776;
      int y = this.field_2800;
      if (this.confirmingReset
         && (!(pMouseX > x + 8) || !(pMouseX < x + 26) || !(pMouseY > y + this.backgroundMain.height - 24) || !(pMouseY < y + this.backgroundMain.height - 6))) {
         this.confirmingReset = false;
      }

      return super.method_25402(pMouseX, pMouseY, pButton);
   }

   public LinkedTypewriterEntries getNewEntries() {
      return this.newEntries;
   }

   public List<class_768> getExtraAreas() {
      return !this.keyEditorScreen.active && !this.modifier.modifying ? this.extraAreasMain : this.emptyExtraAreas;
   }

   public int getTopPos() {
      return this.field_2800;
   }

   public int getLeftPos() {
      return this.field_2776;
   }

   public void setRows() {
      int standardLength = 14;
      this.firstKeyRow.add(14, 96, null);
      this.firstKeyRow.add(14, 49, null);
      this.firstKeyRow.add(14, 50, null);
      this.firstKeyRow.add(14, 51, null);
      this.firstKeyRow.add(14, 52, null);
      this.firstKeyRow.add(14, 53, null);
      this.firstKeyRow.add(14, 54, null);
      this.firstKeyRow.add(14, 55, null);
      this.firstKeyRow.add(14, 56, null);
      this.firstKeyRow.add(14, 57, null);
      this.firstKeyRow.add(14, 48, null);
      this.firstKeyRow.add(14, 45, null);
      this.firstKeyRow.add(14, 61, null);
      this.firstKeyRow.add(26, 259, null);
      this.firstKeyRow.add(14, 261, null);
      this.secondKeyRow.add(20, 258, null);
      this.secondKeyRow.add(14, 81, null);
      this.secondKeyRow.add(14, 87, null);
      this.secondKeyRow.add(14, 69, null);
      this.secondKeyRow.add(14, 82, null);
      this.secondKeyRow.add(14, 84, null);
      this.secondKeyRow.add(14, 89, null);
      this.secondKeyRow.add(14, 85, null);
      this.secondKeyRow.add(14, 73, null);
      this.secondKeyRow.add(14, 79, null);
      this.secondKeyRow.add(14, 80, null);
      this.secondKeyRow.add(14, 91, null);
      this.secondKeyRow.add(14, 93, null);
      this.secondKeyRow.add(20, 92, null);
      this.secondKeyRow.add(14, 266, null);
      this.thirdKeyRow.add(26, 280, null);
      this.thirdKeyRow.add(14, 65, null);
      this.thirdKeyRow.add(14, 83, null);
      this.thirdKeyRow.add(14, 68, null);
      this.thirdKeyRow.add(14, 70, null);
      this.thirdKeyRow.add(14, 71, null);
      this.thirdKeyRow.add(14, 72, null);
      this.thirdKeyRow.add(14, 74, null);
      this.thirdKeyRow.add(14, 75, null);
      this.thirdKeyRow.add(14, 76, null);
      this.thirdKeyRow.add(14, 59, null);
      this.thirdKeyRow.add(14, 39, null);
      this.thirdKeyRow.add(28, 257, null);
      this.thirdKeyRow.add(14, 267, null);
      this.fourthKeyRow.add(32, 340, null);
      this.fourthKeyRow.add(14, 90, null);
      this.fourthKeyRow.add(14, 88, null);
      this.fourthKeyRow.add(14, 67, null);
      this.fourthKeyRow.add(14, 86, null);
      this.fourthKeyRow.add(14, 66, null);
      this.fourthKeyRow.add(14, 78, null);
      this.fourthKeyRow.add(14, 77, null);
      this.fourthKeyRow.add(14, 44, null);
      this.fourthKeyRow.add(14, 46, null);
      this.fourthKeyRow.add(14, 47, null);
      this.fourthKeyRow.add(22, 344, null);
      this.fourthKeyRow.add(14, 265, SimIcons.KEY_ARROW_UP);
      this.fourthKeyRow.add(14, 269, null);
      this.fifthKeyRow.add(18, 341, null);
      this.fifthKeyRow.add(14, 343, null);
      this.fifthKeyRow.add(14, 342, null);
      this.fifthKeyRow.add(88, 32, null);
      this.fifthKeyRow.add(14, 346, null);
      this.fifthKeyRow.add(14, 348, null);
      this.fifthKeyRow.add(18, 345, null);
      this.fifthKeyRow.add(14, 263, SimIcons.KEY_ARROW_LEFT);
      this.fifthKeyRow.add(14, 264, SimIcons.KEY_ARROW_DOWN);
      this.fifthKeyRow.add(14, 262, SimIcons.KEY_ARROW_RIGHT);
      this.allKeys.clear();
      this.allKeys.add(this.firstKeyRow);
      this.allKeys.add(this.secondKeyRow);
      this.allKeys.add(this.thirdKeyRow);
      this.allKeys.add(this.fourthKeyRow);
      this.allKeys.add(this.fifthKeyRow);
   }

   private class KeyRow extends ArrayList<KeyWidget> {
      Vector2i pos;
      LinkedTypewriterBlockEntity be;

      public KeyRow(final int x, final int y, final LinkedTypewriterBlockEntity be) {
         this.pos = new Vector2i(x, y);
         this.be = be;
      }

      public void add(int length, int glfwKey, ScreenElement icon) {
         KeyWidget kWid = new KeyWidget(2, 2, length, glfwKey, icon, LinkedTypewriterScreen.this);
         kWid.withCallback(() -> {
            LinkedTypewriterScreen.this.switchStates(false);
            LinkedTypewriterScreen.this.modifier.startModifying(LinkedTypewriterScreen.this.newEntries.getEntry(glfwKey), newEntry -> {
               LinkedTypewriterScreen.this.switchStates(true);
               if (newEntry != null) {
                  LinkedTypewriterScreen.this.getNewEntries().setKey(newEntry.glfwKeyCode, newEntry);
               }
            }).keyCode(glfwKey);
         });
         this.add(kWid);
      }

      public void render(class_332 guiGraphics, int x, int y, int mouseX, int mouseY, float pt, boolean keyboardActive) {
         int length = 0;

         for (KeyWidget key : this) {
            key.render(guiGraphics, x + length, y, mouseX, mouseY, pt, keyboardActive);
            length += key.method_25368();
         }
      }
   }
}
