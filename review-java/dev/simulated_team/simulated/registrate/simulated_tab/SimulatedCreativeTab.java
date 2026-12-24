package dev.simulated_team.simulated.registrate.simulated_tab;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.client.sections.SimulatedSection;
import dev.simulated_team.simulated.index.SimResourceManagers;
import dev.simulated_team.simulated.mixin.accessor.CreativeModeInventoryScreenAccessor;
import dev.simulated_team.simulated.mixin_interface.SpriteContentsExtension;
import dev.simulated_team.simulated.mixin_interface.TickerExtension;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import foundry.veil.api.client.color.Color;
import foundry.veil.api.client.color.Colorc;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_1041;
import net.minecraft.class_1058;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_481;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class SimulatedCreativeTab {
   private static final int ITEMS_PER_ROW = 9;
   public static int CURRENT_ROW = 0;
   public static final Object2IntOpenHashMap<class_2960> SECTION_Y_VALUES = new Object2IntOpenHashMap();
   private static final IntList SECTION_ITEM_COUNTS = new IntArrayList();

   public static void renderBanners(class_481 screen, class_332 graphics, int mouseX, int mouseY) {
      class_4587 ps = graphics.method_51448();
      ps.method_22903();
      RenderSystem.enableDepthTest();
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      int left = ((CreativeModeInventoryScreenAccessor)screen).getLeftPos() + 8;
      int top = ((CreativeModeInventoryScreenAccessor)screen).getTopPos() + 17;
      ps.method_46416(left, top, 300.0F);

      try {
         for (SimulatedSection section : SimResourceManagers.SIMULATED_SECTION.sortedEntries()) {
            class_2960 id = SimResourceManagers.SIMULATED_SECTION.getId(section);
            int yValue = SECTION_Y_VALUES.getInt(id);
            int sectionRow = yValue - CURRENT_ROW;
            if (sectionRow >= 0 && sectionRow <= 4) {
               class_327 font = class_310.method_1551().field_1772;
               int x = 0;
               int y = sectionRow * 18;
               int w = 162;
               int h = 18;
               class_2960 bannerTexture = section.sprite();
               if (section.animateOnHover()) {
                  boolean isHovering = mouseX >= left + x && mouseX <= left + x + w && mouseY >= top + y && mouseY <= top + y + h;
                  setPlaying(bannerTexture, isHovering);
               }

               graphics.method_52706(bannerTexture, x, y, w, h);
               class_2561 text = section.title().text();
               int textWidth = font.method_27525(text);
               Colorc background = section.title().background();
               graphics.method_25294(x + 2, y + 2, x + textWidth + 8, y + h - 2, background.argb());
               Colorc light = section.title().color();
               Colorc dark = section.title().secondaryColor().orElse(light.darken(0.2F, new Color()));
               drawAuraText(graphics, text, dark.argb(), light.argb(), x + 5, y + 5);
            }
         }
      } catch (Throwable var23) {
         Simulated.LOGGER.error("Creative tab banner rendering failed", var23);
      }

      ps.method_22909();
      RenderSystem.disableDepthTest();
   }

   public static void drawAuraText(class_332 graphics, class_2561 text, int color1, int color2, int x, int y) {
      class_327 font = class_310.method_1551().field_1772;
      class_1041 window = class_310.method_1551().method_22683();
      float scale = (float)window.method_4495();
      graphics.method_51439(font, text, x, y, color1, true);
      class_4587 ps = graphics.method_51448();
      ps.method_22903();
      ps.method_46416(0.0F, 0.0F, 1.0F);
      Matrix4f pose = ps.method_23760().method_56822().method_23761();
      Vector3f position = pose.transformPosition(new Vector3f(x, y, 0.0F));
      Vector3f corner = pose.transformPosition(new Vector3f(x + font.method_27525(text), y + 5.0F, 0.0F));
      position.mul(scale);
      corner.mul(scale);
      int height = (int)(corner.y - position.y);
      int width = (int)(corner.x - position.x);
      RenderSystem.enableScissor((int)position.x, window.method_4506() - (int)position.y - height, width, height);
      graphics.method_51439(font, text, x, y, color2, false);
      RenderSystem.disableScissor();
      ps.method_22909();
   }

   public static void processItems(Consumer<class_1799> displayItems, Consumer<class_1799> searchItems) {
      Map<SimulatedSection, List<class_1799>> sectionMap = new HashMap<>();

      for (Supplier<class_1792> entry : SimulatedRegistrate.TAB_ITEMS) {
         class_1792 item = entry.get();
         class_1799 stack = item.method_7854();
         class_2960 sectionId = SimulatedRegistrate.sectionOf(item);
         if (sectionId != null) {
            SimulatedSection section = SimResourceManagers.SIMULATED_SECTION.get(sectionId);
            sectionMap.computeIfAbsent(section, s -> new LinkedList<>()).add(stack);
         }
      }

      SECTION_Y_VALUES.clear();
      SECTION_ITEM_COUNTS.clear();
      int y = 0;

      for (SimulatedSection key : sectionMap.keySet().stream().sorted().toList()) {
         int itemCount = 0;

         for (class_1799 item : sectionMap.get(key)) {
            item = CreativeTabItemTransforms.applyTransform(item);
            if (CreativeTabItemTransforms.VisibilityType.SEARCH_ONLY.has(item.method_7909())) {
               searchItems.accept(item);
            } else if (!CreativeTabItemTransforms.VisibilityType.INVISIBLE.has(item.method_7909())) {
               displayItems.accept(item);
               searchItems.accept(item);
               itemCount++;
            }
         }

         class_2960 id = SimResourceManagers.SIMULATED_SECTION.getId(key);
         SECTION_Y_VALUES.put(id, y);
         SECTION_ITEM_COUNTS.add(itemCount);
         int rowCount = Math.ceilDiv(itemCount, 9);
         y += rowCount + 1;
      }
   }

   public static void padMenuItems(List<class_1799> items) {
      if (!SECTION_ITEM_COUNTS.isEmpty()) {
         int expectedItemCount = 0;
         IntListIterator padded = SECTION_ITEM_COUNTS.iterator();

         while (padded.hasNext()) {
            int sectionItemCount = padded.next();
            expectedItemCount += sectionItemCount;
         }

         if (items.size() == expectedItemCount) {
            List<class_1799> paddedx = new ObjectArrayList();
            addEmptySlots(paddedx, 9);
            int itemIndex = 0;

            for (int sectionIndex = 0; sectionIndex < SECTION_ITEM_COUNTS.size(); sectionIndex++) {
               int sectionItemCount = SECTION_ITEM_COUNTS.get(sectionIndex);
               int nextItemIndex = itemIndex + sectionItemCount;
               paddedx.addAll(items.subList(itemIndex, nextItemIndex));
               itemIndex = nextItemIndex;
               if (sectionIndex < SECTION_ITEM_COUNTS.size() - 1) {
                  int slotsToFinishRow = (9 - sectionItemCount % 9) % 9;
                  addEmptySlots(paddedx, slotsToFinishRow + 9);
               }
            }

            items.clear();
            items.addAll(paddedx);
         }
      }
   }

   private static void addEmptySlots(List<class_1799> items, int count) {
      for (int i = 0; i < count; i++) {
         items.add(class_1799.field_8037);
      }
   }

   public static void setPlaying(class_2960 resourceLocation, boolean playing) {
      class_1058 sprite = class_310.method_1551().method_52699().method_18667(resourceLocation);
      if (((SpriteContentsExtension)sprite.method_45851()).simulated$getTicker() instanceof TickerExtension extension) {
         extension.simulated$setPlaying(playing);
      }
   }
}
