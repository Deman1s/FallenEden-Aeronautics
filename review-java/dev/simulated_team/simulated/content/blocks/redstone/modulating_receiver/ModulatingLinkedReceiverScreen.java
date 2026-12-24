package dev.simulated_team.simulated.content.blocks.redstone.modulating_receiver;

import com.mojang.blaze3d.systems.RenderSystem;
import com.simibubi.create.foundation.gui.AllIcons;
import com.simibubi.create.foundation.gui.widget.IconButton;
import com.simibubi.create.foundation.gui.widget.ScrollInput;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimGUITextures;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.network.packets.ConfigureModulatingLinkedRecieverPacket;
import dev.simulated_team.simulated.util.SimColors;
import foundry.veil.api.network.VeilPacketManager;
import net.createmod.catnip.data.Iterate;
import net.createmod.catnip.gui.AbstractSimiScreen;
import net.createmod.catnip.gui.ScreenOpener;
import net.createmod.catnip.gui.element.GuiGameElement;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_8710;
import net.minecraft.class_293.class_5596;

public class ModulatingLinkedReceiverScreen extends AbstractSimiScreen {
   private final ModulatingLinkedReceiverBlockEntity be;
   private final SimGUITextures background;
   private IconButton confirmButton;
   private ScrollInput minScroll;
   private ScrollInput maxScroll;
   private int lastModification;

   public ModulatingLinkedReceiverScreen(ModulatingLinkedReceiverBlockEntity be) {
      super(SimLang.translate("gui.modulating_linked_receiver.title").component());
      this.be = be;
      this.background = SimGUITextures.MODULATINGLINK;
      this.lastModification = -1;
   }

   public static void open(ModulatingLinkedReceiverBlockEntity be) {
      ScreenOpener.open(new ModulatingLinkedReceiverScreen(be));
   }

   public boolean isThisBlock(class_2338 pos) {
      return this.be.method_11016().equals(pos);
   }

   protected void method_25426() {
      this.setWindowSize(this.background.width, this.background.height);
      this.setWindowOffset(-20, 0);
      super.method_25426();
      int x = this.guiLeft;
      int y = this.guiTop;
      this.confirmButton = new IconButton(x + this.background.width - 33, y + this.background.height - 24, AllIcons.I_CONFIRM);
      this.confirmButton.withCallback(() -> this.method_25419());
      this.method_37063(this.confirmButton);
      this.minScroll = new ScrollInput(x + 55, y + 47, 26, 16);
      this.maxScroll = new ScrollInput(x + 132, y + 47, 26, 16);
      this.minScroll.calling(value -> {
         this.be.minRange = value;
         this.be.maxRange = Math.max(this.be.maxRange, value);
         this.maxScroll.setState(this.be.maxRange);
         this.lastModification = 0;
      });
      this.maxScroll.calling(value -> {
         this.be.maxRange = value;
         this.be.minRange = Math.min(this.be.minRange, value);
         this.minScroll.setState(this.be.minRange);
         this.lastModification = 0;
      });
      this.minScroll
         .withRange(1, 257)
         .titled(SimLang.translate("gui.modulating_linked_receiver.minimum_range").component())
         .withShiftStep(10)
         .setState(this.be.minRange)
         .onChanged();
      this.maxScroll
         .withRange(1, 257)
         .titled(SimLang.translate("gui.modulating_linked_receiver.minimum_range").component())
         .withShiftStep(10)
         .setState(this.be.maxRange)
         .onChanged();
      this.addRenderableWidgets(new ScrollInput[]{this.minScroll});
      this.addRenderableWidgets(new ScrollInput[]{this.maxScroll});
   }

   public static int distanceGuiOffset(float value, float maxValue, float width, float smoothing) {
      return Math.round(width * (value - 1.0F) * (smoothing + maxValue - 1.0F) / ((maxValue - 1.0F) * (smoothing + value - 1.0F)));
   }

