package dev.simulated_team.simulated.content.blocks.lasers;

import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.util.SableDistUtil;
import dev.simulated_team.simulated.index.SimRenderTypes;
import net.createmod.catnip.data.Couple;
import net.createmod.catnip.render.SuperRenderTypeBuffer;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_7833;
import net.minecraft.class_239.class_240;
import net.minecraft.class_5614.class_5615;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector4f;

public abstract class AbstractLaserRenderer<T extends AbstractLaserBlockEntity> extends SmartBlockEntityRenderer<T> {
   public AbstractLaserRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(T blockEntity, float partialTicks, class_4587 pose, class_4597 buffer, int light, int overlay) {
      super.renderSafe(blockEntity, partialTicks, pose, buffer, light, overlay);
      LaserBehaviour laser = blockEntity.getAllBehaviours()
         .stream()
         .filter(behaviour -> behaviour instanceof LaserBehaviour)
         .map(behaviour -> (LaserBehaviour)behaviour)
         .findFirst()
         .orElse(null);
      if (laser != null && laser.shouldCast()) {
         Vector4f colors = this.getColors(blockEntity, partialTicks);
         if (colors.w > 0.0F) {
            pose.method_22903();
            this.transformPose(blockEntity, laser, pose);
            float distance = this.getLaserLength(laser);
            this.createLaser(colors, pose, buffer, laser.getRange(), distance);
            pose.method_22909();
         }
      }
   }

   public abstract Vector4f getColors(T var1, float var2);

   public float getLaserLength(LaserBehaviour laser) {
      float laserRange = laser.getRange();
      class_239 hr = this.getRenderedHitResult(laser);
      Couple<class_243> positions = laser.getLaserPositions().get();
      if (hr != null && !hr.method_17783().equals(class_240.field_1333)) {
         class_243 hitPos = hr.method_17784();
         if (laser.getVirtualHitPos() != class_243.field_1353) {
            hitPos = laser.getVirtualHitPos();
         }

         laserRange = (float)Math.sqrt(Sable.HELPER.distanceSquaredWithSubLevels(SableDistUtil.getClientLevel(), (class_2374)positions.getFirst(), hitPos))
            - 0.1F;
      } else if (laser.getVirtualHitPos() != class_243.field_1353) {
         class_243 hitPos = laser.getVirtualHitPos();
         laserRange = (float)Math.sqrt(Sable.HELPER.distanceSquaredWithSubLevels(SableDistUtil.getClientLevel(), (class_2374)positions.getFirst(), hitPos))
            - 0.1F;
      }

      return laserRange;
   }

   public abstract float getLaserScale(LaserBehaviour var1);

   public class_239 getRenderedHitResult(LaserBehaviour laser) {
      return laser.getClosestHitResult();
   }

   protected void transformPose(T blockEntity, LaserBehaviour laser, class_4587 pose) {
      class_2350 facing = blockEntity.getDirection();
      pose.method_22904(0.5, 0.5, 0.5);
      ((PoseTransformStack)TransformStack.of(pose).rotate(facing.method_23224()).rotateXDegrees(-90.0F)).translate(0.0, 0.0, 0.4375);
      float scale = this.getLaserScale(laser);
      pose.method_22905(scale, scale, 1.0F);
      pose.method_22904(-0.5, -0.5, 0.0);
   }

   protected void createLaser(Vector4f color, class_4587 pose, class_4597 buffer, float maxLength, float length) {
      class_4588 builder;
      if (buffer instanceof SuperRenderTypeBuffer superRenderTypeBuffer) {
         builder = superRenderTypeBuffer.getLateBuffer(SimRenderTypes.laser());
      } else {
         builder = buffer.getBuffer(SimRenderTypes.laser());
      }

      float lengthFrac = length / maxLength;
      float offset = lengthFrac / 10.0F;
      float endU = 1.0F + 1.0F / length;
      float red = color.x();
      float blue = color.y();
      float green = color.z();
      float alpha = color.w();
      float endAlpha = alpha * (1.0F - lengthFrac);
      pose.method_22903();
      Quaternionf rotationQuat = class_7833.field_40717.rotationDegrees(90.0F);

      for (int i = 0; i < 4; i++) {
         Matrix4f matrix = pose.method_23760().method_23761();
         builder.method_22918(matrix, 0.0F, 0.0F, 0.0F)
            .method_22915(red, green, blue, alpha)
            .method_22913(0.0F, endU)
            .method_60803(15728880)
            .method_22922(class_4608.field_21444)
            .method_22914(0.0F, 1.0F, 0.0F);
         builder.method_22918(matrix, 1.0F, 0.0F, 0.0F)
            .method_22915(red, green, blue, alpha)
            .method_22913(0.0F, endU)
            .method_60803(15728880)
            .method_22922(class_4608.field_21444)
            .method_22914(0.0F, 1.0F, 0.0F);
         builder.method_22918(matrix, 1.0F + offset, -offset, length + 0.5F)
            .method_22915(red, green, blue, endAlpha)
            .method_22913(endU, endU)
            .method_60803(15728880)
            .method_22922(class_4608.field_21444)
            .method_22914(0.0F, 1.0F, 0.0F);
         builder.method_22918(matrix, -offset, -offset, length + 0.5F)
            .method_22915(red, green, blue, endAlpha)
            .method_22913(endU, endU)
            .method_60803(15728880)
            .method_22922(class_4608.field_21444)
            .method_22914(0.0F, 1.0F, 0.0F);
         pose.method_22904(0.5, 0.5, 0.5);
         pose.method_22907(rotationQuat);
         pose.method_22904(-0.5, -0.5, -0.5);
      }

      pose.method_22909();
   }

   public boolean shouldRenderOffScreen(@NotNull T blockEntity) {
      return true;
   }

   public int method_33893() {
      return 256;
   }
}
