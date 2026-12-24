package dev.simulated_team.simulated.content.blocks.altitude_sensor;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimGUITextures;
import dev.simulated_team.simulated.network.packets.ConfigureAltitudeSensorPacket;
import dev.simulated_team.simulated.util.SimColors;
import foundry.veil.api.network.VeilPacketManager;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.animation.LerpedFloat.Chaser;
import net.createmod.catnip.gui.AbstractSimiScreen;
import net.createmod.catnip.gui.ScreenOpener;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_8710;
import net.minecraft.class_293.class_5596;

public class AltitudeSensorScreen extends AbstractSimiScreen {
   private static final SimGUITextures BACKGROUND = SimGUITextures.ALTITUDE_SENSOR;
   private static final SimGUITextures BAR = SimGUITextures.ALTITUDE_SENSOR_BAR_LIT;
   private static final SimGUITextures GRABBY = SimGUITextures.ALTITUDE_SENSOR_GRABBY_THING;
   private final AltitudeSensorBlockEntity blockEntity;
   private final LerpedFloat visualHighSignal;
   private final LerpedFloat visualLowSignal;
   private final float lerpSpeed = 0.85F;
   private final int barCenterWidth = 8;
   private final int barWidth = 13;
   private final int barHeight = 200;
   private int barLeft = this.guiLeft + 3;
   private int barTop = this.guiTop + 3;
   private int rightBarLeft = this.guiLeft + 28;
   private int soundStep;
   private int ticksOpen;
   private float highSignal;
   private float lowSignal;
   boolean dragging;
   boolean draggingLeft;
   boolean draggingRight;

   public AltitudeSensorScreen(AltitudeSensorBlockEntity blockEntity) {
      super(SimLang.translate("gui.altitude_sensor.title").component());
      this.blockEntity = blockEntity;
      this.highSignal = blockEntity.highSignal;
      this.lowSignal = blockEntity.lowSignal;
      this.visualHighSignal = LerpedFloat.linear().startWithValue(this.highSignal);
      this.visualLowSignal = LerpedFloat.linear().startWithValue(this.lowSignal);
   }

   public static void open(AltitudeSensorBlockEntity blockEntity) {
      ScreenOpener.open(new AltitudeSensorScreen(blockEntity));
   }

   protected void method_25426() {
      super.method_25426();
      this.guiLeft = this.guiLeft - BACKGROUND.width / 2;
      this.guiTop = this.guiTop - BACKGROUND.height / 2;
      this.barLeft = this.guiLeft + 3;
      this.barTop = this.guiTop + 3;
      this.rightBarLeft = this.guiLeft + 28;
   }

   public void method_25420(class_332 graphics, int mouseX, int mouseY, float partialTick) {
      int a = (int)(80.0F * Math.min(1.0F, (this.ticksOpen + AnimationTickHolder.getPartialTicks()) / 20.0F)) << 24;
      graphics.method_25296(0, 0, this.field_22789, this.field_22790, 1052688 | a, 1052688 | a);
      BACKGROUND.render(graphics, this.guiLeft, this.guiTop);
   }

   protected void renderWindow(class_332 graphics, int mouseX, int mouseY, float partialTicks) {
      float visualHighPT = this.visualHighSignal.getValue(partialTicks);
      float visualLowPT = this.visualLowSignal.getValue(partialTicks);
      float invHighSignal = 1.0F - visualHighPT;
      float invLowSignal = 1.0F - visualLowPT;
      int middleBarWidth = 10;
      int x = this.field_22789 / 2 - 5;
      int y = this.field_22790 / 2 - 100;
      int highMax = (int)(visualHighPT * 200.0F);
      int lowMax = (int)(visualLowPT * 200.0F);
      if (this.lowSignal > this.highSignal) {
         graphics.method_25302(
            BAR.location, x, y + BAR.height - highMax, BAR.startX, BAR.height - highMax - BAR.startY, BAR.width, BAR.height - (BAR.height - highMax)
         );
      } else {
         graphics.method_25302(BAR.location, x, y, BAR.startX, BAR.startY, BAR.width, BAR.height - highMax);
      }

      class_4587 ps = graphics.method_51448();
      BAR.bind();
      RenderSystem.disableCull();
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      RenderSystem.setShader(class_757::method_34543);
      class_289 tesselator = class_289.method_1348();
      class_287 bufferbuilder = tesselator.method_60827(class_5596.field_27382, class_290.field_1575);
      float imageSize = 256.0F;
      float uvx1 = BAR.startX / 256.0F;
      float uvx2 = (BAR.startX + BAR.width) / 256.0F;
      float uvy1 = (BAR.startY + highMax) / 256.0F;
      float uvy2 = (BAR.startY + lowMax) / 256.0F;
      float px1 = x;
      float px2 = (float)x + BAR.width;
      float py1 = y - highMax + BAR.height;
      float py2 = y - lowMax + BAR.height;
      bufferbuilder.method_22918(ps.method_23760().method_23761(), px2, py1, 0.0F).method_22913(uvx2, uvy1).method_22915(1.0F, 1.0F, 1.0F, 1.0F);
      bufferbuilder.method_22918(ps.method_23760().method_23761(), px1, py1, 0.0F).method_22913(uvx1, uvy1).method_22915(1.0F, 1.0F, 1.0F, 1.0F);
      bufferbuilder.method_22918(ps.method_23760().method_23761(), px1, py2, 0.0F).method_22913(uvx1, uvy2).method_22915(1.0F, 1.0F, 1.0F, 0.0F);
      bufferbuilder.method_22918(ps.method_23760().method_23761(), px2, py2, 0.0F).method_22913(uvx2, uvy2).method_22915(1.0F, 1.0F, 1.0F, 0.0F);
      class_286.method_43433(bufferbuilder.method_60800());
      RenderSystem.enableCull();
      RenderSystem.disableBlend();
      int invHighMax = (int)(invHighSignal * 200.0F);
      int invLowMax = (int)(invLowSignal * 200.0F);
      GRABBY.render(graphics, this.guiLeft - 6, this.barTop - GRABBY.height / 2 + invLowMax);
      GRABBY.render(graphics, this.rightBarLeft - 6, this.barTop - GRABBY.height / 2 + invHighMax);
      int worldHigh = (int)this.blockEntity.toWorldHeight(this.highSignal);
      int worldLow = (int)this.blockEntity.toWorldHeight(this.lowSignal);
      String lowText = String.valueOf(worldLow);
      String highText = String.valueOf(worldHigh);
      graphics.method_25300(
         this.field_22793,
         lowText,
         this.barLeft + 4,
         this.barTop - 4 + invLowMax,
         !this.draggingLeft && !this.overGrabby(mouseX, mouseY, true) ? SimColors.WOODEN_BROWN : SimColors.OFF_WHITE
      );
      graphics.method_25300(
         this.field_22793,
         highText,
         this.rightBarLeft + 6 + 1,
         this.barTop - 4 + invHighMax,
         !this.draggingRight && !this.overGrabby(mouseX, mouseY, false) ? SimColors.WOODEN_BROWN : SimColors.OFF_WHITE
      );
      int textWidth = this.field_22793.method_27525(this.field_22785);
      int textX = this.guiLeft - textWidth / 2 - 10;
      graphics.method_27534(this.field_22793, this.field_22785, textX, this.field_22790 / 2 - 9, SimColors.OFF_WHITE);
   }

