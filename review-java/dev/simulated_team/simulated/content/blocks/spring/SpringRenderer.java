package dev.simulated_team.simulated.content.blocks.spring;

import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.math.OrientedBoundingBox3d;
import dev.ryanhcode.sable.api.sublevel.ClientSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.index.SimRenderTypes;
import dev.simulated_team.simulated.util.SimColors;
import dev.simulated_team.simulated.util.SimMathUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5614.class_5615;
import org.joml.Matrix3d;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class SpringRenderer extends SmartBlockEntityRenderer<SpringBlockEntity> {
   private final Vector3d controlPointA = new Vector3d();
   private final Vector3d controlPointB = new Vector3d();
   private final Vector3d segmentALerp = new Vector3d();
   private final Vector3d segmentBLerp = new Vector3d();
   private final Vector3d segmentCLerp = new Vector3d();
   private final Vector3d startUp = new Vector3d();
   private final Vector3d endUp = new Vector3d();
   private final Vector3d startLeft = new Vector3d();
   private final Vector3d endLeft = new Vector3d();
   private final Vector3d normalizedNormal = new Vector3d();
   private final Vector3d vertex = new Vector3d();

   public SpringRenderer(class_5615 context) {
      super(context);
   }

   private static int getStressColor(SpringBlockEntity be, float partialTicks, Vector3d otherCenter, Vector3dc center, class_310 minecraft) {
      double distance = otherCenter.distance(center);
      double snapDistance = be.getSnappingDistance();
      double flashingStartExtension = class_3532.method_16436(0.7, be.getRenderLength(partialTicks) - 0.75, snapDistance);
      float stressAlpha = 0.0F;
      if (distance > flashingStartExtension) {
         double renderTime = minecraft.field_1724.field_6012 + partialTicks;
         stressAlpha = class_3532.method_15363((float)((distance - flashingStartExtension) / (snapDistance - flashingStartExtension)), 0.0F, 1.0F) * 0.3F;
         stressAlpha *= class_3532.method_16439(0.25F, (float)Math.sin(renderTime / 3.0) * 0.5F + 0.5F, 1.0F);
      }

      return SimColors.STRESSED_RED & 16777215 | (int)(stressAlpha * 255.0F) << 24;
   }

   protected void renderSafe(SpringBlockEntity be, float partialTicks, class_4587 ps, class_4597 bufferSource, int light, int overlay) {
      super.renderSafe(be, partialTicks, ps, bufferSource, light, overlay);
      if (be.isController()) {
         SpringBlockEntity other = be.getPairedSpring();
         if (other != null) {
            class_2680 state = be.method_11010();
            SpringBlock.Size size = (SpringBlock.Size)state.method_11654(SpringBlock.SIZE);
            String name = (size == SpringBlock.Size.MEDIUM ? "" : size.method_15434() + "_") + "spring";
            class_4588 buffer = bufferSource.getBuffer(SimRenderTypes.spring(Simulated.path("textures/block/spring/" + name + ".png")));
            ps.method_22903();
            class_310 minecraft = class_310.method_1551();
            ClientSubLevelContainer container = SubLevelContainer.getContainer(minecraft.field_1687);

            assert container != null;

            UUID otherSubLevelID = be.getPartnerSubLevelID();
            ClientSubLevel otherSubLevel = otherSubLevelID != null ? (ClientSubLevel)container.getSubLevel(otherSubLevelID) : null;
            ClientSubLevel subLevel = Sable.HELPER.getContainingClient(be);
            class_2338 blockPos = be.method_11016();
            Vector3dc center = be.getCenter();
            Vector3d otherCenter = other.getCenter();
            class_2350 facing = (class_2350)state.method_11654(SpringBlock.field_10927);
            class_2350 otherFacing = (class_2350)other.method_11010().method_11654(SpringBlock.field_10927);
            Vector3dc normalA = JOMLConversion.atLowerCornerOf(facing.method_10163());
            Vector3d normalB = JOMLConversion.atLowerCornerOf(otherFacing.method_10163());
            ps.method_22904(center.x() - blockPos.method_10263(), center.y() - blockPos.method_10264(), center.z() - blockPos.method_10260());
            double PI2 = Math.PI / 2;
            double PI4 = Math.PI / 4;
            Pose3dc renderPose = subLevel != null ? subLevel.renderPose() : null;
            Pose3dc otherRenderPose = otherSubLevel != null ? otherSubLevel.renderPose() : null;
            if (otherRenderPose != null) {
               otherRenderPose.transformNormal(normalB);
               otherRenderPose.transformPosition(otherCenter);
            }

            if (renderPose != null) {
               renderPose.transformNormalInverse(normalB);
               renderPose.transformPositionInverse(otherCenter);
            }

            int color = getStressColor(be, partialTicks, otherCenter, center, minecraft);
            List<SpringRenderer.SplinePoint> splinePoints = this.generateSpline(
               JOMLConversion.ZERO, otherCenter.sub(center, new Vector3d()), normalA, normalB, center.distance(otherCenter) / 5.0 + 0.25
            );
            int totalPoints = splinePoints.size();
            Vector3d pointNormal = new Vector3d();
            Vector3d startUpDir = JOMLConversion.toJOML(this.getUpDirection(be, otherCenter.sub(center, new Vector3d())));
            pointNormal.set(splinePoints.getFirst().normal);
            Matrix3d matrix = new Matrix3d(startUpDir, pointNormal, startUpDir.cross(pointNormal, new Vector3d()));
            double totalSpringLength = 0.0;

            for (int i = 0; i < totalPoints - 1; i++) {
               SpringRenderer.SplinePoint point = splinePoints.get(i);
               SpringRenderer.SplinePoint nextPoint = splinePoints.get(i + 1);
               totalSpringLength += point.point.distance(nextPoint.point);
               matrix.rotateLocal(SimMathUtils.getQuaternionfFromVectorRotation(point.normal, nextPoint.normal));
            }

            Quaterniond orientation = new Quaterniond();
            Quaterniondc orientation1 = renderPose != null ? renderPose.orientation() : JOMLConversion.QUAT_IDENTITY;
            Quaterniondc orientation2 = otherRenderPose != null ? otherRenderPose.orientation() : JOMLConversion.QUAT_IDENTITY;
            Quaterniond blockOrientation1 = new Quaterniond(facing.method_23224());
            Quaterniond blockOrientation2 = new Quaterniond(otherFacing.method_23224());
            blockOrientation2.premul(orientation2).premul(orientation1.conjugate(new Quaterniond()));
            Quaterniond relativeBlockOrientation = new Quaterniond(blockOrientation1).div(blockOrientation2);
            orientation.mul(new Quaterniond(relativeBlockOrientation));
            orientation.mul(matrix.getNormalizedRotation(new Quaterniond()));
            if (Math.abs(OrientedBoundingBox3d.UP.dot(new Vector3d(orientation.x(), orientation.y(), orientation.z()))) < 1.0E-5) {
               orientation.rotateLocalX(Math.PI);
            }

            double d = OrientedBoundingBox3d.UP.dot(new Vector3d(orientation.x(), orientation.y(), orientation.z()));
            double deg = 2.0 * Math.atan2(-d, orientation.w());
            double twist = Math.floor((deg + (Math.PI / 4)) / (Math.PI / 2)) * (Math.PI / 2) - deg;
            float uvScale = (float)((be.getRenderLength(partialTicks) - 0.75) / totalSpringLength);
            double runningSpringLength = 0.0;
            matrix.set(startUpDir, pointNormal, startUpDir.cross(pointNormal, new Vector3d()));

            for (int i = 0; i < totalPoints - 1; i++) {
               SpringRenderer.SplinePoint point = splinePoints.get(i);
               SpringRenderer.SplinePoint nextPoint = splinePoints.get(i + 1);
               Vector3dc upDir = matrix.getColumn(0, new Vector3d());
               matrix.rotateLocal(SimMathUtils.getQuaternionfFromVectorRotation(point.normal, nextPoint.normal));
               matrix.rotateY(-twist / (totalPoints - 1));
               Vector3dc nextUpDir = matrix.getColumn(0, new Vector3d());
               double length = point.point.distance(nextPoint.point);

               float width = switch (size) {
                  case SMALL -> 6.0F;
                  case MEDIUM -> 8.0F;
                  case LARGE -> 10.0F;
               };

               float textureWidth = switch (size) {
                  case SMALL -> 16.0F;
                  case MEDIUM -> 16.0F;
                  case LARGE -> 32.0F;
               };
               this.renderSegment(
                  ps,
                  point.normal,
                  nextPoint.normal,
                  upDir,
                  nextUpDir,
                  point.point,
                  nextPoint.point,
                  false,
                  (float)runningSpringLength * uvScale,
                  (float)(runningSpringLength + length) * uvScale,
                  light,
                  color,
                  buffer,
                  width,
                  textureWidth
               );
               this.renderSegment(
                  ps,
                  point.normal.negate(new Vector3d()),
                  nextPoint.normal.negate(new Vector3d()),
                  upDir.negate(new Vector3d()),
                  nextUpDir.negate(new Vector3d()),
                  point.point,
                  nextPoint.point,
                  true,
                  0.0F - (float)runningSpringLength * uvScale,
                  0.0F - (float)(runningSpringLength + length) * uvScale,
                  light,
                  color,
                  buffer,
                  width,
                  textureWidth
               );
               runningSpringLength += length;
            }

            ps.method_22909();
         }
      }
   }

   private class_243 getUpDirection(SpringBlockEntity be, Vector3dc directionToSpring) {
      class_2350 facing = (class_2350)be.method_11010().method_11654(SpringBlock.field_10927);
      class_243 normal = class_243.method_24954(facing.method_10163());
      double dot = directionToSpring.dot(normal.field_1352, normal.field_1351, normal.field_1350);
      Vector3d dir = directionToSpring.sub(normal.field_1352 * dot, normal.field_1351 * dot, normal.field_1350 * dot, new Vector3d());
      if (dir.lengthSquared() < 1.0E-6) {
         return facing.method_10166().method_10179() ? new class_243(0.0, 1.0, 0.0) : new class_243(0.0, 0.0, -1.0);
      } else {
         return class_243.method_24954(class_2350.method_10142(dir.x, dir.y, dir.z).method_10153().method_10163());
      }
   }

   private List<SpringRenderer.SplinePoint> generateSpline(Vector3dc pointA, Vector3dc pointB, Vector3dc normalA, Vector3dc normalB, double controlPointLength) {
      List<SpringRenderer.SplinePoint> list = new ObjectArrayList();
      pointA.fma(controlPointLength, normalA, this.controlPointA);
      pointB.fma(controlPointLength, normalB, this.controlPointB);
      double len = pointA.distance(pointB);
      int initialPointCount = class_3532.method_15340(class_3532.method_15384(len), 5, 8);

      for (int i = 0; i <= initialPointCount; i++) {
         double t = (double)i / initialPointCount;
         pointA.lerp(this.controlPointA, t, this.segmentALerp);
         this.controlPointA.lerp(this.controlPointB, t, this.segmentBLerp);
         this.controlPointB.lerp(pointB, t, this.segmentCLerp);
         Vector3d point = new Vector3d(this.segmentALerp.lerp(this.segmentBLerp, t).lerp(this.segmentBLerp.lerp(this.segmentCLerp, t), t));
         Vector3d normal = new Vector3d();
         if (list.isEmpty()) {
            normal.set(normalA);
         } else if (list.size() == initialPointCount) {
            normal.set(normalB).negate();
         } else {
            point.sub(list.get(list.size() - 1).point, normal).normalize();
         }

         list.add(new SpringRenderer.SplinePoint(point, normal));
      }

      return list;
   }

   private void renderSegment(
      class_4587 ms,
      Vector3dc startDirection,
      Vector3dc endDirection,
      Vector3dc inputStartUp,
      Vector3dc inputEndUp,
      Vector3dc startPos,
      Vector3dc endPos,
      boolean second,
      float uvStart,
      float uvEnd,
      int light,
      int color,
      class_4588 a,
      float width,
      float textureWidth
   ) {
      inputStartUp.cross(startDirection, this.startLeft).normalize();
      inputEndUp.cross(endDirection, this.endLeft).normalize();
      float texW = width / textureWidth;
      double scale = width / 16.0 / 2.0;
      this.startLeft.mul(scale);
      inputStartUp.mul(scale, this.startUp);
      this.endLeft.mul(scale);
      inputEndUp.mul(scale, this.endUp);
      Vector3d startDown = this.startUp.negate(new Vector3d());
      Vector3d endDown = this.endUp.negate(new Vector3d());
      Vector3d startRight = this.startLeft.negate(new Vector3d());
      Vector3d endRight = this.endLeft.negate(new Vector3d());
      float uvScale = 16.0F / textureWidth;
      float uvXOffset = second ? width / textureWidth : 0.0F;
      this.vert(ms, a, startPos.add(this.startLeft, this.vertex).sub(this.startUp), color, 0.0F + uvXOffset, uvStart * uvScale, startDown, light);
      this.vert(ms, a, endPos.add(this.endLeft, this.vertex).sub(this.endUp), color, 0.0F + uvXOffset, uvEnd * uvScale, endDown, light);
      this.vert(ms, a, endPos.sub(this.endLeft, this.vertex).sub(this.endUp), color, texW + uvXOffset, uvEnd * uvScale, endDown, light);
      this.vert(ms, a, startPos.sub(this.startLeft, this.vertex).sub(this.startUp), color, texW + uvXOffset, uvStart * uvScale, startDown, light);
      this.vert(ms, a, startPos.sub(this.startLeft, this.vertex).add(this.startUp), color, 0.0F + uvXOffset, uvStart * uvScale, this.startUp, light);
      this.vert(ms, a, endPos.sub(this.endLeft, this.vertex).add(this.endUp), color, 0.0F + uvXOffset, uvEnd * uvScale, this.endUp, light);
      this.vert(ms, a, endPos.add(this.endLeft, this.vertex).add(this.endUp), color, texW + uvXOffset, uvEnd * uvScale, this.endUp, light);
      this.vert(ms, a, startPos.add(this.startLeft, this.vertex).add(this.startUp), color, texW + uvXOffset, uvStart * uvScale, this.startUp, light);
      this.vert(ms, a, startPos.sub(this.startLeft, this.vertex).sub(this.startUp), color, 0.0F + uvXOffset, uvStart * uvScale, startRight, light);
      this.vert(ms, a, endPos.sub(this.endLeft, this.vertex).sub(this.endUp), color, 0.0F + uvXOffset, uvEnd * uvScale, endRight, light);
      this.vert(ms, a, endPos.sub(this.endLeft, this.vertex).add(this.endUp), color, texW + uvXOffset, uvEnd * uvScale, endRight, light);
      this.vert(ms, a, startPos.sub(this.startLeft, this.vertex).add(this.startUp), color, texW + uvXOffset, uvStart * uvScale, startRight, light);
      this.vert(ms, a, startPos.add(this.startLeft, this.vertex).add(this.startUp), color, 0.0F + uvXOffset, uvStart * uvScale, this.startLeft, light);
      this.vert(ms, a, endPos.add(this.endLeft, this.vertex).add(this.endUp), color, 0.0F + uvXOffset, uvEnd * uvScale, this.endLeft, light);
      this.vert(ms, a, endPos.add(this.endLeft, this.vertex).sub(this.endUp), color, texW + uvXOffset, uvEnd * uvScale, this.endLeft, light);
      this.vert(ms, a, startPos.add(this.startLeft, this.vertex).sub(this.startUp), color, texW + uvXOffset, uvStart * uvScale, this.startLeft, light);
   }

   private void vert(class_4587 ms, class_4588 a, Vector3dc pos, int color, float u1, float v1, Vector3dc normal, int light) {
      normal.normalize(this.normalizedNormal);
      a.method_22918(ms.method_23760().method_23761(), (float)pos.x(), (float)pos.y(), (float)pos.z())
         .method_39415(color)
         .method_22913(u1, v1)
         .method_60803(light)
         .method_60831(ms.method_23760(), (float)this.normalizedNormal.x(), (float)this.normalizedNormal.y(), (float)this.normalizedNormal.z());
   }

   public boolean shouldRender(SpringBlockEntity blockEntity, class_243 vec3) {
      return true;
   }

   public boolean shouldRenderOffScreen(SpringBlockEntity blockEntity) {
      return super.method_3563(blockEntity);
   }

   record SplinePoint(Vector3dc point, Vector3dc normal) {
   }
}
