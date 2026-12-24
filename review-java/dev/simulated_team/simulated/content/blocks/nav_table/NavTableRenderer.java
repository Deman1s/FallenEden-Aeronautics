package dev.simulated_team.simulated.content.blocks.nav_table;

import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.simulated_team.simulated.content.blocks.nav_table.navigation_target.RenderableNavigationTarget;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.util.SimColors;
import dev.simulated_team.simulated.util.SimDirectionUtil;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import net.minecraft.class_918;
import net.minecraft.class_5614.class_5615;
import org.joml.Vector3f;

public class NavTableRenderer extends SmartBlockEntityRenderer<NavTableBlockEntity> {
   public NavTableRenderer(class_5615 context) {
      super(context);
   }

   protected void renderSafe(NavTableBlockEntity navBE, float partialTicks, class_4587 ms, class_4597 buffer, int light, int overlay) {
      super.renderSafe(navBE, partialTicks, ms, buffer, light, overlay);
      class_1799 heldItem = navBE.getHeldItem();
      class_2680 navState = navBE.method_11010();
      class_2350 facing = (class_2350)navState.method_11654(NavTableBlock.field_10927);
      ((PoseTransformStack)TransformStack.of(ms).pushPose().center()).rotate(facing.method_23224());
      float arrowAngle = (float)(navBE.getClientTargetAngle(partialTicks) - (Math.PI / 2));
      navBE.method_10997();
      if (true) {
         ms.method_22903();
         ms.method_22904(0.0, -0.5, 0.0);
         Vector3f logicalDirectionF = new Vector3f();

         for (class_2350 direction : SimDirectionUtil.Y_AXIS_PLANE) {
            facing.method_23224().transform(direction.method_10148(), direction.method_10164(), direction.method_10165(), logicalDirectionF);
            class_2350 logicalDirection = class_2350.method_10147(logicalDirectionF.x, logicalDirectionF.y, logicalDirectionF.z);
            ms.method_22903();
            SuperByteBuffer indicator = CachedBuffers.partial(SimPartialModels.NAV_TABLE_INDICATOR, navState);
            indicator.rotateToFace(direction);
            indicator.translate(0.0, 0.0, 0.5);
            float signalStrength = navBE.isPowering ? Math.max(navBE.getRedstoneStrength(logicalDirection), 0) / 15.0F : 0.0F;
            int color = SimColors.redstone(signalStrength);
            indicator.light(light).color(color).renderInto(ms, buffer.getBuffer(class_1921.method_23581()));
            ms.method_22909();
         }

         ms.method_22909();
         ms.method_22903();
         ms.method_22904(0.0, 0.3, 0.0);
         SuperByteBuffer pointer = CachedBuffers.partial(SimPartialModels.NAV_TABLE_POINTER, navState);
         pointer.rotateY(arrowAngle);
         pointer.light(light).renderInto(ms, buffer.getBuffer(class_1921.method_23581()));
         ms.method_22909();
      }

      ms.method_22903();
      ms.method_22904(0.0, 0.3, 0.0);
      class_918 itemRenderer = class_310.method_1551().method_1480();
      boolean blockItem = itemRenderer.method_4019(heldItem, null, null, 0).method_4712();
      ((PoseTransformStack)TransformStack.of(ms).translate(0.0F, blockItem ? 0.25F : 0.15F, 0.0F).rotate((float)Math.toRadians(90.0), class_2350.field_11039))
         .scale(blockItem ? 0.5F : 0.375F);
      if (heldItem.method_7909() instanceof RenderableNavigationTarget rnti) {
         rnti.renderInNavTable(heldItem, navBE, navState, partialTicks, ms, buffer, light, overlay);
      } else {
         if (heldItem.method_31573(SimTags.Items.ROTATE_WITH_NAV_ARROW)) {
            ms.method_22907(class_7833.field_40718.rotation(arrowAngle));
         }

         itemRenderer.method_23178(heldItem, class_811.field_4319, light, overlay, ms, buffer, navBE.method_10997(), 0);
      }

      ms.method_22909();
      ms.method_22909();
   }
}