   private boolean overBar(double mouseX, double mouseY, boolean left) {
      int x = left ? this.guiLeft : this.rightBarLeft + 1;
      int y = this.barTop;
      return mouseX > x && mouseX < x + 13 && mouseY > y && mouseY < y + 200;
   }

   private boolean overGrabby(double mouseX, double mouseY, boolean left) {
      float visualHighPT = this.visualHighSignal.getValue(0.0F);
      float visualLowPT = this.visualLowSignal.getValue(0.0F);
      float invHighSignal = 1.0F - visualHighPT;
      float invLowSignal = 1.0F - visualLowPT;
      int invHighMax = (int)(invHighSignal * 200.0F);
      int invLowMax = (int)(invLowSignal * 200.0F);
      int x = (left ? this.barLeft : this.rightBarLeft) - 6;
      int y = this.barTop - GRABBY.height / 2 + (left ? invLowMax : invHighMax);
      return mouseX > x && mouseX < x + GRABBY.width && mouseY > y && mouseY < y + GRABBY.height;
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      this.draggingLeft = this.overGrabby(mouseX, mouseY, true);
      this.draggingRight = this.overGrabby(mouseX, mouseY, false);
      return super.method_25402(mouseX, mouseY, button);
   }

   public void method_16014(double mouseX, double mouseY) {
      if (this.draggingLeft || this.draggingRight) {
         this.updateValues(mouseX, mouseY);
      }

      super.method_16014(mouseX, mouseY);
   }

   private void updateValues(double mouseX, double mouseY) {
      int barTop = this.guiTop + 3;
      int barHeight = 200;
      float mouseProgress = (float)class_3532.method_15350(1.0 - (mouseY - barTop) / 200.0, 0.0, 1.0);
      float change;
      if (method_25441()) {
         change = this.draggingLeft ? mouseProgress - this.lowSignal : mouseProgress - this.highSignal;
      } else {
         change = 0.0F;
      }

      if (!this.outOfBounds(this.lowSignal + change) && !this.outOfBounds(this.highSignal + change)) {
         if (this.draggingLeft) {
            this.lowSignal = mouseProgress;
            this.highSignal += change;
         } else if (this.draggingRight) {
            this.highSignal = mouseProgress;
            this.lowSignal += change;
         }

         this.visualHighSignal.chase(this.highSignal, 0.85F, Chaser.EXP);
         this.visualLowSignal.chase(this.lowSignal, 0.85F, Chaser.EXP);
         int soundSteps = 15;
         double newSoundStep = Math.floor(mouseProgress * 15.0F);
         if (newSoundStep != this.soundStep) {
            this.soundStep = (int)newSoundStep;
            class_310.method_1551().field_1724.method_5783(class_3417.field_14962, 0.2F, 0.25F + mouseProgress * 0.5F);
         }
      }
   }

   public boolean outOfBounds(float value) {
      return value < 0.0F || value > 1.0F;
   }

   public boolean method_25406(double mouseX, double mouseY, int button) {
      this.draggingLeft = false;
      this.draggingRight = false;
      return super.method_25406(mouseX, mouseY, button);
   }

   public void method_25393() {
      this.ticksOpen++;
      this.visualHighSignal.tickChaser();
      this.visualLowSignal.tickChaser();
   }

   public void method_25419() {
      VeilPacketManager.server()
         .sendPacket(new class_8710[]{new ConfigureAltitudeSensorPacket(this.blockEntity.method_11016(), this.highSignal, this.lowSignal)});
      super.method_25419();
   }
}
