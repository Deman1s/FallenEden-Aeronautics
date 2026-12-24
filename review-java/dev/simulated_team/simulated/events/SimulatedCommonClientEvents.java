package dev.simulated_team.simulated.events;

import dev.ryanhcode.sable.util.SableDistUtil;
import dev.simulated_team.simulated.SimulatedClient;
import dev.simulated_team.simulated.client.BlockPropertiesTooltip;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterInteractionHandler;
import dev.simulated_team.simulated.content.blocks.rope.strand.client.ZiplineClientManager;
import dev.simulated_team.simulated.content.blocks.throttle_lever.ThrottleLeverClientGripHandler;
import dev.simulated_team.simulated.content.end_sea.EndSeaRenderer;
import dev.simulated_team.simulated.content.items.rope.RopeItem.ClientRopeItemHandler;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffRenderHandler;
import dev.simulated_team.simulated.index.SimClickInteractions;
import dev.simulated_team.simulated.index.SimKeys;
import dev.simulated_team.simulated.service.SimConfigService;
import dev.simulated_team.simulated.util.SimDistUtil;
import dev.simulated_team.simulated.util.click_interactions.InteractCallback;
import dev.simulated_team.simulated.util.hold_interaction.HoldInteractionManager;
import dev.simulated_team.simulated.util.hold_interaction.HoldTipManager;
import foundry.veil.api.client.render.MatrixStack;
import foundry.veil.api.event.VeilRenderLevelStageEvent.Stage;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_4604;
import net.minecraft.class_746;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_4597.class_4598;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4fc;

public class SimulatedCommonClientEvents {
   public static void onAfterMouseInput(int button, int modifiers, int action) {
   }

   public static InteractCallback.Result onBeforeMouseInput(InteractCallback.Input input, int modifiers, int action) {
      class_310 mc = class_310.method_1551();
      InteractCallback.KeyMappings mappings = InteractCallback.KeyMappings.getMappings();
      if (mc.field_1755 != null) {
         return InteractCallback.Result.empty();
      } else {
         for (Object entry : SimClickInteractions.CLICK_INTERACTION_ENTRIES) {
            InteractCallback interactCallback = (InteractCallback)entry;
            InteractCallback.Result returnEvent = InteractCallback.filterInteract(interactCallback, input, modifiers, action, mappings);
            if (!InteractCallback.Result.empty().equals(returnEvent)) {
               return returnEvent;
            }
         }

         return InteractCallback.Result.empty();
      }
   }

   public static InteractCallback.Result onMouseMove(double yaw, double pitch) {
      class_310 mc = class_310.method_1551();
      if (mc.field_1755 != null) {
         return InteractCallback.Result.empty();
      } else {
         for (Object entry : SimClickInteractions.CLICK_INTERACTION_ENTRIES) {
            InteractCallback interactCallback = (InteractCallback)entry;
            InteractCallback.Result returnEvent = interactCallback.onMouseMove(yaw, pitch);
            if (!InteractCallback.Result.empty().equals(returnEvent)) {
               return returnEvent;
            }
         }

         return InteractCallback.Result.empty();
      }
   }

   public static void onRenderLevelStage(
      Stage stage,
      class_761 levelRenderer,
      class_4598 bufferSource,
      MatrixStack matrixStack,
      Matrix4fc matrix4fc,
      Matrix4fc matrix4fc1,
      int i,
      class_9779 deltaTracker,
      class_4184 camera,
      class_4604 frustum
   ) {
      PhysicsStaffRenderHandler.renderSelectionBox(stage, levelRenderer, bufferSource, matrixStack, matrix4fc, matrix4fc1, i, deltaTracker, camera, frustum);
   }

   public static void onAfterKeyPress(int key, int scanCode, int action, int modifiers) {
      LinkedTypewriterInteractionHandler.onKeyPress(key, scanCode, action, modifiers);
   }

   public static InteractCallback.Result onMouseScroll(double deltaX, double deltaY) {
      if (class_310.method_1551().field_1755 == null) {
         for (Object entry : SimClickInteractions.CLICK_INTERACTION_ENTRIES) {
            InteractCallback interactCallback = (InteractCallback)entry;
            InteractCallback.Result result = interactCallback.onScroll(deltaX, deltaY);
            if (!InteractCallback.Result.empty().equals(result)) {
               return result;
            }
         }
      }

      return InteractCallback.Result.empty();
   }

   public static void renderOverlays(class_332 graphics, float pt) {
      int width = graphics.method_51421();
      int height = graphics.method_51443();
      HoldInteractionManager.renderOverlay(graphics, width, height);
   }

   public static void preClientTick(class_310 instance) {
      ThrottleLeverClientGripHandler.clearNearbyThrottleLevers();
      double delta = 0.0;
      if (SimKeys.SCROLL_UP.isPressed()) {
         delta++;
      }

      if (SimKeys.SCROLL_DOWN.isPressed()) {
         delta--;
      }

      if (delta != 0.0) {
         onMouseScroll(0.0, delta);
      }
   }

   public static void postClientTick(class_310 instance) {
      SimulatedClient.PHYSICS_STAFF_CLIENT_HANDLER.tick();
      if (instance.field_1724 != null && instance.field_1687 != null) {
         class_1937 level = SableDistUtil.getClientLevel();
         class_746 player = (class_746)SimDistUtil.getClientPlayer();
         SimulatedClient.MERGING_GLUE_ITEM_HANDLER.clientTick(level, player);
         ClientRopeItemHandler.tick();
         ZiplineClientManager.tick();
         LinkedTypewriterInteractionHandler.tick();
         if (instance.field_1755 != null) {
            HoldInteractionManager.stop();
         }

         for (Object entry : SimClickInteractions.CLICK_INTERACTION_ENTRIES) {
            InteractCallback interactCallback = (InteractCallback)entry;
            interactCallback.clientTick(level, player);
         }

         HoldInteractionManager.tick(level, player);
         HoldTipManager.tick();
         EndSeaRenderer.tick();
         SimulatedClient.PLUNGER_LAUNCHER_RENDER_HANDLER.tick();
      }
   }

   @Nullable
   public static class_1269 onRightClickBlock(class_1657 player, class_1268 hand, class_2338 pos, class_3965 hitResult) {
      return HoldInteractionManager.isActive() ? class_1269.field_5814 : null;
   }

   public static void appendTooltip(class_1799 stack, class_1836 iTooltipFlag, @Nullable class_1657 player, List<class_2561> itemTooltip) {
      BlockPropertiesTooltip.Condition propertiesCondition = (BlockPropertiesTooltip.Condition)SimConfigService.INSTANCE
         .client()
         .itemConfig
         .displayProperties
         .get();
      if (BlockPropertiesTooltip.shouldShowTooltip(propertiesCondition, iTooltipFlag, player)) {
         BlockPropertiesTooltip.appendTooltip(stack, iTooltipFlag, player, itemTooltip);
      }
   }

   public static void useItemOnAirEvent(class_1937 level, class_1657 player, class_1799 itemStack, class_1268 hand) {
      SimulatedClient.MERGING_GLUE_ITEM_HANDLER.resetWhenShiftRC(player, itemStack);
   }

   public static boolean useItemMappingTriggered() {
      return HoldInteractionManager.isActive();
   }

   public static boolean useItemOnBlockEvent(class_1937 level, class_1657 player, class_1799 itemStack, class_1268 hand) {
      return SimulatedClient.MERGING_GLUE_ITEM_HANDLER.onItemUseBlock(level, player, itemStack, hand);
   }
}
