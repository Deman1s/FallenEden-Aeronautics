package dev.eriksonn.aeronautics.content.blocks.mounted_potato_cannon;

import com.simibubi.create.content.kinetics.base.DirectionalAxisKineticBlock;
import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringRenderer;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.eriksonn.aeronautics.index.AeroPartialModels;
import dev.simulated_team.simulated.util.render.SimKineticBlockEntityRenderer;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_811;
import net.minecraft.class_918;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_5614.class_5615;
import org.joml.Quaternionf;

public class MountedPotatoCannonRenderer extends SafeBlockEntityRenderer<MountedPotatoCannonBlockEntity> {
   public MountedPotatoCannonRenderer(class_5615 context) {
   }

   protected void renderSafe(MountedPotatoCannonBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      FilteringRenderer.renderOnBlockEntity(be, partialTicks, ms, buffer, light, overlay);
      this.renderComponents(be, partialTicks, ms, buffer, light, overlay);
      this.renderItem(be, partialTicks, ms, buffer, light, overlay);
   }

   private void renderComponents(MountedPotatoCannonBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      class_4588 vb = buffer.getBuffer(class_1921.method_23579());
      be.method_10997();
      boolean drawParts = true;
      if (drawParts) {
         SimKineticBlockEntityRenderer.renderRotatingKineticBlock(be, this.getRenderedBlockState(be), ms, vb, light);
      }

      class_2680 blockState = be.method_11010();
      float barrelOffset = !be.isBlocked() ? be.getBarrelDistance(partialTicks) : (float)(-(be.getBlockedLength() / 2.0));
      float bellowOffset = -be.getBellowDistance(partialTicks);
      SuperByteBuffer barrel = CachedBuffers.partial(AeroPartialModels.CANNON_BARREL, blockState);
      ((SuperByteBuffer)transform(barrel, blockState, true).translate(0.0F, 0.0F, barrelOffset)).light(light).renderInto(ms, vb);
      SuperByteBuffer bellow = CachedBuffers.partial(AeroPartialModels.CANNON_BELLOW, blockState);
      ((SuperByteBuffer)transform(bellow, blockState, true).translate(0.0F, bellowOffset, 0.0F)).light(light).renderInto(ms, vb);
      ((SuperByteBuffer)((SuperByteBuffer)transform(bellow, blockState, true).rotateCentered((float) Math.PI, class_2350.field_11035))
            .light(light)
            .translate(0.0F, bellowOffset, 0.0F))
         .renderInto(ms, vb);
      if (drawParts) {
         SuperByteBuffer cogwheel = CachedBuffers.partial(AeroPartialModels.CANNON_COG, blockState);
         float angle = be.getCogwheelAngle(partialTicks);
         ((SuperByteBuffer)transform(cogwheel, blockState, true).rotateCentered((float) (Math.PI / 180.0) * (angle % 360.0F), class_2350.field_11035))
            .light(light)
            .renderInto(ms, vb);
      }
   }

   private static SuperByteBuffer transform(SuperByteBuffer buffer, class_2680 state, boolean axisDirectionMatters) {
      class_2350 facing = (class_2350)state.method_11654(class_2741.field_12525);
      float zRotLast = axisDirectionMatters
            && state.method_11654(DirectionalAxisKineticBlock.AXIS_ALONG_FIRST_COORDINATE) ^ facing.method_10166() == class_2351.field_11051
         ? 90.0F
         : 0.0F;
      float yRot = AngleHelper.horizontalAngle(facing);
      float zRot = facing == class_2350.field_11036 ? 90.0F : (facing == class_2350.field_11033 ? 90.0F : 0.0F);
      float zRotSecondLast = facing == class_2350.field_11036 ? 180.0F : 0.0F;
      buffer.rotateCentered((float)(zRot / 180.0F * Math.PI), class_2350.field_11035);
      buffer.rotateCentered((float)(zRot / 180.0F * Math.PI), class_2350.field_11033);
      buffer.rotateCentered((float)(yRot / 180.0F * Math.PI), class_2350.field_11036);
      buffer.rotateCentered((float)(zRotLast / 180.0F * Math.PI), class_2350.field_11035);
      buffer.rotateCentered((float)(zRotSecondLast / 180.0F * Math.PI), class_2350.field_11036);
      return buffer;
   }

   private class_2680 getRenderedBlockState(MountedPotatoCannonBlockEntity te) {
      return SimKineticBlockEntityRenderer.shaft(SimKineticBlockEntityRenderer.getRotationAxisOf(te));
   }

   public void renderItem(MountedPotatoCannonBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      if (!be.getInventory().method_5442()) {
         class_918 itemRenderer = class_310.method_1551().method_1480();
         TransformStack<PoseTransformStack> msr = TransformStack.of(ms);
         ms.method_22903();
         msr.center();
         class_2350 facing = (class_2350)be.method_11010().method_11654(class_2741.field_12525);
         class_2382 facingVec = facing.method_10163();
         float itemScale = 0.35F;
         float normalizedTimer = be.getItemTime(partialTicks);
         float itemPosition = !be.isBlocked() ? 1.0F - (float)Math.exp(-0.25F * normalizedTimer) : 0.0F;
         itemPosition *= 0.8F;
         ms.method_46416(facingVec.method_10263() * itemPosition, facing.method_10164() * itemPosition, facingVec.method_10260() * itemPosition);
         ms.method_22905(0.35F, 0.35F, 0.35F);
         int itemRotationId = be.getItemRotationId();
         Quaternionf Q = new Quaternionf(
            (float)Math.sin(itemRotationId * 0.4F),
            (float)Math.cos(itemRotationId * 1.4F),
            (float)Math.sin(itemRotationId * 3.0F),
            (float)Math.cos(itemRotationId * 5.0F)
         );
         Q.normalize();
         msr.rotate(Q);
         itemRenderer.method_23178(be.getInventory().slot.getStack(), class_811.field_4319, light, overlay, ms, buffer, be.method_10997(), 0);
         ms.method_22909();
      }
   }
}
