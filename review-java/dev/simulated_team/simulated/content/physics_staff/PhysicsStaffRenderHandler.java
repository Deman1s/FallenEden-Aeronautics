package dev.simulated_team.simulated.content.physics_staff;

import com.simibubi.create.AllSpecialTextures;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.mixinterface.clip_overwrite.LevelPoseProviderExtension;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.SimulatedClient;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.index.SimRenderTypes;
import foundry.veil.api.client.color.Color;
import foundry.veil.api.client.render.MatrixStack;
import foundry.veil.api.event.VeilRenderLevelStageEvent.Stage;
import java.util.List;
import java.util.UUID;
import net.createmod.catnip.outliner.Outliner;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_4588;
import net.minecraft.class_4604;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_239.class_240;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_4597.class_4598;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4fc;
import org.joml.Vector3dc;

public class PhysicsStaffRenderHandler {
   @Nullable
   private static class_2338 hoverBlockPos = null;

   public static void renderSelectionBox(
      Stage stage,
      class_761 renderer,
      class_4598 bufferSource,
      MatrixStack ps,
      Matrix4fc frustrumMat,
      Matrix4fc projectionMat,
      int renderTick,
      class_9779 tracker,
      class_4184 camera,
      class_4604 frustrum
   ) {
      if (stage == Stage.AFTER_TRANSLUCENT_BLOCKS && !class_310.method_1551().field_1690.field_1842) {
         ps.matrixPush();
         SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER.onRender(ps.toPoseStack());
         ps.matrixPop();
         class_310 minecraft = class_310.method_1551();
         class_746 player = minecraft.field_1724;
         if (player.method_5998(class_1268.field_5808).method_31574((class_1792)SimItems.PHYSICS_STAFF.get())
            || player.method_5998(class_1268.field_5810).method_31574((class_1792)SimItems.PHYSICS_STAFF.get())) {
            class_243 cameraPos = camera.method_19326();
            class_1937 level = player.method_37908();
            renderAllLocks(bufferSource, ps, level, cameraPos);
            updateHoverPos(minecraft, player);
            if (hoverBlockPos != null) {
               Color color = new Color(0.7490196F, 0.7490196F, 0.7490196F, 1.0F);
               Outliner.getInstance()
                  .showCluster("physicsStaffSelection", List.of(hoverBlockPos))
                  .colored(color.rgb())
                  .disableLineNormals()
                  .lineWidth(0.03125F)
                  .withFaceTexture(() -> AllSpecialTextures.CHECKERED.getLocation());
            }
         }
      }
   }

   private static void updateHoverPos(class_310 minecraft, class_746 player) {
      class_638 level = minecraft.field_1687;
      float partialTicks = minecraft.method_60646().method_60637(false);
      hoverBlockPos = null;
      PhysicsStaffClientHandler.ClientDragSession dragSession = SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER.getDragSession();
      if (dragSession != null) {
         Vector3dc localAnchor = dragSession.dragLocalAnchor();
         hoverBlockPos = class_2338.method_49637(localAnchor.x(), localAnchor.y(), localAnchor.z());
      } else {
         LevelPoseProviderExtension extension = (LevelPoseProviderExtension)level;
         extension.sable$pushPoseSupplier(x -> ((ClientSubLevel)x).renderPose());
         class_239 hit = player.method_5745(PhysicsStaffItem.RANGE, partialTicks, false);
         extension.sable$popPoseSupplier();
         if (hit instanceof class_3965 blockHitResult && blockHitResult.method_17783() != class_240.field_1333) {
            class_243 hitLocation = hit.method_17784();
            SubLevel subLevel = Sable.HELPER.getContaining(level, hitLocation);
            if (subLevel != null) {
               hoverBlockPos = blockHitResult.method_17777();
            }
         }
      }
   }

   private static void renderAllLocks(class_4598 bufferSource, MatrixStack ps, class_1937 level, class_243 cameraPos) {
      class_310 client = class_310.method_1551();
      List<UUID> locks = SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER.getLocks(level);
      SubLevelContainer container = SubLevelContainer.getContainer(level);

      for (UUID lock : locks) {
         if (container.getSubLevel(lock) instanceof ClientSubLevel clientSubLevel) {
            ps.matrixPush();
            Vector3dc renderPos = clientSubLevel.renderPose().position();
            ps.translate(renderPos.x() - cameraPos.method_10216(), renderPos.y() - cameraPos.method_10214(), renderPos.z() - cameraPos.method_10215());
            ps.rotate(client.method_1561().method_24197());
            class_4588 buffer = bufferSource.getBuffer(SimRenderTypes.lock());
            class_4665 pose = ps.pose();
            int color = -1;
            buffer.method_56824(pose, -0.5F, -0.5F, 0.0F).method_39415(-1).method_22913(0.0F, 1.0F).method_60803(15728880);
            buffer.method_56824(pose, -0.5F, 0.5F, 0.0F).method_39415(-1).method_22913(0.0F, 0.0F).method_60803(15728880);
            buffer.method_56824(pose, 0.5F, 0.5F, 0.0F).method_39415(-1).method_22913(1.0F, 0.0F).method_60803(15728880);
            buffer.method_56824(pose, 0.5F, -0.5F, 0.0F).method_39415(-1).method_22913(1.0F, 1.0F).method_60803(15728880);
            ps.matrixPop();
         }
      }
   }
}
