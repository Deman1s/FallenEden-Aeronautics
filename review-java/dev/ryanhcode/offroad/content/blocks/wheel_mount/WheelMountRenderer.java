package dev.ryanhcode.offroad.content.blocks.wheel_mount;

import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringRenderer;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.ryanhcode.offroad.content.components.TireLike;
import dev.ryanhcode.offroad.index.OffroadDataComponents;
import dev.ryanhcode.offroad.index.OffroadPartialModels;
import dev.simulated_team.simulated.util.SimColors;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_5614.class_5615;
import org.joml.Vector2d;

public class WheelMountRenderer extends SimKineticBlockEntityRenderer<WheelMountBlockEntity> {
   public WheelMountRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(WheelMountBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      class_2680 state = this.getRenderedBlockState(be);
      class_1921 type = this.getRenderType(be, state);
      renderRotatingBuffer(be, this.getRotatedModel(be, state), ms, buffer.getBuffer(type), light);
      FilteringRenderer.renderOnBlockEntity(be, partialTicks, ms, buffer, light, overlay);
      class_4588 vb = buffer.getBuffer(class_1921.method_23579());
      class_2350 direction = ((class_2350)be.method_11010().method_11654(class_2741.field_12481)).method_10153();
      class_2680 blockState = be.method_11010();
      SuperByteBuffer diodeLeft = CachedBuffers.partial(OffroadPartialModels.DIODE_LEFT, blockState);
      SuperByteBuffer diodeRight = CachedBuffers.partial(OffroadPartialModels.DIODE_RIGHT, blockState);
      SuperByteBuffer teleOuter = CachedBuffers.partial(OffroadPartialModels.TELE_OUTER, blockState);
      SuperByteBuffer teleInner = CachedBuffers.partial(OffroadPartialModels.TELE_INNER, blockState);
      SuperByteBuffer teleMount = CachedBuffers.partial(OffroadPartialModels.TELE_MOUNT, blockState);
      SuperByteBuffer springTop = CachedBuffers.partial(OffroadPartialModels.SPRING_UPPER, blockState);
      SuperByteBuffer springBottom = CachedBuffers.partial(OffroadPartialModels.SPRING_LOWER, blockState);
      SuperByteBuffer springMiddle = CachedBuffers.partial(OffroadPartialModels.SPRING_MIDDLE, blockState);
      double wheelPivotOffsetHor = 0.625;
      double springWheelPivotOffsetHor = 0.75;
      double springWheelPivotOffsetVer = -0.125;
      double horizontalWheelPosition = 1.375;
      double verticalWheelPosition = -be.getLerpedExtension(partialTicks);
      double teleMountHor = 0.0;
      double teleMountVer = -0.375;
      double springMountHor = 0.4375;
      double springMountVer = 0.4375;
      double teleAngle = Math.atan2(verticalWheelPosition - -0.375, 0.75);
      double teleDistance = new Vector2d(verticalWheelPosition - -0.375, 0.75).length();
      double springAngle = Math.atan2(verticalWheelPosition - -0.125 - 0.4375, 0.1875);
      double springDistance = new Vector2d(verticalWheelPosition - -0.125 - 0.4375, 0.1875).length();
      ms.method_22903();
      ((PoseTransformStack)((PoseTransformStack)((PoseTransformStack)TransformStack.of(ms).center()).rotateYDegrees(AngleHelper.horizontalAngle(direction)))
            .rotateXDegrees(AngleHelper.verticalAngle(direction)))
         .uncenter();
      ms.method_22903();
      ms.method_22903();
      ms.method_22904(0.0, -0.375, 0.0);
      ms.method_22904(0.5, 0.5, 0.5);
      ms.method_22907(class_7833.field_40714.rotation((float)teleAngle));
      ms.method_22904(-0.5, -0.5, -0.5);
      teleOuter.light(light).renderInto(ms, vb);
      ms.method_22904(0.0, 0.0, -(teleDistance - 1.0));
      teleInner.light(light).renderInto(ms, vb);
      ms.method_22909();
      ms.method_22903();
      ms.method_22904(0.0, verticalWheelPosition, 0.25);
      ms.method_22904(0.5, 0.5, 0.5);
      ms.method_49278(class_7833.field_40716.rotation((float)be.getLerpedYaw(partialTicks)), 0.0F, 0.0F, -1.0F);
      ms.method_22904(-0.5, -0.5, -0.5);
      teleMount.light(light).renderInto(ms, vb);
      ms.method_22904(0.5, 0.5, 0.5);
      ms.method_22904(0.0, 0.0, -1.625);
      double signMultiplier = -be.getLerpedAngle(partialTicks)
         * (direction.method_10171() == class_2352.field_11056 ? 1.0 : -1.0)
         * (direction.method_10166() == class_2351.field_11048 ? 1.0 : -1.0);
      ms.method_22907(class_7833.field_40718.rotation((float)signMultiplier));
      class_1799 itemStack = be.getHeldItem();
      TireLike tireLike = (TireLike)itemStack.method_57824(OffroadDataComponents.TIRE);
      if (tireLike != null) {
         class_243 rotation = tireLike.rotation();
         ms.method_22907(class_7833.field_40714.rotation((float)Math.toRadians(rotation.field_1352)));
         ms.method_22907(class_7833.field_40716.rotation((float)Math.toRadians(rotation.field_1351)));
         ms.method_22907(class_7833.field_40718.rotation((float)Math.toRadians(rotation.field_1350)));
         if (tireLike.model().isPresent()) {
            class_2960 model = tireLike.model().get();
            ms.method_22904(tireLike.offset().field_1352, tireLike.offset().field_1351, tireLike.offset().field_1350);
            SuperByteBuffer wheel = CachedBuffers.partial(PartialModel.of(model), state);
            ((SuperByteBuffer)wheel.light(light).translate(-0.5F, 0.0F, -0.5F)).renderInto(ms, vb);
         } else {
            ms.method_22904(tireLike.offset().field_1352, tireLike.offset().field_1351, tireLike.offset().field_1350);
            class_310.method_1551().method_1480().method_23178(itemStack, class_811.field_4315, light, overlay, ms, buffer, be.method_10997(), 0);
         }
      }

      ms.method_22909();
      ms.method_22909();
      ms.method_22903();
      ms.method_22904(0.5, 0.9375, 0.0625);
      ms.method_22907(class_7833.field_40714.rotation((float)springAngle + (float) (Math.PI / 2)));
      ms.method_22904(-0.5, -0.9375, -0.0625);
      float springExtension = (float)springDistance;
      float springSpan = springExtension - 0.25F;
      springTop.light(light).renderInto(ms, vb);
      ((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)springMiddle.light(light).translate(0.0F, 0.8125F, 0.0F)).scale(1.0F, springSpan / 0.875F, 1.0F))
            .translateBack(0.0F, 0.8125F, 0.0F))
         .renderInto(ms, vb);
      ((SuperByteBuffer)springBottom.light(light).translate(0.0, -(springSpan + -0.875), 0.0)).renderInto(ms, vb);
      ms.method_22909();
      diodeLeft.light(light).color(SimColors.redstone(be.clientSteeringSignalLeft / 15.0F)).renderInto(ms, vb);
      diodeRight.light(light).color(SimColors.redstone(be.clientSteeringSignalRight / 15.0F)).renderInto(ms, vb);
      ms.method_22909();
   }

   public int method_33893() {
      return 512;
   }

   protected SuperByteBuffer getRotatedModel(WheelMountBlockEntity te, class_2680 state) {
      return CachedBuffers.partialFacing(
         SimKineticBlockEntityRenderer.createShaftHalf(),
         te.method_11010(),
         ((class_2350)te.method_11010().method_11654(class_2741.field_12481)).method_10153()
      );
   }
}
