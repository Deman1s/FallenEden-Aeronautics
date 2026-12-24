package dev.eriksonn.aeronautics.index.client;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.content.blocks.levitite.LevititeShaderManager;
import foundry.veil.api.client.render.VeilRenderBridge;
import net.minecraft.class_1921;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_4668;
import net.minecraft.class_1921.class_4688;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4668.class_4676;
import net.minecraft.class_4668.class_4678;
import net.minecraft.class_4668.class_5942;

public class AeroRenderTypes extends class_1921 {
   public static final class_2960 LEVITITE_SHADER = Aeronautics.path("levitite/levitite");
   private static final class_5942 LEVITITE_SHADER_SHARD = new AeroRenderTypes.LevititeShaderState(
      VeilRenderBridge.shaderState(LEVITITE_SHADER), new class_4678("disabled", () -> {
         field_29443.method_23516();
         RenderSystem.colorMask(false, false, false, false);
         RenderSystem.depthMask(false);
      }, () -> {
         field_29443.method_23518();
         RenderSystem.colorMask(true, true, true, true);
         RenderSystem.depthMask(true);
      })
   );
   private static final class_1921 LEVITITE = class_1921.method_24049(
      "aeronautics:levitite",
      class_290.field_1590,
      class_5596.field_27382,
      1536,
      false,
      true,
      VeilRenderBridge.create(
            class_4688.method_23598()
               .method_34578(LEVITITE_SHADER_SHARD)
               .method_23615(field_21370)
               .method_23603(field_21344)
               .method_34577(class_4668.field_21377)
               .method_23608(class_4676.field_21383)
         )
         .addLayer(VeilRenderBridge.patchState(4))
         .create(false)
   );
   private static final class_1921 LEVITITE_GHOSTS = class_1921.method_24049(
      "aeronautics:levitite_ghosts",
      class_290.field_1590,
      class_5596.field_27382,
      1536,
      false,
      true,
      VeilRenderBridge.create(
            class_4688.method_23598()
               .method_34578(LEVITITE_SHADER_SHARD)
               .method_23615(field_21370)
               .method_23603(field_21345)
               .method_34577(class_4668.field_21377)
               .method_23608(class_4676.field_21383)
         )
         .addLayer(VeilRenderBridge.patchState(4))
         .create(false)
   );

   public AeroRenderTypes(
      String name, class_293 format, class_5596 mode, int bufferSize, boolean affectsCrumbling, boolean sortOnUpload, Runnable setupState, Runnable clearState
   ) {
      super(name, format, mode, bufferSize, affectsCrumbling, sortOnUpload, setupState, clearState);
   }

   public static class_1921 levitite() {
      return LEVITITE;
   }

   public static class_1921 levititeGhosts() {
      return LEVITITE_GHOSTS;
   }

   private static class LevititeShaderState extends class_5942 {
      private final class_4668 enabled;
      private final class_4668 disabled;

      public LevititeShaderState(class_4668 enabled, class_4668 disabled) {
         this.enabled = enabled;
         this.disabled = disabled;
      }

      public void method_23516() {
         if (LevititeShaderManager.isEnabled()) {
            this.enabled.method_23516();
         } else {
            this.disabled.method_23516();
         }
      }

      public void method_23518() {
         if (LevititeShaderManager.isEnabled()) {
            this.enabled.method_23518();
         } else {
            this.disabled.method_23518();
         }
      }

      public String toString() {
         return LevititeShaderManager.isEnabled() ? this.enabled.toString() : this.disabled.toString();
      }
   }
}