   protected void renderWindow(class_332 graphics, int mouseX, int mouseY, float partialTicks) {
      int x = this.guiLeft;
      int y = this.guiTop;
      class_4587 ms = graphics.method_51448();
      this.background.render(graphics, x, y);
      graphics.method_51439(
         this.field_22793,
         this.field_22785,
         x + (this.background.width - 8) / 2 - this.field_22793.method_27525(this.field_22785) / 2,
         y + 4,
         SimColors.TITLE_DARK_RED,
         false
      );
      int currentX = 22;
      this.label(graphics, currentX, 25, SimLang.translate("gui.modulating_linked_receiver.min").component());
      String text = Integer.toString(this.be.minRange);
      int stringWidth = this.field_22793.method_1727(text);
      this.label(graphics, currentX + 34 + (12 - stringWidth / 2), 25, class_2561.method_43470(text));
      currentX += 77;
      this.label(graphics, currentX, 25, SimLang.translate("gui.modulating_linked_receiver.max").component());
      text = Integer.toString(this.be.maxRange);
      stringWidth = this.field_22793.method_1727(text);
      this.label(graphics, currentX + 34 + (12 - stringWidth / 2), 25, class_2561.method_43470(text));
      int bandStart = 37;
      int bandEnd = 156;
      int bandWidth = 119;
      float smoothing = 20.0F;
      float maxDistance = 256.0F;
      int minPos = 37 + distanceGuiOffset(this.be.minRange, 256.0F, 119.0F, 20.0F);
      int maxPos = 37 + distanceGuiOffset(this.be.maxRange, 256.0F, 119.0F, 20.0F);
      SimGUITextures sprite = SimGUITextures.MODULATINGLINK_POWERED_LANE;
      sprite.bind();
      graphics.method_25302(sprite.location, x + 37 + 1, y + 25, sprite.startX, sprite.startY, minPos - 37, sprite.height);
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      RenderSystem.setShader(class_757::method_34543);
      class_289 tesselator = class_289.method_1348();
      class_287 bufferbuilder = tesselator.method_60827(class_5596.field_27382, class_290.field_1575);
      float imageSize = 256.0F;
      float uvx1 = (sprite.startX + minPos - 37) / 256.0F;
      float uvx2 = (sprite.startX + maxPos - 37) / 256.0F;
      float uvy1 = sprite.startY / 256.0F;
      float uvy2 = (sprite.startY + sprite.height) / 256.0F;
      float px1 = x + minPos;
      float px2 = x + maxPos;
      float py1 = y + 25;
      float py2 = y + 25 + sprite.height;
      bufferbuilder.method_22918(ms.method_23760().method_23761(), px2, py1, 0.0F).method_22913(uvx2, uvy1).method_22915(1.0F, 1.0F, 1.0F, 0.0F);
      bufferbuilder.method_22918(ms.method_23760().method_23761(), px1, py1, 0.0F).method_22913(uvx1, uvy1).method_22915(1.0F, 1.0F, 1.0F, 1.0F);
      bufferbuilder.method_22918(ms.method_23760().method_23761(), px1, py2, 0.0F).method_22913(uvx1, uvy2).method_22915(1.0F, 1.0F, 1.0F, 1.0F);
      bufferbuilder.method_22918(ms.method_23760().method_23761(), px2, py2, 0.0F).method_22913(uvx2, uvy2).method_22915(1.0F, 1.0F, 1.0F, 0.0F);
      class_286.method_43433(bufferbuilder.method_60800());
      RenderSystem.disableBlend();
      SimGUITextures.MODULATINGLINK_MARKER.render(graphics, x + minPos, y + 23);
      SimGUITextures.MODULATINGLINK_MARKER.render(graphics, x + maxPos, y + 23);
      if (this.be.getClientDistance(partialTicks) < ModulatingLinkedReceiverBlockEntity.RANGE_LIMIT) {
         int sourcePos = 37 + distanceGuiOffset((float)this.be.getClientDistance(partialTicks), 256.0F, 119.0F, 20.0F);
         SimGUITextures.MODULATINGLINK_TARGET.render(graphics, x + sourcePos, y + 16);
      }

      float minPos2 = 5.5F * ((this.be.minRange - 1) * 275.0F) / (255.0F * (20.0F + this.be.minRange - 1.0F));
      float maxPos2 = 5.5F * ((this.be.maxRange - 1) * 275.0F) / (255.0F * (20.0F + this.be.maxRange - 1.0F));

      for (boolean bottom : Iterate.trueAndFalse) {
         TransformStack<PoseTransformStack> msr = TransformStack.of(ms);
         ((PoseTransformStack)((PoseTransformStack)((PoseTransformStack)msr.pushPose())
                  .translate(x + this.background.width + 4, y + this.background.height + 4, 100.0F)
                  .scale(40.0F))
               .rotateXDegrees(-22.0F))
            .rotateYDegrees(63.0F);
         if (!bottom) {
            msr.translate(0.0, -0.03125, 0.0);
         }

         msr.translate(0.0, -(bottom ? minPos2 : maxPos2) / 16.0, 0.0);
         GuiGameElement.of(SimPartialModels.MODULATING_RECEIVER_PLATE).render(graphics);
         msr.popPose();
      }

      ms.method_22903();
      TransformStack<PoseTransformStack> msr = TransformStack.of(ms);
      ((PoseTransformStack)((PoseTransformStack)((PoseTransformStack)msr.pushPose())
               .translate(x + this.background.width + 4, y + this.background.height + 4, 100.0F)
               .scale(40.0F))
            .rotateXDegrees(-22.0F))
         .rotateYDegrees(63.0F);
      GuiGameElement.of((class_2680)this.be.method_11010().method_11657(ModulatingLinkedReceiverBlock.field_10927, class_2350.field_11036)).render(graphics);
      msr.popPose();
   }

   private void label(class_332 graphics, int x, int y, class_2561 text) {
      graphics.method_27535(this.field_22793, text, this.guiLeft + x, this.guiTop + 26 + y, 16777198);
   }

   public void method_25393() {
      super.method_25393();
      if (this.lastModification >= 0) {
         this.lastModification++;
      }

      if (this.lastModification >= 20) {
         this.lastModification = -1;
         this.send();
      }
   }

   public void method_25432() {
      this.send();
   }

   protected void send() {
      VeilPacketManager.server()
         .sendPacket(
            new class_8710[]{new ConfigureModulatingLinkedRecieverPacket(this.be.method_11016(), this.minScroll.getState(), this.maxScroll.getState())}
         );
   }
}
