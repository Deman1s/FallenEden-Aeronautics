package dev.simulated_team.simulated.content.physics_staff;

import com.mojang.blaze3d.systems.RenderSystem;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModel;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModelRenderer;
import com.simibubi.create.foundation.item.render.PartialItemModelRenderer;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.simulated_team.simulated.SimulatedClient;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.index.SimRenderTypes;
import dev.simulated_team.simulated.util.SimDistUtil;
import dev.simulated_team.simulated.util.SimMathUtils;
import foundry.veil.Veil;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.UUID;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.irisshaders.iris.Iris;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4722;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class PhysicsStaffItemRenderer extends CustomRenderedItemModelRenderer {
   private static final Vector3d focusPos = new Vector3d();
   private static final Matrix4f itemProjMat = new Matrix4f();

   public static class_243 getFirstPersonFocusPos(float pt) {
      class_757 gameRenderer = class_310.method_1551().field_1773;
      class_4184 camera = gameRenderer.method_19418();
      Vector3d focusPoint = new Vector3d(focusPos);
      Quaternionf orientation = camera.method_23767();
      orientation.transformInverse(focusPoint);
      Vector4f v4 = new Vector4f((float)focusPoint.x, (float)focusPoint.y, (float)focusPoint.z, 1.0F);
      Matrix4f actualProjMat = gameRenderer.method_22973(gameRenderer.method_3196(camera, AnimationTickHolder.getPartialTicks(), true));
      actualProjMat.invert(new Matrix4f()).transform(v4);
      itemProjMat.transform(v4);
      focusPoint.set(v4.x, v4.y, v4.z);
      orientation.transform(focusPoint);
      double fov = gameRenderer.method_3196(camera, pt, true);
      focusPoint.mul(100.0 / fov);
      return JOMLConversion.toMojang(focusPoint);
   }

   protected void render(
      class_1799 stack,
      CustomRenderedItemModel model,
      PartialItemModelRenderer renderer,
      class_811 context,
      class_4587 ms,
      class_4597 buffer,
      int light,
      int overlay
   ) {
      float openAmount = 0.0F;
      float cubeScale = 0.0F;
      PhysicsStaffClientHandler clientHandler = SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER;
      class_310 minecraft = class_310.method_1551();
      float partialTicks = AnimationTickHolder.getPartialTicks();
      class_1657 player = SimDistUtil.getClientPlayer();
      if (player != null && (context.method_29998() || context == class_811.field_4323 || context == class_811.field_4320)) {
         if (player.method_6047() != stack && player.method_6079() != stack) {
            ObjectIterator tiltAmount = clientHandler.beams.keySet().iterator();

            while (tiltAmount.hasNext()) {
               UUID playerUUID = (UUID)tiltAmount.next();
               class_1657 otherPlayer = minecraft.field_1687.method_18470(playerUUID);
               if (otherPlayer != null && (otherPlayer.method_6047() == stack || otherPlayer.method_6079() == stack)) {
                  openAmount = class_3532.method_16439(
                     partialTicks,
                     ((PhysicsStaffClientHandler.PhysicsBeam)clientHandler.beams.get(playerUUID)).previousExtension,
                     ((PhysicsStaffClientHandler.PhysicsBeam)clientHandler.beams.get(playerUUID)).extension
                  );
                  cubeScale = class_3532.method_16439(
                     partialTicks,
                     ((PhysicsStaffClientHandler.PhysicsBeam)clientHandler.beams.get(playerUUID)).previousCubeScale,
                     ((PhysicsStaffClientHandler.PhysicsBeam)clientHandler.beams.get(playerUUID)).cubeScale
                  );
                  break;
               }
            }
         } else {
            openAmount = class_3532.method_16439(partialTicks, clientHandler.previousExtension, clientHandler.extension);
            cubeScale = class_3532.method_16439(partialTicks, clientHandler.previousCubeScale, clientHandler.cubeScale);
         }
      }

      float tiltAmount = class_3532.method_16439(partialTicks, clientHandler.previousTilt, clientHandler.tilt);
      Quaternionf utilQuat = new Quaternionf();
      boolean shadersActive = Veil.IRIS && Iris.getCurrentPack().isPresent();
      if (context.method_29998()) {
         if (clientHandler.getDragSession() != null) {
            PhysicsStaffClientHandler.ClientDragSession dragSession = clientHandler.getDragSession();
            Quaternionf rotation = minecraft.field_1773.method_19418().method_23767();
            Vector3d globalAnchor = ((ClientSubLevel)dragSession.dragSubLevel()).renderPose().transformPosition(new Vector3d(dragSession.dragLocalAnchor()));
            Vector3d dirToAnchor = globalAnchor.sub(JOMLConversion.toJOML(player.method_5836(partialTicks))).normalize();
            rotation.transformInverse(dirToAnchor);
            Quaternionf quat = SimMathUtils.getQuaternionfFromVectorRotation(new Vector3d(0.0, 0.0, -1.0), dirToAnchor);
            ms.method_22907(utilQuat.identity().rotateY((float) (-Math.PI / 2)));
            ms.method_22907(quat.slerp(utilQuat.identity(), 0.6F));
            ms.method_22907(utilQuat.identity().rotateY((float) (Math.PI / 2)));
         }

         float tiltMultiplier = context == class_811.field_4321 ? -1.0F : 1.0F;
         ms.method_22907(utilQuat.identity().rotateZ((float)Math.toRadians((tiltAmount * 0.5 + 0.5) * -61.0) * tiltMultiplier));
      }

      renderer.render(model.getOriginalModel(), class_4722.method_24074(), light);
      renderer.render(SimPartialModels.PHYSICS_STAFF_CORE.get(), SimRenderTypes.itemGlowingSolid(shadersActive), 15728880);
      renderer.render(SimPartialModels.PHYSICS_STAFF_CORE_GLOW.get(), SimRenderTypes.itemGlowingTranslucent(shadersActive), 15728880);
      float worldTime = AnimationTickHolder.getRenderTime() / 20.0F;
      ms.method_22903();
      ms.method_22904(0.0, 0.40625, 0.0);
      renderer.render(SimPartialModels.PHYSICS_STAFF_RING.get(), class_4722.method_24074(), light);
      ms.method_22909();
      ms.method_22904(0.0, 0.5625, 0.0);

      for (int i = 0; i < 2; i++) {
         ms.method_22903();
         ms.method_22907(class_7833.field_40716.rotationDegrees(i * 180));
         ms.method_22904(-0.1875, 0.0, 0.0);
         ms.method_22907(class_7833.field_40718.rotationDegrees(openAmount * 20.0F));
         renderer.render(SimPartialModels.PHYSICS_STAFF_SIGMA.get(), class_4722.method_24074(), light);
         ms.method_22909();
      }

      ms.method_22904(0.0, 0.375, 0.0);
      if (context.method_29998()) {
         if (clientHandler.getDragSession() != null) {
            clientHandler.lastCubeOrientation.set(clientHandler.getDragSession().dragOrientation());
         }

         Matrix4f m = new Matrix4f(ms.method_23760().method_23761());
         m.m30(0.0F).m31(0.0F).m32(0.0F);
         m.invert();
         m.rotate(clientHandler.lastCubeOrientation);
         ms.method_34425(m);
      }

      cubeScale = class_3532.method_16439(cubeScale, -0.05F, 1.0F);
      cubeScale = class_3532.method_15363(cubeScale, 0.0F, 1.0F);
      cubeScale *= 0.8F;
      ms.method_22905(cubeScale, cubeScale, cubeScale);
      renderer.render(SimPartialModels.PHYSICS_STAFF_INNER_CUBE.get(), SimRenderTypes.itemGlowingSolid(shadersActive), 15728880);
      if (context.method_29998()) {
         Vector3f focusPoint = new Vector3f();
         ms.method_23760().method_23761().transformPosition(focusPoint);
         itemProjMat.set(RenderSystem.getProjectionMatrix());
         focusPos.set(focusPoint.x, focusPoint.y, focusPoint.z);
      }

      ms.method_22905(1.2F, 1.2F, 1.2F);
      renderer.render(SimPartialModels.PHYSICS_STAFF_OUTER_CUBE.get(), SimRenderTypes.itemGlowingTranslucent(shadersActive), 15728880);
      if (Veil.IRIS && !shadersActive) {
         class_310.method_1551().method_22940().method_23000().method_22993();
      }
   }
}
