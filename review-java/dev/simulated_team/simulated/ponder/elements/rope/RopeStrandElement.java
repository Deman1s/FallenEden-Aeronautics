package dev.simulated_team.simulated.ponder.elements.rope;

import com.simibubi.create.AllBlocks;
import dev.ryanhcode.sable.api.math.OrientedBoundingBox3d;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.simulated_team.simulated.ponder.instructions.ModifyRopeInstruction;
import dev.simulated_team.simulated.util.SimMathUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.createmod.ponder.api.element.AnimatedSceneElement;
import net.createmod.ponder.api.level.PonderLevel;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.element.AnimatedSceneElementBase;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class RopeStrandElement extends AnimatedSceneElementBase implements AnimatedSceneElement {
   public final PonderRopePose pose;
   public final PonderRopePose lastPose;
   public final PonderRopePose startPose;
   public final PonderRopePose scenePose;

   public RopeStrandElement(class_243 from, class_243 to, double length, double sog, float floorHeight) {
      this.pose = new PonderRopePose(JOMLConversion.toJOML(from), JOMLConversion.toJOML(to), length, sog, floorHeight);
      this.lastPose = new PonderRopePose(JOMLConversion.toJOML(from), JOMLConversion.toJOML(to), length, sog, floorHeight);
      this.startPose = new PonderRopePose(JOMLConversion.toJOML(from), JOMLConversion.toJOML(to), length, sog, floorHeight);
      this.scenePose = new PonderRopePose(JOMLConversion.toJOML(from), JOMLConversion.toJOML(to), length, sog, floorHeight);
   }

   public RopeStrandElement(class_243 from, class_243 to, double length, double sog) {
      this.pose = new PonderRopePose(JOMLConversion.toJOML(from), JOMLConversion.toJOML(to), length, sog, -Float.MAX_VALUE);
      this.lastPose = new PonderRopePose(JOMLConversion.toJOML(from), JOMLConversion.toJOML(to), length, sog, -Float.MAX_VALUE);
      this.startPose = new PonderRopePose(JOMLConversion.toJOML(from), JOMLConversion.toJOML(to), length, sog, -Float.MAX_VALUE);
      this.scenePose = new PonderRopePose(JOMLConversion.toJOML(from), JOMLConversion.toJOML(to), length, sog, -Float.MAX_VALUE);
   }

   public void reset(PonderScene scene) {
      super.reset(scene);
      this.pose.set(this.startPose);
      this.lastPose.set(this.startPose);
   }

   public void lerp(class_243 from, class_243 to, double length, double sog, double t) {
      this.lastPose.set(this.pose);
      this.pose.lerp(from, to, length, sog, t);
   }

   public void set(PonderRopePose pose) {
      this.lastPose.set(this.pose);
      this.pose.set(pose);
   }

   public ModifyRopeInstruction modify(int duration) {
      return new ModifyRopeInstruction(duration, this);
   }

   protected void renderLast(PonderLevel world, class_4597 buffer, class_332 graphics, float fade, float pt) {
      SuperByteBuffer middle = CachedBuffers.block(AllBlocks.ROPE.getDefaultState());
      SuperByteBuffer knot = CachedBuffers.block(AllBlocks.ROPE.getDefaultState());
      class_4588 vb = buffer.getBuffer(class_1921.method_23577());
      class_4587 ps = graphics.method_51448();
      PonderRopePose currentPose = new PonderRopePose();
      currentPose.set(this.lastPose);
      currentPose.lerp(this.pose, pt);
      List<Vector3d> points = new ObjectArrayList();
      Vector3d currentPos = new Vector3d();
      int knots = (int)Math.ceil(currentPose.length) + 1;
      double extra = currentPose.length - knots;

      for (int i = 0; i < knots; i++) {
         double t = 1.0 - i / (knots + extra);
         Vector3d pos = currentPose.start.lerp(currentPose.end, Math.max(0.0, t), currentPos);
         double y = Math.pow(t - 0.5, 2.0) * 4.0;
         pos.sub(0.0, class_3532.method_15350(1.0 - y, 0.0, 1.0) * currentPose.sog, 0.0);
         pos.set(pos.x, Math.max(pos.y, currentPose.floorHeight), pos.z);
         points.add(new Vector3d(pos));
      }

      ObjectArrayList<RopeStrandElement.RopeRenderPoint> renderPoints = buildRenderPoints(pt, points);
      ps.method_22903();
      this.applyFade(ps, pt);
      ps.method_22904(currentPose.start.x, currentPose.start.y, currentPose.start.z);

      for (int i = 1; i < renderPoints.size(); i++) {
         RopeStrandElement.RopeRenderPoint renderPoint0 = (RopeStrandElement.RopeRenderPoint)renderPoints.get(i - 1);
         RopeStrandElement.RopeRenderPoint renderPoint1 = (RopeStrandElement.RopeRenderPoint)renderPoints.get(i);
         Vector3d globalRenderPos = new Vector3d(renderPoint0.position());
         Vector3d renderPos = renderPoint0.position();
         Quaternionf orientation = renderPoint0.orientation();
         double length = renderPoint1.position().distance(renderPoint0.position());
         ps.method_22903();
         ps.method_22904(renderPos.x - currentPose.start.x, renderPos.y - currentPose.start.y, renderPos.z - currentPose.start.z);
         ps.method_22907(orientation);
         ps.method_22904(-0.5, -0.5, -0.5);
         class_2338 pos = class_2338.method_49637(globalRenderPos.x, globalRenderPos.y, globalRenderPos.z);
         int worldLight = 240;
         knot.light(240).renderInto(ps, vb);
         ps.method_22903();
         ps.method_22904(0.0, 0.5, 0.0);
         ps.method_22905(1.0F, (float)length, 1.0F);
         middle.light(240).renderInto(ps, vb);
         ps.method_22909();
         if (renderPoint1 == renderPoints.getLast()) {
            ps.method_22904(0.0, length, 0.0);
            knot.light(240).renderInto(ps, vb);
         }

         ps.method_22909();
      }

      ps.method_22909();
   }

   @NotNull
   private static ObjectArrayList<RopeStrandElement.RopeRenderPoint> buildRenderPoints(float partialTick, List<Vector3d> inputPoints) {
      ObjectArrayList<RopeStrandElement.RopeRenderPoint> ropeRenderPoints = new ObjectArrayList();
      ObjectArrayList<Vector3d> points = new ObjectArrayList(inputPoints);

      while (points.size() >= 2 && ((Vector3d)points.getFirst()).distanceSquared((Vector3dc)points.get(1)) < 1.0E-6) {
         points.removeFirst();
      }

      if (points.size() <= 1) {
         return new ObjectArrayList();
      } else {
         Vector3dc pointZeroPosition = (Vector3dc)points.get(0);
         Vector3dc pointOnePosition = (Vector3dc)points.get(1);
         Vector3d normal = pointOnePosition.sub(pointZeroPosition, new Vector3d()).normalize();
         Quaternionf runningRotation;
         if (normal.dot(OrientedBoundingBox3d.UP) < 0.0) {
            runningRotation = SimMathUtils.getQuaternionfFromVectorRotation(new Vector3d(0.0, -1.0, 0.0), normal);
            runningRotation.rotateZ((float) Math.PI);
         } else {
            runningRotation = SimMathUtils.getQuaternionfFromVectorRotation(new Vector3d(0.0, 1.0, 0.0), normal);
         }

         ropeRenderPoints.add(new RopeStrandElement.RopeRenderPoint(new Quaternionf(runningRotation), new Vector3d(pointZeroPosition)));
         Vector3d runningNormal = new Vector3d();

         for (int i = 2; i < points.size(); i++) {
            Vector3d pointA = (Vector3d)points.get(i - 1);
            Vector3d pointB = (Vector3d)points.get(i);
            runningNormal.set(pointB).sub(pointA).normalize();
            if (runningNormal.dot(OrientedBoundingBox3d.UP) < -0.15) {
               runningRotation.set(SimMathUtils.getQuaternionfFromVectorRotation(new Vector3d(0.0, -1.0, 0.0), runningNormal));
               runningRotation.rotateZ((float) Math.PI);
            } else {
               runningRotation.set(SimMathUtils.getQuaternionfFromVectorRotation(new Vector3d(0.0, 1.0, 0.0), runningNormal));
            }

            ropeRenderPoints.add(new RopeStrandElement.RopeRenderPoint(new Quaternionf(runningRotation), pointA));
            normal.set(runningNormal);
         }

         ropeRenderPoints.add(new RopeStrandElement.RopeRenderPoint(new Quaternionf(runningRotation), (Vector3d)points.getLast()));
         return ropeRenderPoints;
      }
   }

   public record RopeRenderPoint(Quaternionf orientation, Vector3d position) {
   }
}
