package dev.simulated_team.simulated.content.blocks.portable_engine;

import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringRenderer;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2459;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;
import org.joml.Vector3f;

public class PortableEngineRenderer extends SimKineticBlockEntityRenderer<PortableEngineBlockEntity> {
   public PortableEngineRenderer(class_5615 context) {
      super(context);
   }

   protected static float getHatchOpenProgress(PortableEngineBlockEntity engine, float partialTicks) {
      return class_3532.method_15374(engine.getHatchOpenTime(partialTicks) / 10.0F * (float) (Math.PI / 2));
   }

   protected void renderSafe(PortableEngineBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      class_2680 state = this.getRenderedBlockState(be);
      class_1921 type = this.getRenderType(be, state);
      renderRotatingBuffer(be, this.getRotatedModel(be, state), ms, buffer.getBuffer(type), light);
      FilteringRenderer.renderOnBlockEntity(be, partialTicks, ms, buffer, light, overlay);
      class_4588 cutout = buffer.getBuffer(class_1921.method_23581());
      class_2350 direction = (class_2350)be.method_11010().method_11654(class_2741.field_12481);
      class_2680 blockState = be.method_11010();
      SimPartialModels.EngineParts engineParts = SimPartialModels.ENGINE_PARTS;
      float visualStrength = be.visualStrength.getValue(partialTicks);
      boolean lit = (Boolean)blockState.method_11654(class_2459.field_11446);
      this.renderHatch(be, partialTicks, ms, light, blockState, direction, cutout, 255, engineParts, !lit, false);
      this.renderPipes(be, partialTicks, ms, light, blockState, direction, cutout, 255, engineParts, false);
      float hatchOpenProgress = 1.0F - getHatchOpenProgress(be, partialTicks);
      if (visualStrength > 0.0F) {
         class_4588 translucent = buffer.getBuffer(class_1921.method_23583());
         engineParts = be.isSuperHeated() ? SimPartialModels.ENGINE_PARTS_SUPERHEATED : SimPartialModels.ENGINE_PARTS_HEATED;
         this.renderPipes(be, partialTicks, ms, 15728880, blockState, direction, translucent, (int)(visualStrength * 255.0F), engineParts, true);
      }

      if (lit) {
         class_4588 translucent = buffer.getBuffer(class_1921.method_23583());
         this.renderHatch(be, partialTicks, ms, 15728880, blockState, direction, translucent, (int)(hatchOpenProgress * 255.0F), engineParts, lit, true);
      }
   }

