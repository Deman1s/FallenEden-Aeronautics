package dev.simulated_team.simulated.content.entities.launched_plunger;

import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.content.items.plunger_launcher.PlungerLauncherItemRenderer;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.index.SimRenderTypes;
import dev.simulated_team.simulated.util.CatmulRomSpline;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1007;
import net.minecraft.class_1297;
import net.minecraft.class_1920;
import net.minecraft.class_1921;
import net.minecraft.class_2246;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4604;
import net.minecraft.class_742;
import net.minecraft.class_757;
import net.minecraft.class_761;
import net.minecraft.class_7833;
import net.minecraft.class_897;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_5617.class_5618;
import org.joml.Matrix4f;
import org.joml.Quaterniondc;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class LaunchedPlungerEntityRenderer extends class_897<LaunchedPlungerEntity> {
   private static final Quaternionf POSITIVE_Y = new Quaternionf().setAngleAxis(Math.PI / 2, 1.0, 0.0, 0.0);
   private static final Quaternionf NEGATIVE_Y = new Quaternionf().setAngleAxis(-Math.PI / 2, 1.0, 0.0, 0.0);
   private static final Matrix4f FRUSTUM = new Matrix4f();
   private static final Matrix4f PROJECTION = new Matrix4f();
   private static final Quaternionf ORIENTATION = new Quaternionf();
   private static final Quaternionf NEXT_ORIENTATION = new Quaternionf();
   private static final Vector3f POS = new Vector3f();
   private static final Vector3f NORMAL = new Vector3f();
   private static final Vector3f NEXT_NORMAL = new Vector3f();
   private static final Vector3f FACE_NORMAL = new Vector3f();
   private static final Vector3f TARGET = new Vector3f();
   private static final Vector3f SELF = new Vector3f();
   private static final List<class_243> CABLE_POINTS = new ArrayList<>();
   private static final List<class_243> PREV_CABLE_POINTS = new ArrayList<>();
   private static final class_2339 LIGHT_POS = new class_2339();

   public LaunchedPlungerEntityRenderer(class_5618 context) {
      super(context);
   }

   public static class_243 getFirstPersonFocusPos(float pt) {
      class_757 gameRenderer = class_310.method_1551().field_1773;
      class_4184 camera = gameRenderer.method_19418();
      Vector3d focusPoint = new Vector3d(PlungerLauncherItemRenderer.focusPos);
      Quaternionf orientation = camera.method_23767();
      orientation.transformInverse(focusPoint);
      Vector4f v4 = new Vector4f((float)focusPoint.x, (float)focusPoint.y, (float)focusPoint.z, 1.0F);
      Matrix4f actualProjMat = gameRenderer.method_22973(gameRenderer.method_3196(camera, AnimationTickHolder.getPartialTicks(), true));
      actualProjMat.invert(new Matrix4f()).transform(v4);
      PlungerLauncherItemRenderer.itemProjMat.transform(v4);
      class_243 cameraPosition = camera.method_19326();
      focusPoint.set(v4.x, v4.y, v4.z);
      orientation.transform(focusPoint);
      double fov = gameRenderer.method_3196(camera, pt, true);
      focusPoint.mul(100.0 / fov);
      focusPoint.add(cameraPosition.field_1352, cameraPosition.field_1351, cameraPosition.field_1350);
      return JOMLConversion.toMojang(focusPoint);
   }

   public void render(LaunchedPlungerEntity entity, float f, float pt, class_4587 poseStack, class_4597 multiBufferSource, int light) {
      super.method_3936(entity, f, pt, poseStack, multiBufferSource, light);
      LaunchedPlungerEntity other = entity.getOther();
      class_243 selfNormal = class_243.field_1353;
      class_243 perpendicularNormal = class_243.field_1353;
      class_2350 dir = entity.getData(LaunchedPlungerEntity.PLUNGED_DIRECTION);
      if (entity.isPlunged()) {
         selfNormal = class_243.method_24954(dir.method_10163());
         if (dir.method_10166().method_10179()) {
            perpendicularNormal = class_243.method_24954(class_2350.field_11036.method_10163());
         } else {
            perpendicularNormal = class_243.method_24954(class_2350.field_11043.method_10163());
         }
      } else {
         selfNormal = entity.method_5631(
               -class_3532.method_16439(pt, entity.field_6004, entity.method_36455()), -class_3532.method_16439(pt, entity.field_5982, entity.method_36454())
            )
            .method_22882();
         perpendicularNormal = entity.method_5631(
               -class_3532.method_16439(pt, entity.field_6004, entity.method_36455()),
               -class_3532.method_16439(pt, entity.field_5982, entity.method_36454()) - 90.0F
            )
            .method_22882();
      }

      poseStack.method_22903();
      class_243 oldPos = new class_243(entity.field_6014, entity.field_6036, entity.field_5969);
      class_243 newPos = entity.method_19538();
      float scalingFactor = 0.6F;
      SubLevel subLevel = Sable.HELPER.getContainingClient(newPos);
      if (subLevel != null) {
         ClientSubLevel clientSubLevel = (ClientSubLevel)subLevel;
         Pose3dc clientPos = clientSubLevel.renderPose(pt);
         newPos = clientPos.transformPosition(newPos);
         selfNormal = clientPos.transformNormal(selfNormal);
         perpendicularNormal = clientPos.transformNormal(perpendicularNormal);
         Quaterniondc quaterniondc = clientPos.orientation();
         poseStack.method_22907(new Quaternionf(quaterniondc.x(), quaterniondc.y(), quaterniondc.z(), quaterniondc.w()).conjugate());
      }

      SubLevel oldSubLevel = Sable.HELPER.getContainingClient(oldPos);
      if (oldSubLevel != null) {
         ClientSubLevel clientSubLevel = (ClientSubLevel)oldSubLevel;
         Pose3dc clientPos = clientSubLevel.renderPose(pt);
         oldPos = clientPos.transformPosition(oldPos);
      }

      class_243 renderPos = oldPos.method_35590(newPos, pt);
      class_243 pos = renderPos.method_1019(selfNormal.method_1021(0.6F));
      poseStack.method_22904(-renderPos.field_1352, -renderPos.field_1351, -renderPos.field_1350);
      class_243 target;
      if (other != null) {
         class_243 otherNormal = class_243.field_1353;
         if (other.isPlunged()) {
            class_2350 otherDir = other.getData(LaunchedPlungerEntity.PLUNGED_DIRECTION);
            otherNormal = class_243.method_24954(otherDir.method_10163());
         } else {
            otherNormal = other.method_5631(
                  -class_3532.method_16439(pt, other.field_6004, other.method_36455()), -class_3532.method_16439(pt, other.field_5982, other.method_36454())
               )
               .method_22882();
         }

         class_243 targetOldPos = new class_243(other.field_6014, other.field_6036, other.field_5969);
         class_243 targetNewPos = other.method_19538();
         if (other.method_31481()) {
            targetOldPos = (class_243)entity.method_5841().method_12789(LaunchedPlungerEntity.TARGET_POS);
            targetNewPos = targetOldPos;
         }

         SubLevel targetSublevel = Sable.HELPER.getContainingClient(targetNewPos);
         if (targetSublevel != null) {
            targetNewPos = ((ClientSubLevel)targetSublevel).renderPose(pt).transformPosition(targetNewPos);
            otherNormal = ((ClientSubLevel)targetSublevel).renderPose(pt).transformNormal(otherNormal);
         }

         SubLevel targetOldSublevel = Sable.HELPER.getContainingClient(other.method_30950(pt));
         if (targetOldSublevel != null) {
            targetOldPos = ((ClientSubLevel)targetOldSublevel).renderPose(pt).transformPosition(targetOldPos);
         }

         target = targetOldPos.method_35590(targetNewPos, pt).method_1019(otherNormal.method_1021(0.6F));
      } else {
         class_1297 owner = entity.method_24921();
         if (entity.<Optional>getData(LaunchedPlungerEntity.OTHER_PLUNGER).isEmpty()
            && owner == class_310.method_1551().field_1724
            && class_310.method_1551().field_1690.method_31044().method_31034()) {
            target = getFirstPersonFocusPos(pt);
         } else if (owner instanceof class_742 player && entity.<Optional>getData(LaunchedPlungerEntity.OTHER_PLUNGER).isEmpty()) {
            class_1007 playerrenderer = (class_1007)class_310.method_1551().method_1561().method_3953(player);
            float headYDirection = class_3532.method_16439(pt, player.field_6259, player.field_6241);
            float bodyDifference = Math.abs(headYDirection - player.method_60951(pt)) / 50.0F;
            float headXDirection = class_3532.method_16439(pt, player.field_6004, player.method_36455());
            float lookDelta = Math.abs(class_3532.method_37959(headXDirection, 90.0F, 0.0F, 1.0F, 0.0F));
            headYDirection = class_3532.method_16439(lookDelta, headYDirection, player.method_60951(pt));
            class_243 viewDirection = player.method_5631(headXDirection, headYDirection);
            class_243 handDirection = player.method_5631(0.0F, headYDirection + 90.0F);
            target = player.method_30950(pt)
               .method_1031(0.0, 1.28, 0.0)
               .method_1019(viewDirection.method_1021(0.875))
               .method_1019(handDirection.method_1021(Math.abs(class_3532.method_37959(headXDirection, 90.0F, 0.0F, 0.325F, 0.0F)) * 1.0F));
         } else {
            target = class_243.field_1353;
         }
      }

      Vector3f firstRotation = new Vector3f();
      Vector3f secondRotation = new Vector3f();
      Vector3f finalRotation = new Vector3f();
      poseStack.method_22909();
      if ((entity.<Boolean>getData(LaunchedPlungerEntity.IS_FIRST) || other == null || other.method_31481()) && !target.equals(class_243.field_1353)) {
         float renderTime = entity.field_6012 + pt + entity.getAnimationOffset();
         List<class_243> points = new ObjectArrayList();
         class_243 start = pos;
         class_243 toTarget = target.method_1020(pos);
         class_243 normalizedScalar = toTarget.method_1029();
         float length = (float)renderPos.method_1022(target);
         points.add(pos);
         if (length < 1000.0) {
            for (float j = 0.01F; j < length; j += 0.5F) {
               finalRotation.set(0.0F, 0.0F, 0.0F);
               float delta = j / length;
               class_243 point = start.method_1019(toTarget.method_1021(delta));
               firstRotation.set(
                  Math.cos(renderTime / 10.0F + j) * (1.0 - Math.abs(normalizedScalar.field_1352)),
                  Math.cos(renderTime / 10.0F + j) * (1.0 - Math.abs(normalizedScalar.field_1351)),
                  Math.cos(renderTime / 10.0F + j / 2.0F) * (1.0 - Math.abs(normalizedScalar.field_1350))
               );
               secondRotation.set(
                  Math.sin(renderTime / 10.0F + j / 4.0F) * (1.0 - Math.abs(normalizedScalar.field_1352)) * 2.0,
                  Math.sin(renderTime / 10.0F + j / 4.0F) * (1.0 - Math.abs(normalizedScalar.field_1351)),
                  Math.sin(renderTime / 10.0F + j / 4.0F) * (1.0 - Math.abs(normalizedScalar.field_1350))
               );
               finalRotation.add(firstRotation);
               finalRotation.add(secondRotation);
               finalRotation.mul(
                  Math.max(0.0F, 1.0F - (entity.field_6012 + pt) / 40.0F - (entity.getPlungedTime() + (entity.getPlungedTime() > 0 ? pt : 0.0F)) / 8.0F)
               );
               finalRotation.mul((float)(1.0 - Math.pow(2.0F * delta - 1.0F, 2.0)));
               points.add(point.method_1023(finalRotation.x, finalRotation.y, finalRotation.z));
            }
         }

         points.add(start.method_1019(toTarget));
         points.add(start.method_1019(toTarget));
         renderRope(points, multiBufferSource, class_310.method_1551().field_1687, poseStack);
      }

      double distanceIncludingSublevels = pos.method_1022(target);
      PoseTransformStack stack = TransformStack.of(poseStack);
      poseStack.method_22903();
      if (entity.isPlunged()) {
         stack.rotate(dir.method_23224());
      } else {
         poseStack.method_22907(class_7833.field_40716.rotationDegrees(class_3532.method_16439(pt, entity.field_5982, entity.method_36454()) - 90.0F));
         poseStack.method_22907(class_7833.field_40718.rotationDegrees(class_3532.method_16439(pt, entity.field_6004, entity.method_36455())));
         stack.rotateZDegrees(90.0F);
      }

      stack.rotateXDegrees(-90.0F);
      stack.scale(1.75F, 1.75F, 1.75F);
      stack.translate(0.0F, 0.0F, 0.15625F);
      class_4588 vb = multiBufferSource.getBuffer(class_1921.method_23577());
      SuperByteBuffer body = CachedBuffers.partial(SimPartialModels.LAUNCHED_PLUNGER_BODY, class_2246.field_10124.method_9564());
      SuperByteBuffer spool = CachedBuffers.partial(SimPartialModels.LAUNCHED_PLUNGER_SPOOL, class_2246.field_10124.method_9564());
      SuperByteBuffer joint = CachedBuffers.partial(SimPartialModels.LAUNCHED_PLUNGER_JOINT, class_2246.field_10124.method_9564());
      stack.rotateZDegrees(90.0F);
      body.light(light).renderInto(poseStack, vb);
      FACE_NORMAL.set(selfNormal.field_1352, selfNormal.field_1351, selfNormal.field_1350);
      SELF.set(pos.field_1352, pos.field_1351, pos.field_1350);
      TARGET.set(target.field_1352, target.field_1351, target.field_1350);
      TARGET.add(SELF.mul(-1.0F)).normalize();
      POS.set(perpendicularNormal.field_1352, perpendicularNormal.field_1351, perpendicularNormal.field_1350);
      float angle = 0.0F;
      if (entity.<Boolean>getData(LaunchedPlungerEntity.IS_PLUNGED)) {
         angle = (float)(POS.angleSigned(TARGET, FACE_NORMAL) + (Math.PI / 2));
      }

      if (Float.isNaN(angle)) {
         angle = 0.0F;
      }

      poseStack.method_22903();
      stack.rotateZDegrees((float)Math.toDegrees(angle));
      joint.light(light).renderInto(poseStack, vb);
      stack.translate(0.0F, 0.0F, 0.1875F);
      stack.rotateXDegrees((float)distanceIncludingSublevels * 90.0F * 2.6F);
      spool.light(light).renderInto(poseStack, vb);
      poseStack.method_22909();
      poseStack.method_22909();
   }

   public static void renderRope(List<class_243> positions, class_4597 multiBufferSource, class_1920 level, class_4587 poseStack) {
      class_243 first = positions.getFirst();
      Vector3d origin = new Vector3d();
      class_243 cameraPosition = class_310.method_1551().field_1773.method_19418().method_19326();
      class_1921 renderType = SimRenderTypes.rope();
      class_4588 builder = multiBufferSource.getBuffer(renderType);
      CABLE_POINTS.clear();

      for (class_243 position : positions) {
         CABLE_POINTS.add(position.method_1020(cameraPosition));
      }

      List<class_243> splinePoints = CatmulRomSpline.generateSpline(CABLE_POINTS, 4);
      int color = -1;
      float constantRadius = 0.0625F;
      float u = 0.125F;
      float v = 0.0F;

      for (int i = 0; i < splinePoints.size() - 1; i++) {
         float delta = (float)i / (splinePoints.size() - 1);
         float nextDelta = (float)(i + 1) / (splinePoints.size() - 1);
         float cableRadius = 0.0625F - 0.001F * delta;
         float nextCableRadius = 0.0625F - 0.001F * nextDelta;
         class_243 point = splinePoints.get(i);
         class_243 nextPoint = splinePoints.get(i + 1);
         double x = point.field_1352;
         double y = point.field_1351;
         double z = point.field_1350;
         double nextX = nextPoint.field_1352;
         double nextY = nextPoint.field_1351;
         double nextZ = nextPoint.field_1350;
         if (i < splinePoints.size() - 2) {
            calculateOrientation(NEXT_ORIENTATION, nextX, nextY, nextZ, splinePoints.get(i + 2));
         } else {
            NEXT_ORIENTATION.set(ORIENTATION);
         }

         int lightStart = class_761.method_23794(
            level, LIGHT_POS.method_10102(x + cameraPosition.field_1352, y + cameraPosition.field_1351, z + cameraPosition.field_1350)
         );
         int lightEnd = class_761.method_23794(
            level, LIGHT_POS.method_10102(nextX + cameraPosition.field_1352, nextY + cameraPosition.field_1351, nextZ + cameraPosition.field_1350)
         );
         double length = Math.sqrt((nextX - x) * (nextX - x) + (nextY - y) * (nextY - y) + (nextZ - z) * (nextZ - z));
         float nextV = v + (float)(length * 1.0625);
         ORIENTATION.transform(NORMAL.set(0.0F, -1.0F, 0.0F));
         NEXT_ORIENTATION.transform(NEXT_NORMAL.set(0.0F, -1.0F, 0.0F));
         NEXT_ORIENTATION.transform(POS.set(-nextCableRadius, -nextCableRadius, 0.0F));
         builder.method_22912((float)(nextX - origin.x() + POS.x), (float)(nextY - origin.y() + POS.y), (float)(nextZ - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.0F, nextV)
            .method_60803(lightEnd)
            .method_22914(NEXT_NORMAL.x, NEXT_NORMAL.y, NEXT_NORMAL.z);
         ORIENTATION.transform(POS.set(-cableRadius, -cableRadius, 0.0F));
         builder.method_22912((float)(x - origin.x() + POS.x), (float)(y - origin.y() + POS.y), (float)(z - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.0F, v)
            .method_60803(lightStart)
            .method_22914(NORMAL.x, NORMAL.y, NORMAL.z);
         ORIENTATION.transform(POS.set(cableRadius, -cableRadius, 0.0F));
         builder.method_22912((float)(x - origin.x() + POS.x), (float)(y - origin.y() + POS.y), (float)(z - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.125F, v)
            .method_60803(lightStart)
            .method_22914(NORMAL.x, NORMAL.y, NORMAL.z);
         NEXT_ORIENTATION.transform(POS.set(nextCableRadius, -nextCableRadius, 0.0F));
         builder.method_22912((float)(nextX - origin.x() + POS.x), (float)(nextY - origin.y() + POS.y), (float)(nextZ - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.125F, nextV)
            .method_60803(lightEnd)
            .method_22914(NEXT_NORMAL.x, NEXT_NORMAL.y, NEXT_NORMAL.z);
         ORIENTATION.transform(NORMAL.set(0.0F, 1.0F, 0.0F));
         NEXT_ORIENTATION.transform(NEXT_NORMAL.set(0.0F, 1.0F, 0.0F));
         ORIENTATION.transform(POS.set(-cableRadius, cableRadius, 0.0F));
         builder.method_22912((float)(x - origin.x() + POS.x), (float)(y - origin.y() + POS.y), (float)(z - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.0F, v)
            .method_60803(lightStart)
            .method_22914(NORMAL.x, NORMAL.y, NORMAL.z);
         NEXT_ORIENTATION.transform(POS.set(-nextCableRadius, nextCableRadius, 0.0F));
         builder.method_22912((float)(nextX - origin.x() + POS.x), (float)(nextY - origin.y() + POS.y), (float)(nextZ - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.0F, nextV)
            .method_60803(lightEnd)
            .method_22914(NEXT_NORMAL.x, NEXT_NORMAL.y, NEXT_NORMAL.z);
         NEXT_ORIENTATION.transform(POS.set(nextCableRadius, nextCableRadius, 0.0F));
         builder.method_22912((float)(nextX - origin.x() + POS.x), (float)(nextY - origin.y() + POS.y), (float)(nextZ - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.125F, nextV)
            .method_60803(lightEnd)
            .method_22914(NEXT_NORMAL.x, NEXT_NORMAL.y, NEXT_NORMAL.z);
         ORIENTATION.transform(POS.set(cableRadius, cableRadius, 0.0F));
         builder.method_22912((float)(x - origin.x() + POS.x), (float)(y - origin.y() + POS.y), (float)(z - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.125F, v)
            .method_60803(lightStart)
            .method_22914(NORMAL.x, NORMAL.y, NORMAL.z);
         ORIENTATION.transform(NORMAL.set(-1.0F, 0.0F, 0.0F));
         NEXT_ORIENTATION.transform(NEXT_NORMAL.set(-1.0F, 0.0F, 0.0F));
         NEXT_ORIENTATION.transform(POS.set(-nextCableRadius, -nextCableRadius, 0.0F));
         builder.method_22912((float)(nextX - origin.x() + POS.x), (float)(nextY - origin.y() + POS.y), (float)(nextZ - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.125F, nextV)
            .method_60803(lightEnd)
            .method_22914(NEXT_NORMAL.x, NEXT_NORMAL.y, NEXT_NORMAL.z);
         NEXT_ORIENTATION.transform(POS.set(-nextCableRadius, nextCableRadius, 0.0F));
         builder.method_22912((float)(nextX - origin.x() + POS.x), (float)(nextY - origin.y() + POS.y), (float)(nextZ - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.0F, nextV)
            .method_60803(lightEnd)
            .method_22914(NEXT_NORMAL.x, NEXT_NORMAL.y, NEXT_NORMAL.z);
         ORIENTATION.transform(POS.set(-cableRadius, cableRadius, 0.0F));
         builder.method_22912((float)(x - origin.x() + POS.x), (float)(y - origin.y() + POS.y), (float)(z - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.0F, v)
            .method_60803(lightStart)
            .method_22914(NORMAL.x, NORMAL.y, NORMAL.z);
         ORIENTATION.transform(POS.set(-cableRadius, -cableRadius, 0.0F));
         builder.method_22912((float)(x - origin.x() + POS.x), (float)(y - origin.y() + POS.y), (float)(z - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.125F, v)
            .method_60803(lightStart)
            .method_22914(NORMAL.x, NORMAL.y, NORMAL.z);
         ORIENTATION.transform(NORMAL.set(1.0F, 0.0F, 0.0F));
         NEXT_ORIENTATION.transform(NEXT_NORMAL.set(1.0F, 0.0F, 0.0F));
         ORIENTATION.transform(POS.set(cableRadius, -cableRadius, 0.0F));
         builder.method_22912((float)(x - origin.x() + POS.x), (float)(y - origin.y() + POS.y), (float)(z - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.125F, v)
            .method_60803(lightStart)
            .method_22914(NORMAL.x, NORMAL.y, NORMAL.z);
         ORIENTATION.transform(POS.set(cableRadius, cableRadius, 0.0F));
         builder.method_22912((float)(x - origin.x() + POS.x), (float)(y - origin.y() + POS.y), (float)(z - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.0F, v)
            .method_60803(lightStart)
            .method_22914(NORMAL.x, NORMAL.y, NORMAL.z);
         NEXT_ORIENTATION.transform(POS.set(nextCableRadius, nextCableRadius, 0.0F));
         builder.method_22912((float)(nextX - origin.x() + POS.x), (float)(nextY - origin.y() + POS.y), (float)(nextZ - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.0F, nextV)
            .method_60803(lightEnd)
            .method_22914(NEXT_NORMAL.x, NEXT_NORMAL.y, NEXT_NORMAL.z);
         NEXT_ORIENTATION.transform(POS.set(nextCableRadius, -nextCableRadius, 0.0F));
         builder.method_22912((float)(nextX - origin.x() + POS.x), (float)(nextY - origin.y() + POS.y), (float)(nextZ - origin.z() + POS.z))
            .method_39415(-1)
            .method_22913(0.125F, nextV)
            .method_60803(lightEnd)
            .method_22914(NEXT_NORMAL.x, NEXT_NORMAL.y, NEXT_NORMAL.z);
         ORIENTATION.set(NEXT_ORIENTATION);
         v = nextV;
      }
   }

   private static void calculateOrientation(Quaternionf store, double x, double y, double z, class_243 nextPoint) {
      double dx = nextPoint.field_1352 - x;
      double dy = nextPoint.field_1351 - y;
      double dz = nextPoint.field_1350 - z;
      float factor = 0.0F;
      store.identity()
         .rotateAxis((float)Math.atan2(dx, dz), 0.0F, 1.0F, 0.0F)
         .rotateAxis((float)(Math.acos(dy / Math.sqrt(dx * dx + dy * dy + dz * dz)) - (Math.PI / 2)), 1.0F, 0.0F, 0.0F)
         .slerp(dy < 0.0 ? POSITIVE_Y : NEGATIVE_Y, 0.0F);
   }

   public class_2960 getTextureLocation(LaunchedPlungerEntity entity) {
      return class_2960.method_60656("missing");
   }

   public boolean shouldRender(LaunchedPlungerEntity entity, class_4604 frustum, double d, double e, double f) {
      return true;
   }
}
