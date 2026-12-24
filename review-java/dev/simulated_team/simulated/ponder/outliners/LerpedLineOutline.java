package dev.simulated_team.simulated.ponder.outliners;

import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.ponder.records.PonderLineRecord;
import net.createmod.catnip.outliner.LineOutline;
import net.createmod.catnip.render.PonderRenderTypes;
import net.createmod.catnip.render.SuperRenderTypeBuffer;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import org.joml.Vector3d;
import org.joml.Vector4f;

public class LerpedLineOutline extends LineOutline {
   Vector3d prevStart;
   Vector3d prevEnd;

   public LerpedLineOutline(PonderLineRecord initialLine) {
      this.prevStart = JOMLConversion.toJOML(initialLine.startPos());
      this.prevEnd = JOMLConversion.toJOML(initialLine.endPos());
   }

   public LerpedLineOutline(class_243 initialPoint) {
      this.prevStart = JOMLConversion.toJOML(initialPoint);
      this.prevEnd = JOMLConversion.toJOML(initialPoint);
   }

   public void update(class_243 prevStart, class_243 prevEnd, class_243 start, class_243 end) {
      this.prevStart = JOMLConversion.toJOML(prevStart);
      this.prevEnd = JOMLConversion.toJOML(prevEnd);
      this.set(start, end);
   }

   public void render(class_4587 ms, SuperRenderTypeBuffer buffer, class_243 camera, float pt) {
      float width = this.params.getLineWidth();
      if (width != 0.0F) {
         class_4588 consumer = buffer.getBuffer(PonderRenderTypes.outlineSolid());
         this.params.loadColor(this.colorTemp);
         Vector4f color = this.colorTemp;
         int lightmap = 15728880;
         boolean disableLineNormals = false;
         this.renderInner(ms, consumer, camera, pt, width, color, 15728880, false);
      }
   }

   protected void renderInner(class_4587 ms, class_4588 consumer, class_243 camera, float pt, float width, Vector4f color, int lightmap, boolean disableNormals) {
      this.bufferCuboidLine(
         ms,
         consumer,
         camera,
         interpolatePoint(this.prevStart, this.start, pt),
         interpolatePoint(this.prevEnd, this.end, pt),
         width,
         color,
         lightmap,
         disableNormals
      );
   }

   public static Vector3d interpolatePoint(Vector3d current, Vector3d target, float pt) {
      return new Vector3d(
         class_3532.method_16436(pt, current.x, target.x), class_3532.method_16436(pt, current.y, target.y), class_3532.method_16436(pt, current.z, target.z)
      );
   }
}