   private void renderHatch(
      PortableEngineBlockEntity be,
      float partialTicks,
      class_4587 ms,
      int light,
      class_2680 blockState,
      class_2350 direction,
      class_4588 consumer,
      int alpha,
      SimPartialModels.EngineParts parts,
      boolean renderInner,
      boolean lit
   ) {
      if (be.isVirtual()) {
         lit = false;
      }

      double hatchPivotY = 0.30625F;
      double hatchPivotZ = 0.23125F;
      float hatchOpenAmount = getHatchOpenProgress(be, partialTicks) * 0.65F;
      SuperByteBuffer hatchBottom = this.rotateToFacing(CachedBuffers.partial(parts.hatchBottom, blockState), direction);
      if (lit) {
         hatchBottom.disableDiffuse();
      }

      ((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)hatchBottom.translate(0.0, 0.30625F, 0.23125F)).rotate(-hatchOpenAmount, class_2350.field_11034))
            .translate(-0.0, -0.30625F, -0.23125F))
         .light(light)
         .color(255, 255, 255, alpha)
         .renderInto(ms, consumer);
      SuperByteBuffer hatchTop = this.rotateToFacing(CachedBuffers.partial(parts.hatchTop, blockState), direction);
      if (lit) {
         hatchTop.disableDiffuse();
      }

      hatchTop.light(light).color(255, 255, 255, alpha).renderInto(ms, consumer);
      if (renderInner) {
         SuperByteBuffer mouth = this.rotateToFacing(CachedBuffers.partial(parts.mouth, blockState), direction.method_10153());
         if (lit) {
            mouth.disableDiffuse();
         }

         mouth.light(light).renderInto(ms, consumer);
      }
   }

   private void renderPipes(
      PortableEngineBlockEntity be,
      float partialTicks,
      class_4587 ms,
      int light,
      class_2680 blockState,
      class_2350 direction,
      class_4588 consumer,
      int alpha,
      SimPartialModels.EngineParts parts,
      boolean lit
   ) {
      float renderTime = AnimationTickHolder.getRenderTime(be.method_10997()) / 20.0F;
      double pulseTime = renderTime * 7.0;
      double clipHeight = 0.65;
      float pulseStrength = 0.03F * be.visualStrength.getValue(partialTicks);
      float pipePulseStrength = pulseStrength * 1.1F;
      float pipeScale = (float)(Math.max(Math.sin(pulseTime) + 0.65, 0.0) - 0.65) * pipePulseStrength + 1.0F;
      float outletScale = (float)(Math.max(Math.sin(pulseTime - 1.15) + 0.65, 0.0) - 0.65) * pulseStrength + 1.0F;
      Vector3f outletRotationPointLeft = new Vector3f(2.2F, 10.2F, 11.0F).div(16.0F);
      Vector3f outletRotationPointRight = new Vector3f(13.6F, 10.2F, 11.0F).div(16.0F);
      float outletRotation = (float)Math.toRadians(7.5);
      Vector3f pipeCenterRight = new Vector3f(14.0F, 10.0F, 8.0F).div(16.0F);
      Vector3f pipeCenterLeft = new Vector3f(2.0F, 10.0F, 8.0F).div(16.0F);
      if (be.isVirtual()) {
         lit = false;
      }

      SuperByteBuffer pipeRight = this.rotateToFacing(CachedBuffers.partial(parts.pipeRight, blockState), direction);
      if (lit) {
         pipeRight.disableDiffuse();
      }

      ((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)pipeRight.translate(pipeCenterRight)).scale(pipeScale)).translateBack(pipeCenterRight))
         .light(light)
         .color(255, 255, 255, alpha)
         .renderInto(ms, consumer);
      SuperByteBuffer outletRight = this.rotateToFacing(CachedBuffers.partial(parts.outletRight, blockState), direction);
      if (lit) {
         outletRight.disableDiffuse();
      }

      ((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)outletRight.translate(pipeCenterRight))
                        .scale(outletScale))
                     .translateBack(pipeCenterRight))
                  .translate(outletRotationPointRight))
               .rotateY(-outletRotation))
            .translateBack(outletRotationPointRight))
         .light(light)
         .color(255, 255, 255, alpha)
         .renderInto(ms, consumer);
      SuperByteBuffer pipeLeft = this.rotateToFacing(CachedBuffers.partial(parts.pipeLeft, blockState), direction);
      if (lit) {
         pipeLeft.disableDiffuse();
      }

      ((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)pipeLeft.translate(pipeCenterLeft)).scale(pipeScale)).translateBack(pipeCenterLeft))
         .light(light)
         .color(255, 255, 255, alpha)
         .renderInto(ms, consumer);
      SuperByteBuffer outletLeft = this.rotateToFacing(CachedBuffers.partial(parts.outletLeft, blockState), direction);
      if (lit) {
         outletLeft.disableDiffuse();
      }

      ((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)outletLeft.translate(pipeCenterLeft))
                        .scale(outletScale))
                     .translateBack(pipeCenterLeft))
                  .translate(outletRotationPointLeft))
               .rotateY(outletRotation))
            .translateBack(outletRotationPointLeft))
         .light(light)
         .color(255, 255, 255, alpha)
         .renderInto(ms, consumer);
   }

   protected SuperByteBuffer getRotatedModel(PortableEngineBlockEntity te, class_2680 state) {
      return CachedBuffers.partialFacing(
         SimKineticBlockEntityRenderer.createShaftHalf(), te.method_11010(), (class_2350)te.method_11010().method_11654(class_2741.field_12481)
      );
   }

   protected SuperByteBuffer rotateToFacing(SuperByteBuffer buffer, class_2350 facing) {
      buffer.rotateCentered(AngleHelper.rad(AngleHelper.horizontalAngle(facing)), class_2350.field_11036);
      return buffer;
   }
}
