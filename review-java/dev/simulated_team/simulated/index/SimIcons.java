package dev.simulated_team.simulated.index;

import com.mojang.blaze3d.systems.RenderSystem;
import com.simibubi.create.foundation.gui.AllIcons;
import dev.simulated_team.simulated.Simulated;
import net.createmod.catnip.gui.element.DelegatedStencilElement;
import net.createmod.catnip.theme.Color;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import org.joml.Matrix4f;

public class SimIcons extends AllIcons {
   public static final class_2960 ICON_ATLAS = Simulated.path("textures/gui/icons.png");
   public static final int ICON_ATLAS_SIZE = 64;
   private static int x = 0;
   private static int y = -1;
   private final int iconX;
   private final int iconY;
   public static final SimIcons HALF_EXTEND = newRow();
   public static final SimIcons FULL_EXTEND = next();
   public static final SimIcons ADD_OR_EDIT = newRow();
   public static final SimIcons HAMBURGER = next();
   public static final SimIcons CANCEL = next();
   public static final SimIcons CONFIG = next();
   public static final SimIcons KEY_ARROW_UP = newRow();
   public static final SimIcons KEY_ARROW_LEFT = next();
   public static final SimIcons KEY_ARROW_DOWN = next();
   public static final SimIcons KEY_ARROW_RIGHT = next();

   public SimIcons(int x, int y) {
      super(x, y);
      this.iconX = x * 16;
      this.iconY = y * 16;
   }

   private static SimIcons next() {
      return new SimIcons(++x, y);
   }

   private static SimIcons newRow() {
      x = 0;
      return new SimIcons(0, ++y);
   }

   public void bind() {
      RenderSystem.setShaderTexture(0, ICON_ATLAS);
   }

   public void render(class_332 graphics, int x, int y) {
      graphics.method_25291(ICON_ATLAS, x, y, 0, this.iconX, this.iconY, 16, 16, 64, 64);
   }

   public void render(class_4587 ms, class_4597 buffer, int color) {
      class_4588 builder = buffer.getBuffer(class_1921.method_23028(ICON_ATLAS));
      Matrix4f matrix = ms.method_23760().method_23761();
      Color rgb = new Color(color);
      int light = 15728880;
      class_243 vec1 = new class_243(0.0, 0.0, 0.0);
      class_243 vec2 = new class_243(0.0, 1.0, 0.0);
      class_243 vec3 = new class_243(1.0, 1.0, 0.0);
      class_243 vec4 = new class_243(1.0, 0.0, 0.0);
      float u1 = this.iconX * 1.0F / 64.0F;
      float u2 = (this.iconX + 16) * 1.0F / 64.0F;
      float v1 = this.iconY * 1.0F / 64.0F;
      float v2 = (this.iconY + 16) * 1.0F / 64.0F;
      this.vertex(builder, matrix, vec1, rgb, u1, v1, 15728880);
      this.vertex(builder, matrix, vec2, rgb, u1, v2, 15728880);
      this.vertex(builder, matrix, vec3, rgb, u2, v2, 15728880);
      this.vertex(builder, matrix, vec4, rgb, u2, v1, 15728880);
   }

   private void vertex(class_4588 builder, Matrix4f matrix, class_243 vec, Color rgb, float u, float v, int light) {
      builder.method_22918(matrix, (float)vec.field_1352, (float)vec.field_1351, (float)vec.field_1350)
         .method_1336(rgb.getRed(), rgb.getGreen(), rgb.getBlue(), 255)
         .method_22913(u, v)
         .method_60803(light);
   }

   public DelegatedStencilElement asStencil() {
      return (DelegatedStencilElement)new DelegatedStencilElement().withStencilRenderer((ms, w, h, alpha) -> this.render(ms, 0, 0)).withBounds(16, 16);
   }
}
