package dev.simulated_team.simulated.content.blocks.absorber;

import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import dev.ryanhcode.sable.util.SableDistUtil;
import dev.simulated_team.simulated.index.SimPartialModels;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_1937;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;
import org.joml.Matrix4f;

public class AbsorberRenderer extends SmartBlockEntityRenderer<AbsorberBlockEntity> {
   public AbsorberRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(AbsorberBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      super.renderSafe(be, partialTicks, ms, buffer, light, overlay);
      class_1937 level = SableDistUtil.getClientLevel();
      class_4588 vb = buffer.getBuffer(class_1921.method_23581());
      class_2680 blockState = be.method_11010();
      float yRot = (float)Math.toRadians(AngleHelper.horizontalAngle((class_2350)blockState.method_11654(AbsorberBlock.HORIZONTAL_FACING)) + 180.0F);
      float pos = be.animationTimer.getValue(partialTicks);
      float target = be.animationTimer.getChaseTarget();
      if (target > 0.5) {
         float fallTime = 0.3F;
         if (pos < 0.3F) {
            pos = 1.0F - pos * pos / 0.09F;
         } else {
            pos = (pos - 0.3F) / 0.7F;
            float bounce = (float)(Math.exp(-pos * 4.0) * Math.sin(pos * Math.PI * 3.0));
            float smoothing = 0.05F;
            bounce = (float)Math.sqrt(bounce * bounce + 0.0025000002F) - 0.05F;
            pos = bounce / 2.0F;
         }
      } else {
         pos = 1.0F - pos;
         float startVelocity = 2.0F;
         pos *= class_3532.method_16439(pos, 2.0F, 1.0F);
      }

      float movementDistance = 8.0F;
      float totalMovement = (1.0F + (1.0F - pos) * 8.0F) / 16.0F;
      SuperByteBuffer sponge = CachedBuffers.partial(
         blockState.method_11654(AbsorberBlock.WET) ? SimPartialModels.ABSORBER_SPONGE_WET : SimPartialModels.ABSORBER_SPONGE_DRY, blockState
      );
      sponge.translate(0.0, 0.25, 0.0);
      sponge.scale(1.0F, 1.0F - pos * 8.0F / 9.0F, 1.0F);
      sponge.light(light).renderInto(ms, vb);
      Matrix4f rotationMatrix = new Matrix4f();
      this.apply(CachedBuffers.partial(SimPartialModels.ABSORBER_HAT, blockState), ms, light, vb, yRot, totalMovement, rotationMatrix);
      totalMovement /= 2.0F;
      this.apply(CachedBuffers.partial(SimPartialModels.ABSORBER_PIVOT, blockState), ms, light, vb, yRot, totalMovement, rotationMatrix);
      float height = totalMovement + 0.03125F;
      float length = 0.43125F;
      float width = (float)Math.sqrt(0.18597656F - height * height);
      width /= 0.43125F;
      height /= 0.43125F;
      rotationMatrix.m22(width);
      rotationMatrix.m21(height);
      rotationMatrix.m11(width);
      rotationMatrix.m12(-height);
      this.apply(CachedBuffers.partial(SimPartialModels.ABSORBER_ARM, blockState), ms, light, vb, yRot, totalMovement, rotationMatrix);
      rotationMatrix.m21(-height);
      rotationMatrix.m12(height);
      rotationMatrix.m00(0.98F);
      this.apply(CachedBuffers.partial(SimPartialModels.ABSORBER_ARM, blockState), ms, light, vb, yRot, totalMovement, rotationMatrix);
   }

   void apply(SuperByteBuffer buffer, class_4587 ms, int light, class_4588 vb, float yRot, float offset, Matrix4f rotationMatrix) {
      buffer.translate(0.5, 0.25 + offset, 0.5);
      Matrix4f r = new Matrix4f().rotate(yRot, 0.0F, 1.0F, 0.0F);
      buffer.mulPose(r.mul(rotationMatrix));
      buffer.translate(-0.5, 0.0, -0.5);
      buffer.light(light).renderInto(ms, vb);
   }
}
