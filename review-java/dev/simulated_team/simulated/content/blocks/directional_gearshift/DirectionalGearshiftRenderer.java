package dev.simulated_team.simulated.content.blocks.directional_gearshift;

import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_5614.class_5615;

public class DirectionalGearshiftRenderer extends SimKineticBlockEntityRenderer<DirectionalGearshiftBlockEntity> {
   public DirectionalGearshiftRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(DirectionalGearshiftBlockEntity be, float partialTicks, class_4587 ms, class_4597 bufferSource, int light, int overlay) {
      class_2680 blockState = be.method_11010();
      class_2351 axis = ((DirectionalGearshiftBlock)SimBlocks.DIRECTIONAL_GEARSHIFT.get()).getRotationAxis(blockState);
      float time = AnimationTickHolder.getRenderTime(be.method_10997());
      float angle = time * be.getSpeed() * 3.0F / 10.0F % 360.0F;
      float shaftAngle = 0.0F;
      float modifier = 0.0F;
      float offset = 0.0F;
      if (be.hasSource()
         && !(Boolean)blockState.method_11654(DirectionalGearshiftBlock.LEFT_POWERED)
         && (Boolean)blockState.method_11654(DirectionalGearshiftBlock.RIGHT_POWERED)) {
         shaftAngle = angle;
      }

      if (be.hasSource()
         && (Boolean)blockState.method_11654(DirectionalGearshiftBlock.LEFT_POWERED)
         && !(Boolean)blockState.method_11654(DirectionalGearshiftBlock.RIGHT_POWERED)) {
         modifier = be.getRotationSpeedModifier(be.getSourceFacing().method_10153());
         offset = getRotationOffsetForPosition(be, be.method_11016(), axis);
      }

      angle *= modifier;
      angle += offset;
      angle = angle / 180.0F * (float) Math.PI;
      shaftAngle = shaftAngle / 180.0F * (float) Math.PI;
      class_2350 direction = (class_2350)blockState.method_11654(DirectionalGearshiftBlock.FACING);
      boolean vertical = axis.method_10178()
         || direction.method_10166().method_10178() && !(Boolean)blockState.method_11654(DirectionalGearshiftBlock.AXIS_ALONG_FIRST_COORDINATE);
      class_4588 consumer = bufferSource.getBuffer(class_1921.method_23577());
      SuperByteBuffer barrel = CachedBuffers.partial(SimPartialModels.DIRECTIONAL_GEARSHIFT_CENTER, blockState);
      SuperByteBuffer barrelShaftA = CachedBuffers.partial(SimPartialModels.DIRECTIONAL_GEARSHIFT_BARREL_SHAFT, blockState);
      kineticRotationTransform(barrelShaftA, be, axis, angle, light);
      ((SuperByteBuffer)((SuperByteBuffer)barrelShaftA.center()).rotateToFace(direction)).uncenter();
      if (vertical) {
         barrelShaftA.rotateZCenteredDegrees(90.0F);
      }

      barrelShaftA.rotateZCentered((float) Math.PI);
      barrelShaftA.rotateYCentered(shaftAngle);
      barrelShaftA.light(light).renderInto(ms, consumer);
      SuperByteBuffer barrelShaftB = CachedBuffers.partial(SimPartialModels.DIRECTIONAL_GEARSHIFT_BARREL_SHAFT, blockState);
      kineticRotationTransform(barrelShaftB, be, axis, angle, light);
      ((SuperByteBuffer)((SuperByteBuffer)barrelShaftB.center()).rotateToFace(direction)).uncenter();
      if (vertical) {
         barrelShaftB.rotateZCenteredDegrees(90.0F);
      }

      barrelShaftB.rotateYCentered(shaftAngle);
      barrelShaftB.light(light).renderInto(ms, consumer);
      kineticRotationTransform(barrel, be, axis, angle, light);
      ((SuperByteBuffer)((SuperByteBuffer)barrel.center()).rotateToFace(direction)).uncenter();
      if (vertical) {
         barrel.rotateZCenteredDegrees(90.0F);
      }

      barrel.light(light).renderInto(ms, consumer);
      super.renderSafe(be, partialTicks, ms, bufferSource, light, overlay);
   }
}
