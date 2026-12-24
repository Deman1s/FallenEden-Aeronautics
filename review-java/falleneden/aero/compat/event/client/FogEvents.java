package falleneden.aero.compat.event.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_6854;
import net.minecraft.class_758.class_4596;

@Environment(EnvType.CLIENT)
public class FogEvents {
   public static final Event<FogEvents.SetDensity> SET_DENSITY = EventFactory.createArrayBacked(FogEvents.SetDensity.class, callbacks -> (info, density) -> {
      int var4 = callbacks.length;
      byte var5 = 0;
      if (var5 < var4) {
         FogEvents.SetDensity callback = callbacks[var5];
         return callback.setDensity(info, density);
      } else {
         return density;
      }
   });
   public static final Event<FogEvents.SetColor> SET_COLOR = EventFactory.createArrayBacked(FogEvents.SetColor.class, callbacks -> (data, partialTicks) -> {
      for (FogEvents.SetColor callback : callbacks) {
         callback.setColor(data, partialTicks);
      }
   });
   public static final Event<FogEvents.RenderFog> RENDER_FOG = EventFactory.createArrayBacked(
      FogEvents.RenderFog.class, callbacks -> (mode, type, camera, partialTick, renderDistance, nearDistance, farDistance, shape, fogData) -> {
         for (FogEvents.RenderFog callback : callbacks) {
            if (callback.onFogRender(mode, type, camera, partialTick, renderDistance, nearDistance, farDistance, shape, fogData)) {
               return true;
            }
         }

         return false;
      }
   );

   private FogEvents() {
   }

   public static class ColorData {
      private final class_4184 camera;
      private float red;
      private float green;
      private float blue;

      public ColorData(class_4184 camera, float r, float g, float b) {
         this.camera = camera;
         this.red = r;
         this.green = g;
         this.blue = b;
      }

      public class_4184 getCamera() {
         return this.camera;
      }

      public float getRed() {
         return this.red;
      }

      public float getGreen() {
         return this.green;
      }

      public float getBlue() {
         return this.blue;
      }

      public void setRed(float red) {
         this.red = red;
      }

      public void setGreen(float green) {
         this.green = green;
      }

      public void setBlue(float blue) {
         this.blue = blue;
      }
   }

   public static class FogData {
      private float farPlaneDistance;
      private float nearPlaneDistance;
      private class_6854 fogShape;

      public FogData(float nearPlaneDistance, float farPlaneDistance, class_6854 fogShape) {
         this.setFarPlaneDistance(farPlaneDistance);
         this.setNearPlaneDistance(nearPlaneDistance);
         this.setFogShape(fogShape);
      }

      public float getFarPlaneDistance() {
         return this.farPlaneDistance;
      }

      public float getNearPlaneDistance() {
         return this.nearPlaneDistance;
      }

      public class_6854 getFogShape() {
         return this.fogShape;
      }

      public void setFarPlaneDistance(float distance) {
         this.farPlaneDistance = distance;
      }

      public void setNearPlaneDistance(float distance) {
         this.nearPlaneDistance = distance;
      }

      public void setFogShape(class_6854 shape) {
         this.fogShape = shape;
      }

      public void scaleFarPlaneDistance(float factor) {
         this.farPlaneDistance *= factor;
      }

      public void scaleNearPlaneDistance(float factor) {
         this.nearPlaneDistance *= factor;
      }
   }

   @FunctionalInterface
   public interface RenderFog {
      boolean onFogRender(
         class_4596 var1, class_5636 var2, class_4184 var3, float var4, float var5, float var6, float var7, class_6854 var8, FogEvents.FogData var9
      );
   }

   @FunctionalInterface
   public interface SetColor {
      void setColor(FogEvents.ColorData var1, float var2);
   }

   @FunctionalInterface
   public interface SetDensity {
      float setDensity(class_4184 var1, float var2);
   }
}
