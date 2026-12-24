package dev.simulated_team.simulated.content.blocks.nameplate;

import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import dev.simulated_team.simulated.data.SimLang;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1767;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_327.class_6415;
import net.minecraft.class_5614.class_5615;

public class NameplateRenderer extends SafeBlockEntityRenderer<NameplateBlockEntity> {
   private static final int OUTLINE_RENDER_DISTANCE = class_3532.method_34954(16);
   private final class_5615 context;

   public NameplateRenderer(class_5615 context) {
      this.context = context;
   }

   public void renderSafe(NameplateBlockEntity be, float pPartialTick, class_4587 ps, class_4597 pBuffer, int packedLight, int pPackedOverlay) {
      class_327 font = this.context.method_32143();
      class_2680 state = be.method_11010();
      class_2350 facing = (class_2350)state.method_11654(NameplateBlock.field_11177);
      NameplateBlock.Position pos = (NameplateBlock.Position)state.method_11654(NameplateBlock.POSITION);
      if (pos == NameplateBlock.Position.LEFT || pos == NameplateBlock.Position.SINGLE) {
         ps.method_22903();
         ps.method_22904(0.5, 0.5, 0.5);
         ps.method_22907(class_7833.field_40716.rotationDegrees(-facing.method_10144() + 180.0F));
         ps.method_22904(-0.5, -0.5, -0.5);
         ps.method_22904(1.0, 1.0, 1.0);
         ps.method_22904(0.0, 0.0, -0.253125);
         int pixelsTall = be.glowing ? 5 : 6;
         int pixelsLeft = 3;
         ps.method_22904(-0.1875, -(16.0 - pixelsTall) / 16.0 / 2.0, 0.0);
         ps.method_22905((float)(pixelsTall / 16.0), (float)(pixelsTall / 16.0), (float)(pixelsTall / 16.0));
         ps.method_22905(0.14285715F, 0.14285715F, 0.14285715F);
         ps.method_22907(class_7833.field_40718.rotationDegrees(180.0F));
         int availableSpace = (be.getControllerWidth() * 16 - 6) * 7 / pixelsTall + 1;
         String trimmed = font.method_27523(be.getName(), availableSpace);
         int width = font.method_1727(trimmed);
         double centerPixels = (availableSpace - 1) / 2.0 - width / 2.0;
         ps.method_22904(centerPixels, 0.0, 0.0);
         class_5250 textComponent = SimLang.text(trimmed).component();
         List<class_5481> sequences = font.method_1728(textComponent, width);
         int textColor;
         boolean glowing;
         if (be.glowing) {
            textColor = be.getTextColor().method_16357();
            glowing = isOutlineVisible(be.method_11016(), textColor);
            packedLight = 15728880;
         } else {
            textColor = be.getDarkColor(be.getTextColor());
            glowing = false;
         }

         for (class_5481 sequence : sequences) {
            if (glowing) {
               font.method_37296(sequence, 0.0F, 0.0F, textColor, be.getDarkColor(be.getTextColor()), ps.method_23760().method_23761(), pBuffer, packedLight);
            } else {
               font.method_22942(sequence, 0.0F, 0.0F, textColor, false, ps.method_23760().method_23761(), pBuffer, class_6415.field_33993, 0, packedLight);
            }
         }

         ps.method_22909();
      }
   }

   private static boolean isOutlineVisible(class_2338 blockPos, int i) {
      if (i == class_1767.field_7963.method_16357()) {
         return true;
      } else {
         class_310 minecraft = class_310.method_1551();
         class_746 localPlayer = minecraft.field_1724;
         if (localPlayer != null && minecraft.field_1690.method_31044().method_31034() && localPlayer.method_31550()) {
            return true;
         } else {
            class_1297 entity = minecraft.method_1560();
            return entity != null && entity.method_5707(class_243.method_24953(blockPos)) < OUTLINE_RENDER_DISTANCE;
         }
      }
   }
}
