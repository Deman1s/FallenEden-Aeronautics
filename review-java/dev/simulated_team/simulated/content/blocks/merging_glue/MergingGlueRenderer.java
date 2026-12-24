package dev.simulated_team.simulated.content.blocks.merging_glue;

import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.math.OrientedBoundingBox3d;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.spring.SpringBlock;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5614.class_5615;
import org.joml.Matrix4f;
import org.joml.Vector2d;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class MergingGlueRenderer extends SmartBlockEntityRenderer<MergingGlueBlockEntity> {
   public MergingGlueRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(MergingGlueBlockEntity be, float partialTicks, class_4587 ms, class_4597 bufferSource, int light, int overlay) {
      if (be.isController()) {
         MergingGlueBlockEntity other = be.getPartnerGlue();
         if (other != null) {
            SubLevel otherSubLevel = Sable.HELPER.getContainingClient(other);
            SubLevel subLevel = Sable.HELPER.getContainingClient(be);
            class_2338 blockPos = be.method_11016();
            Vector3dc center = be.getCenter(new Vector3d());
            Vector3d otherCenter = other.getCenter(new Vector3d());
            class_2680 state = be.method_11010();
            class_2350 facing = (class_2350)state.method_11654(SpringBlock.field_10927);
            class_2350 otherFacing = (class_2350)other.method_11010().method_11654(SpringBlock.field_10927);
            Vector3dc normalA = JOMLConversion.atLowerCornerOf(facing.method_10163());
            Vector3d normalB = JOMLConversion.atLowerCornerOf(otherFacing.method_10163());
            class_4588 buffer = bufferSource.getBuffer(class_1921.method_23576(Simulated.path("textures/block/merging_glue/strand.png")));
            Pose3dc renderPose = subLevel != null ? ((ClientSubLevel)subLevel).renderPose() : null;
            Pose3dc otherRenderPose = otherSubLevel != null ? ((ClientSubLevel)otherSubLevel).renderPose() : null;
            boolean horizontal = facing.method_10166().method_10179();
            Vector3dc rightA = (Vector3dc)(horizontal
               ? JOMLConversion.atLowerCornerOf(facing.method_10170().method_10163(), new Vector3d())
               : OrientedBoundingBox3d.FORWARD);
            Vector3d rightB = horizontal
               ? JOMLConversion.atLowerCornerOf(otherFacing.method_10160().method_10163(), new Vector3d())
               : new Vector3d(OrientedBoundingBox3d.FORWARD);
            Vector3dc upA = (Vector3dc)(horizontal ? new Vector3d(0.0, 1.0, 0.0) : OrientedBoundingBox3d.RIGHT);
            Vector3d upB = horizontal ? new Vector3d(0.0, 1.0, 0.0) : new Vector3d(OrientedBoundingBox3d.RIGHT);
            if (otherRenderPose != null) {
               otherRenderPose.transformNormal(normalB);
               otherRenderPose.transformNormal(rightB);
               otherRenderPose.transformNormal(upB);
               otherRenderPose.transformPosition(otherCenter);
            }

            if (renderPose != null) {
               renderPose.transformNormalInverse(normalB);
               renderPose.transformNormalInverse(rightB);
               renderPose.transformNormalInverse(upB);
               renderPose.transformPositionInverse(otherCenter);
            }

            Vector3d strandCenterA = center.sub(JOMLConversion.atLowerCornerOf(blockPos), new Vector3d());
            Vector3d strandCenterB = otherCenter.sub(JOMLConversion.atLowerCornerOf(blockPos), new Vector3d());
            Vector3d strandPosA = new Vector3d();
            Vector3d strandPosB = new Vector3d();
            Vector2d[] strandPositions = new Vector2d[]{new Vector2d(0.25, 0.25), new Vector2d(0.45, 0.3), new Vector2d(0.6, 0.6), new Vector2d(0.65, 0.7)};

            for (int i = 0; i < 2; i++) {
               Vector2d strandA = strandPositions[i * 2].sub(0.5, 0.5, new Vector2d()).mul(0.75);
               Vector2d strandB = strandPositions[i * 2 + 1].sub(0.5, 0.5, new Vector2d()).mul(0.75);
               renderGlueCross(
                  strandPosA.set(strandCenterA).fma(strandA.x, rightA).fma(strandA.y, upA),
                  upA,
                  rightA,
                  strandPosB.set(strandCenterB).fma(strandB.x, rightB).fma(strandB.y, upB),
                  upB,
                  rightB,
                  buffer,
                  ms,
                  light
               );
            }
         }
      }
   }

   private static class_4588 addVertex(class_4588 buffer, Matrix4f pose, Vector3dc pos) {
      return buffer.method_22918(pose, (float)pos.x(), (float)pos.y(), (float)pos.z());
   }

   private static void renderGlueCross(
      Vector3dc posA, Vector3dc upA, Vector3dc rightA, Vector3dc posB, Vector3dc upB, Vector3dc rightB, class_4588 buffer, class_4587 ms, int light
   ) {
      Matrix4f pose = ms.method_23760().method_23761();
      Vector3d vertex = new Vector3d();
      addVertex(buffer, pose, posA.fma(-0.5, upA, vertex))
         .method_39415(-1)
         .method_22913(0.0F, 0.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posA.fma(0.5, upA, vertex))
         .method_39415(-1)
         .method_22913(0.0F, 1.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posB.fma(0.5, upB, vertex))
         .method_39415(-1)
         .method_22913(1.0F, 1.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posB.fma(-0.5, upB, vertex))
         .method_39415(-1)
         .method_22913(1.0F, 0.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posB.fma(-0.5, upB, vertex))
         .method_39415(-1)
         .method_22913(1.0F, 0.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posB.fma(0.5, upB, vertex))
         .method_39415(-1)
         .method_22913(1.0F, 1.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posA.fma(0.5, upA, vertex))
         .method_39415(-1)
         .method_22913(0.0F, 1.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posA.fma(-0.5, upA, vertex))
         .method_39415(-1)
         .method_22913(0.0F, 0.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posA.fma(-0.5, rightA, vertex))
         .method_39415(-1)
         .method_22913(0.0F, 0.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posA.fma(0.5, rightA, vertex))
         .method_39415(-1)
         .method_22913(0.0F, 1.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posB.fma(0.5, rightB, vertex))
         .method_39415(-1)
         .method_22913(1.0F, 1.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posB.fma(-0.5, rightB, vertex))
         .method_39415(-1)
         .method_22913(1.0F, 0.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posB.fma(-0.5, rightB, vertex))
         .method_39415(-1)
         .method_22913(1.0F, 0.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posB.fma(0.5, rightB, vertex))
         .method_39415(-1)
         .method_22913(1.0F, 1.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posA.fma(0.5, rightA, vertex))
         .method_39415(-1)
         .method_22913(0.0F, 1.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
      addVertex(buffer, pose, posA.fma(-0.5, rightA, vertex))
         .method_39415(-1)
         .method_22913(0.0F, 0.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(light)
         .method_60831(ms.method_23760(), 0.0F, 1.0F, 0.0F);
   }
}
