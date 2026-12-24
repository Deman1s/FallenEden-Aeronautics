package dev.simulated_team.simulated.ponder.instructions;

import dev.ryanhcode.sable.companion.math.JOMLConversion;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.TickingInstruction;
import net.minecraft.class_238;
import net.minecraft.class_243;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3d;
import org.joml.Vector3d;

public class OBBOutlineInstruction extends TickingInstruction {
   final class_238 bb;
   final class_243 rotation;
   final boolean bigLines;
   final PonderPalette color;
   final String slot;
   final class_243 pivotPoint;
   final Matrix3d m;
   final Vector3d[] lines;

   public OBBOutlineInstruction(class_238 bb, class_243 rotation, boolean bigLines, PonderPalette color, String slot, int ticks) {
      super(false, ticks);
      this.bb = bb;
      this.rotation = rotation;
      this.bigLines = bigLines;
      this.color = color;
      this.pivotPoint = bb.method_1005();
      this.m = getRotationMatrix(rotation.field_1352, rotation.field_1351, rotation.field_1350);
      this.lines = getAABBLines(bb);
      this.slot = slot;

      for (Vector3d line : this.lines) {
         this.m
            .transform(line.sub(this.pivotPoint.field_1352, this.pivotPoint.field_1351, this.pivotPoint.field_1350))
            .add(this.pivotPoint.field_1352, this.pivotPoint.field_1351, this.pivotPoint.field_1350);
      }
   }

   public void tick(PonderScene scene) {
      super.tick(scene);

      for (int i = 0; i < this.lines.length; i += 2) {
         scene.getOutliner()
            .showLine(this.slot + i, JOMLConversion.toMojang(this.lines[i]), JOMLConversion.toMojang(this.lines[i + 1]))
            .lineWidth(this.bigLines ? 0.125F : 0.0625F)
            .colored(this.color.getColor());
      }
   }

   @NotNull
   private static Vector3d[] getAABBLines(class_238 bb) {
      double minX = bb.field_1323;
      double maxX = bb.field_1320;
      double minY = bb.field_1322;
      double maxY = bb.field_1325;
      double minZ = bb.field_1321;
      double maxZ = bb.field_1324;
      return new Vector3d[]{
         new Vector3d(minX, maxY, minZ),
         new Vector3d(maxX, maxY, minZ),
         new Vector3d(minX, maxY, minZ),
         new Vector3d(minX, maxY, maxZ),
         new Vector3d(maxX, maxY, maxZ),
         new Vector3d(maxX, maxY, minZ),
         new Vector3d(maxX, maxY, maxZ),
         new Vector3d(minX, maxY, maxZ),
         new Vector3d(minX, minY, minZ),
         new Vector3d(maxX, minY, minZ),
         new Vector3d(minX, minY, minZ),
         new Vector3d(minX, minY, maxZ),
         new Vector3d(maxX, minY, maxZ),
         new Vector3d(maxX, minY, minZ),
         new Vector3d(maxX, minY, maxZ),
         new Vector3d(minX, minY, maxZ),
         new Vector3d(minX, minY, minZ),
         new Vector3d(minX, maxY, minZ),
         new Vector3d(maxX, minY, minZ),
         new Vector3d(maxX, maxY, minZ),
         new Vector3d(minX, minY, maxZ),
         new Vector3d(minX, maxY, maxZ),
         new Vector3d(maxX, minY, maxZ),
         new Vector3d(maxX, maxY, maxZ)
      };
   }

   @NotNull
   private static Matrix3d getRotationMatrix(double x, double y, double z) {
      double sinA = Math.sin(Math.toRadians(x));
      double cosA = Math.cos(Math.toRadians(x));
      double sinB = Math.sin(Math.toRadians(y));
      double cosB = Math.cos(Math.toRadians(y));
      double sinY = Math.sin(Math.toRadians(z));
      double cosY = Math.cos(Math.toRadians(z));
      return new Matrix3d(
         cosB * cosY,
         sinA * sinB * cosY - cosA * sinY,
         cosA * sinB * cosY + sinA * sinY,
         cosB * sinY,
         sinA * sinB * sinY + cosA * cosY,
         cosA * sinB * sinY - sinA * cosY,
         -sinB,
         sinA * cosB,
         cosA * cosB
      );
   }
}
