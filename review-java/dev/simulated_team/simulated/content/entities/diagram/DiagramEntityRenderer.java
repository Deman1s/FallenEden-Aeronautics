package dev.simulated_team.simulated.content.entities.diagram;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.simulated_team.simulated.index.SimPartialModels;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_2246;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4722;
import net.minecraft.class_897;
import net.minecraft.class_5617.class_5618;

public class DiagramEntityRenderer extends class_897<DiagramEntity> {
   public DiagramEntityRenderer(class_5618 context) {
      super(context);
   }

   public void render(DiagramEntity entity, float yaw, float pt, class_4587 ms, class_4597 buffer, int light) {
      PartialModel partialModel = entity.size == 3
         ? SimPartialModels.CONTRAPTION_DIAGRAM_3x3
         : (entity.size == 2 ? SimPartialModels.CONTRAPTION_DIAGRAM_2x2 : SimPartialModels.CONTRAPTION_DIAGRAM_1x1);
      SuperByteBuffer sbb = CachedBuffers.partial(partialModel, class_2246.field_10124.method_9564());
      ((SuperByteBuffer)((SuperByteBuffer)sbb.rotateYDegrees(-yaw)).rotateXDegrees(90.0F + entity.method_36455())).translate(-0.5, -0.03125, -0.5);
      if (entity.size == 2) {
         sbb.translate(0.5, 0.0, -0.5);
      }

      sbb.disableDiffuse().light(light).renderInto(ms, buffer.getBuffer(class_4722.method_24073()));
      super.method_3936(entity, yaw, pt, ms, buffer, light);
   }

   public class_2960 getTextureLocation(DiagramEntity entity) {
      return null;
   }
}
