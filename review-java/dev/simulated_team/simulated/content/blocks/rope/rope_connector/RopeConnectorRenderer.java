package dev.simulated_team.simulated.content.blocks.rope.rope_connector;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import dev.simulated_team.simulated.content.blocks.rope.RopeStrandHolderBehavior;
import dev.simulated_team.simulated.content.blocks.rope.strand.client.RopeStrandRenderer;
import dev.simulated_team.simulated.index.SimPartialModels;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_5614.class_5615;

public class RopeConnectorRenderer extends SafeBlockEntityRenderer<RopeConnectorBlockEntity> {
   public RopeConnectorRenderer(class_5615 context) {
   }

   public boolean shouldRenderOffScreen(RopeConnectorBlockEntity blockEntity) {
      return true;
   }

   public boolean shouldRender(RopeConnectorBlockEntity blockEntity, class_243 cameraPos) {
      return true;
   }

   protected void renderSafe(RopeConnectorBlockEntity be, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      RopeStrandRenderer.render(be, be.getRopeHolder(), partialTicks, ms, buffer);
      RopeStrandHolderBehavior holder = be.getRopeHolder();
      if (holder.isAttached() || be.isVirtual() && be.getRopeHolder().renderAttached) {
         SuperByteBuffer knot = CachedBuffers.partialFacing(SimPartialModels.ROPE_CONNECTOR_KNOT, AllBlocks.ROPE.getDefaultState(), class_2350.field_11043);
         class_2338 blockPos = be.method_11016();
         class_2680 state = be.method_11010();
         class_243 attachmentPoint = be.getVisualAttachmentPoint(blockPos, state);
         class_2350 facing = (class_2350)state.method_11654(RopeConnectorBlock.field_10927);
         SuperByteBuffer knotBuffer = knot.light(light);
         boolean axisAlongFirstCoordinate = (Boolean)state.method_11654(RopeConnectorBlock.AXIS_ALONG_FIRST_COORDINATE);
         float zRotLast = axisAlongFirstCoordinate ^ facing.method_10166() == class_2351.field_11051 ? 90.0F : 0.0F;
         float yRot = AngleHelper.horizontalAngle(facing) + (!axisAlongFirstCoordinate && facing.method_10166() == class_2351.field_11052 ? 90.0F : 0.0F);
         float zRot = facing == class_2350.field_11036 ? 270.0F : (facing == class_2350.field_11033 ? 90.0F : 0.0F);
         knotBuffer.translate(attachmentPoint.method_1020(blockPos.method_46558()));
         knotBuffer.rotateCentered((float)(zRot / 180.0F * Math.PI), class_2350.field_11035);
         knotBuffer.rotateCentered((float)(yRot / 180.0F * Math.PI), class_2350.field_11036);
         knotBuffer.rotateCentered((float)(zRotLast / 180.0F * Math.PI), class_2350.field_11035);
         knotBuffer.rotateCentered((float) (Math.PI / 2), class_2350.field_11036);
         knotBuffer.renderInto(ms, buffer.getBuffer(class_1921.method_23577()));
      }
   }
}
