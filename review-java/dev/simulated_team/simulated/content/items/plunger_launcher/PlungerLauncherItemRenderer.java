package dev.simulated_team.simulated.content.items.plunger_launcher;

import com.mojang.blaze3d.systems.RenderSystem;
import com.simibubi.create.content.equipment.zapper.ShootableGadgetRenderHandler;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModel;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModelRenderer;
import com.simibubi.create.foundation.item.render.PartialItemModelRenderer;
import com.simibubi.create.foundation.particle.AirParticleData;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.simulated_team.simulated.content.entities.launched_plunger.LaunchedPlungerEntity;
import dev.simulated_team.simulated.content.entities.launched_plunger.LaunchedPlungerEntityRenderer;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.mixin_interface.PlayerLaunchedPlungerExtension;
import net.createmod.catnip.math.VecHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1796;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_2246;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_746;
import net.minecraft.class_811;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3f;

public class PlungerLauncherItemRenderer extends CustomRenderedItemModelRenderer {
   public static final Vector3d focusPos = new Vector3d();
   public static final Matrix4f itemProjMat = new Matrix4f();

   protected void render(
      class_1799 stack,
      CustomRenderedItemModel model,
      PartialItemModelRenderer renderer,
      class_811 transformType,
      class_4587 ms,
      class_4597 buffer,
      int light,
      int overlay
   ) {
      ms.method_22905(0.8F, 0.8F, 0.8F);
      ms.method_46416(0.0F, 0.0F, 0.15F);
      renderer.render(model.getOriginalModel(), light);
      class_746 player = class_310.method_1551().field_1724;
      class_9779 timer = class_310.method_1551().method_60646();
      float partialTicks = timer.method_60637(false);
      PlayerLaunchedPlungerExtension duck = (PlayerLaunchedPlungerExtension)player;
      LaunchedPlungerEntity plunger = duck.simulated$getLaunchedPlunger();
      if (player.method_7357().method_7905(stack.method_7909(), partialTicks) <= 0.6F || plunger != null && plunger.getOther() == null) {
         if ((plunger == null || plunger.method_31481() || plunger.getOther() != null)
            && player.method_7357().method_7905(stack.method_7909(), partialTicks) <= 0.4F) {
            this.renderPlunger(ms, buffer, light, true);
         }

         this.renderPlunger(ms, buffer, light, false);
      }

      ms.method_46416(0.125F, -0.0625F, -0.3125F);
      ms.method_46416(0.0F, 0.0F, 0.0625F);
      if (transformType.method_29998()) {
         Vector3f focusPoint = new Vector3f();
         ms.method_23760().method_23761().transformPosition(focusPoint);
         itemProjMat.set(RenderSystem.getProjectionMatrix());
         focusPos.set(focusPoint.x, focusPoint.y, focusPoint.z);
      }
   }

   private void renderPlunger(class_4587 ms, class_4597 buffer, int light, boolean first) {
      ms.method_22903();
      SuperByteBuffer body = CachedBuffers.partial(SimPartialModels.LAUNCHED_PLUNGER_BODY, class_2246.field_10124.method_9564());
      SuperByteBuffer spool = CachedBuffers.partial(SimPartialModels.LAUNCHED_PLUNGER_SPOOL, class_2246.field_10124.method_9564());
      SuperByteBuffer joint = CachedBuffers.partial(SimPartialModels.LAUNCHED_PLUNGER_JOINT, class_2246.field_10124.method_9564());
      ms.method_46416(0.125F * (first ? -1 : 1), -0.0625F, -0.3125F);
      class_9779 timer = class_310.method_1551().method_60646();
      float partialTicks = timer.method_60637(false);
      class_1796 cooldowns = class_310.method_1551().field_1724.method_7357();
      float cooldown = cooldowns.method_7905(SimItems.PLUNGER_LAUNCHER.method_8389(), partialTicks);
      if (cooldown > 0.0F && PlungerLauncherItem.reloadCooldown) {
         if (!first) {
            float slideIn = class_3532.method_15363(class_3532.method_37959(cooldown, 0.3F, 0.6F, 0.0F, 1.0F), 0.0F, 1.0F);
            slideIn = (float)Math.pow(slideIn, 3.0);
            ms.method_46416(0.0F, 0.0F, -slideIn / 12.0F);
         } else {
            float slideIn = class_3532.method_15363(class_3532.method_37959(cooldown, 0.1F, 0.4F, 0.0F, 1.0F), 0.0F, 1.0F);
            slideIn = (float)Math.pow(slideIn, 3.0);
            ms.method_46416(0.0F, 0.0F, -slideIn / 12.0F);
         }
      }

      body.light(light).renderInto(ms, buffer.getBuffer(class_1921.method_23581()));
      joint.light(light).renderInto(ms, buffer.getBuffer(class_1921.method_23581()));
      ms.method_46416(0.0F, 0.0F, 0.1875F);
      spool.light(light).renderInto(ms, buffer.getBuffer(class_1921.method_23581()));
      ms.method_22909();
   }

   public static class RenderHandler extends ShootableGadgetRenderHandler {
      public void basicShoot(class_1268 hand) {
         class_746 player = class_310.method_1551().field_1724;
         if (player != null) {
            boolean rightHand = hand == class_1268.field_5808 ^ player.method_6068() == class_1306.field_6182;
            if (rightHand) {
               this.rightHandAnimation = 0.2F;
               this.dontReequipRight = false;
            } else {
               this.leftHandAnimation = 0.2F;
               this.dontReequipLeft = false;
            }

            class_243 focusPos1 = LaunchedPlungerEntityRenderer.getFirstPersonFocusPos(0.0F);

            for (int i = 0; i < Math.random() * 4.0; i++) {
               class_243 m2 = VecHelper.offsetRandomly(player.method_5828(0.0F), player.method_37908().field_9229, 0.5F);
               player.method_37908()
                  .method_8406(
                     new AirParticleData(1.0F, 0.25F),
                     focusPos1.field_1352,
                     focusPos1.field_1351,
                     focusPos1.field_1350,
                     m2.field_1352,
                     m2.field_1351,
                     m2.field_1350
                  );
            }

            this.playSound(hand, player.method_19538());
         }
      }

      public void playSound(class_1268 hand, class_243 position) {
      }

      protected boolean appliesTo(class_1799 stack) {
         return SimItems.PLUNGER_LAUNCHER.is(stack.method_7909());
      }

      protected void transformTool(class_4587 ms, float flip, float equipProgress, float recoil, float pt) {
         ms.method_46416(flip * -0.1F, 0.05F, 0.14F);
         TransformStack.of(ms).rotateXDegrees(recoil * 80.0F);
      }

      protected void transformHand(class_4587 ms, float flip, float equipProgress, float recoil, float pt) {
         ms.method_22905(0.0F, 0.0F, 0.0F);
      }
   }
}
