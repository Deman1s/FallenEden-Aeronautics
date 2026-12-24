package dev.eriksonn.aeronautics.mixin.levitite;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.eriksonn.aeronautics.content.blocks.levitite.LevititeShaderManager;
import dev.eriksonn.aeronautics.index.client.AeroRenderTypes;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.render.vanilla.VanillaChunkedSubLevelRenderData;
import net.minecraft.class_1921;
import net.minecraft.class_5944;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({VanillaChunkedSubLevelRenderData.class})
public class VanillaChunkedSubLevelRenderDataMixin {
   @Final
   @Shadow
   private ClientSubLevel subLevel;

   @WrapMethod(
      method = {"renderChunkedSubLevel(Lnet/minecraft/class_1921;Lnet/minecraft/class_5944;Lorg/joml/Matrix4f;DDD)V"}
   )
   public void renderChunkedSubLevel(class_1921 layer, class_5944 shader, Matrix4f modelView, double camX, double camY, double camZ, Operation<Void> original) {
      if (layer == AeroRenderTypes.levitite()) {
         LevititeShaderManager manager = LevititeShaderManager.getInstance(this.subLevel);
         manager.prepareShaderForSublevel(this.subLevel, shader, camX, camY, camZ);
         original.call(new Object[]{layer, shader, modelView, camX, camY, camZ});
      } else if (layer == AeroRenderTypes.levititeGhosts()) {
         LevititeShaderManager manager = LevititeShaderManager.getInstance(this.subLevel);
         if (manager.needsLayers()) {
            manager.prepareShaderForSublevel(this.subLevel, shader, camX, camY, camZ);
            shader.method_35785("layerIndex").method_35649(1);
            RenderSystem.disableDepthTest();
            original.call(new Object[]{layer, shader, modelView, camX, camY, camZ});
            shader.method_35785("layerIndex").method_35649(-1);
            original.call(new Object[]{layer, shader, modelView, camX, camY, camZ});
            shader.method_35785("layerIndex").method_35649(0);
            RenderSystem.enableDepthTest();
         }
      } else {
         original.call(new Object[]{layer, shader, modelView, camX, camY, camZ});
      }
   }
}
