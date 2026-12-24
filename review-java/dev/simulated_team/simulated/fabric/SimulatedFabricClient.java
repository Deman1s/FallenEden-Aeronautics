package dev.simulated_team.simulated.fabric;

import com.simibubi.create.foundation.item.render.CustomRenderedItems;
import com.simibubi.create.infrastructure.config.AllConfigs;
import dev.engine_room.flywheel.lib.model.baked.PartialModelEventHandler;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.engine_room.flywheel.lib.util.ShadersModHelper;
import dev.eriksonn.aeronautics.AeronauticsClient;
import dev.eriksonn.aeronautics.config.AeroConfig;
import dev.eriksonn.aeronautics.content.fluids.LevititeBlendFluid;
import dev.eriksonn.aeronautics.events.AeronauticsClientEvents;
import dev.eriksonn.aeronautics.index.AeroBlocks;
import dev.eriksonn.aeronautics.index.AeroPartialModels;
import dev.ryanhcode.offroad.OffroadClient;
import dev.ryanhcode.offroad.config.OffroadConfig;
import dev.ryanhcode.offroad.events.OffroadCommonEvents;
import dev.ryanhcode.offroad.handlers.ClientMultiMiningBridge;
import dev.ryanhcode.offroad.handlers.client.MultiMiningClientHandler;
import dev.ryanhcode.offroad.index.OffroadPartialModels;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.SimulatedClient;
import dev.simulated_team.simulated.content.blocks.handle.ClientHandleHandler;
import dev.simulated_team.simulated.content.blocks.handle.PlayerHoldingHandleRenderer;
import dev.simulated_team.simulated.content.blocks.physics_assembler.PhysicsAssemblerGUIHandler;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterItemBindHandler;
import dev.simulated_team.simulated.content.blocks.rope.strand.client.ZiplineClientManager;
import dev.simulated_team.simulated.content.blocks.steering_wheel.SteeringWheelHandler;
import dev.simulated_team.simulated.content.blocks.throttle_lever.ThrottleLeverHandler;
import dev.simulated_team.simulated.content.entities.honey_glue.HoneyGlueClientHandler;
import dev.simulated_team.simulated.content.items.plunger_launcher.PlungerLauncherItemRenderer;
import dev.simulated_team.simulated.content.items.spring.SpringItemHandler;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffClientHandler;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffItemRenderer;
import dev.simulated_team.simulated.events.ClientPlayerHandleBridge;
import dev.simulated_team.simulated.events.SimulatedCommonClientEvents;
import dev.simulated_team.simulated.fabric.asset.AeroAssetPackFinder;
import dev.simulated_team.simulated.fabric.asset.AeroAssetRedirectScreen;
import dev.simulated_team.simulated.fabric.service.FabricResourceManagerListener;
import dev.simulated_team.simulated.fabric.service.FabricSimpleResourceManagerRegistry;
import dev.simulated_team.simulated.index.SimClickInteractions;
import dev.simulated_team.simulated.index.SimItems;
import dev.simulated_team.simulated.index.SimKeys;
import dev.simulated_team.simulated.index.SimPartialModels;
import dev.simulated_team.simulated.service.SimConfigService;
import falleneden.aero.compat.event.client.FogEvents;
import falleneden.aero.compat.event.client.InteractEvents;
import falleneden.aero.compat.event.client.KeyInputCallback;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Map;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBufferCache;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_3264;
import net.minecraft.class_3302;
import net.minecraft.class_3610;
import net.minecraft.class_4184;
import net.minecraft.class_442;
import net.minecraft.class_4587;
import net.minecraft.class_6854;

public final class SimulatedFabricClient implements ClientModInitializer {
   public static final HoneyGlueClientHandler HONEY_GLUE_MANAGER = new HoneyGlueClientHandler();
   private static boolean noticeShown;
   private static boolean partialModelsBaked;

   public void onInitializeClient() {
      SimConfigService.INSTANCE.client();
      AeroConfig.INSTANCE.getClientConfig();
      OffroadConfig.INSTANCE.getClientConfig();
      SimulatedClient.init();
      AeronauticsClient.init();
      OffroadClient.init();
      FabricParticles.registerProviders();
      SimKeys.registerTo(KeyBindingHelper::registerKeyBinding);
      registerReloadListeners();
      registerRenderers();
      registerClickInteractions();
      registerClientEvents();
      registerOffroadMultiMining();
      registerLevititeBlendFog();
      registerAssetNotice();
      selfCheckFlywheelSlice();
      BlockRenderLayerMap.INSTANCE.putBlock((class_2248)AeroBlocks.HOT_AIR_BURNER.get(), class_1921.method_23579());
      BlockRenderLayerMap.INSTANCE.putBlock((class_2248)AeroBlocks.STEAM_VENT.get(), class_1921.method_23579());
      BlockRenderLayerMap.INSTANCE.putBlock((class_2248)AeroBlocks.MOUNTED_POTATO_CANNON.get(), class_1921.method_23579());
   }

   private static void registerReloadListeners() {
      int index = 0;

      for (class_3302 listener : FabricSimpleResourceManagerRegistry.LISTENERS) {
         ResourceManagerHelper.get(class_3264.field_14188)
            .registerReloadListener(new FabricResourceManagerListener(listener, Simulated.path("client_resource_manager_" + index++)));
      }
   }

   private static void registerRenderers() {
      SuperByteBufferCache buffers = SuperByteBufferCache.getInstance();
      buffers.registerCompartment(CachedBuffers.GENERIC_BLOCK);
      buffers.registerCompartment(CachedBuffers.PARTIAL);
      buffers.registerCompartment(CachedBuffers.DIRECTIONAL_PARTIAL);
      ModelLoadingPlugin.register(context -> {
         SimPartialModels.init();
         AeroPartialModels.init();
         OffroadPartialModels.init();
         context.addModels(PartialModelEventHandler.onRegisterAdditional());
      });
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         if (!partialModelsBaked) {
            try {
               PartialModelEventHandler.onBakingCompleted(client.method_1554());
               partialModelsBaked = true;
            } catch (Throwable var2) {
            }
         }
      });
      CustomRenderedItems.register((class_1792)SimItems.PHYSICS_STAFF.get());
      BuiltinItemRendererRegistry.INSTANCE.register((class_1935)SimItems.PHYSICS_STAFF.get(), new PhysicsStaffItemRenderer());
      CustomRenderedItems.register((class_1792)SimItems.PLUNGER_LAUNCHER.get());
      BuiltinItemRendererRegistry.INSTANCE.register((class_1935)SimItems.PLUNGER_LAUNCHER.get(), new PlungerLauncherItemRenderer());
      falleneden$registerPlunger(SimulatedClient.PLUNGER_LAUNCHER_RENDER_HANDLER);
   }

   private static void registerClickInteractions() {
      SpringItemHandler springItemHandler = SimClickInteractions.register(new SpringItemHandler());
      SimClickInteractions.SPRING_INTERACTION.setClientHandler(springItemHandler::tryStartPlacement);
      SimClickInteractions.register(new ZiplineClientManager());
      SimClickInteractions.register(HONEY_GLUE_MANAGER);
      SimClickInteractions.register(new PhysicsStaffClientHandler.PhysicsStaffMouseHandler());
      ClientHandleHandler handleHandler = SimClickInteractions.register(new ClientHandleHandler());
      SimClickInteractions.HANDLE_HANDLER.setClientHandler(handleHandler);
      ClientPlayerHandleBridge.setHandler(PlayerHoldingHandleRenderer::updatePlayerList);
      PhysicsAssemblerGUIHandler physicsAssembler = SimClickInteractions.register(new PhysicsAssemblerGUIHandler());
      SimClickInteractions.PHYSICS_ASSEMBLER_MANAGER.setClientStarter(physicsAssembler::startHold);
      SteeringWheelHandler steeringWheelHandler = SimClickInteractions.register(new SteeringWheelHandler());
      SimClickInteractions.STEERING_WHEEL_MANAGER.setClientHandler(steeringWheelHandler);
      ThrottleLeverHandler throttleLeverHandler = SimClickInteractions.register(new ThrottleLeverHandler());
      SimClickInteractions.THROTTLE_LEVER_MANAGER.setClientHandler(throttleLeverHandler);
   }

   private static void registerClientEvents() {
      ClientTickEvents.START_CLIENT_TICK.register((StartTick)client -> {
         SimulatedCommonClientEvents.preClientTick(client);
         AeronauticsClientEvents.clientLevelTick(false);
      });
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         SimulatedCommonClientEvents.postClientTick(client);
         AeronauticsClientEvents.clientLevelTick(true);
         if (client.field_1687 != null) {
            OffroadCommonEvents.tickLevelEvent(client.field_1687);
         }
      });
      HudRenderCallback.EVENT.register((HudRenderCallback)(graphics, deltaTracker) -> {
         LinkedTypewriterItemBindHandler.OVERLAY.render(graphics, deltaTracker);
         SimulatedCommonClientEvents.renderOverlays(graphics, deltaTracker.method_60637(false));
      });
      KeyInputCallback.EVENT.register(SimulatedCommonClientEvents::onAfterKeyPress);
      InteractEvents.USE
         .register(
            (InteractEvents.Use)(minecraft, hitResult, hand) -> SimulatedCommonClientEvents.useItemMappingTriggered()
               ? class_1269.field_5814
               : class_1269.field_5811
         );
      UseBlockCallback.EVENT.register((UseBlockCallback)(player, level, hand, hitResult) -> {
         if (!level.field_9236) {
            return class_1269.field_5811;
         } else {
            if (player.method_7340()) {
               class_1269 result = SimulatedCommonClientEvents.onRightClickBlock(player, hand, hitResult.method_17777(), hitResult);
               if (result != null) {
                  return result;
               }
            }

            class_1799 stack = player.method_5998(hand);
            if (stack.method_31574((class_1792)SimItems.HONEY_GLUE.get())) {
               HONEY_GLUE_MANAGER.selectPos(hitResult.method_17777(), player, stack);
               return class_1269.field_5812;
            } else {
               return class_1269.field_5811;
            }
         }
      });
      UseItemCallback.EVENT.register((UseItemCallback)(player, level, hand) -> {
         class_1799 stack = player.method_5998(hand);
         if (level.field_9236 && player.method_7340()) {
            SimulatedCommonClientEvents.useItemOnAirEvent(level, player, stack, hand);
         }

         return class_1271.method_22430(stack);
      });
      ItemTooltipCallback.EVENT
         .register(
            (ItemTooltipCallback)(stack, context, flag, lines) -> SimulatedCommonClientEvents.appendTooltip(
               stack, flag, class_310.method_1551().field_1724, lines
            )
         );
   }

   private static void registerOffroadMultiMining() {
      ClientMultiMiningBridge.setInboundHandler((level, data, breakingID) -> {
         Map<class_2338, MultiMiningClientHandler.ClientBlockBreakingData> converted = new Object2ObjectOpenHashMap();
         data.forEach((pos, progress) -> {
            MultiMiningClientHandler.ClientBlockBreakingData target = new MultiMiningClientHandler.ClientBlockBreakingData();
            target.invalid = progress.invalid();
            if (!progress.invalid()) {
               target.destroyProgress = progress.destroyProgress();
            }

            converted.put(pos, target);
         });
         MultiMiningClientHandler.handleInboundClientUpdate(level, converted, breakingID);
      });
      ClientMultiMiningBridge.setTicker(MultiMiningClientHandler::tick);
   }

   private static void registerLevititeBlendFog() {
      FogEvents.RENDER_FOG.register((FogEvents.RenderFog)(mode, type, camera, partialTick, renderDistance, nearDistance, farDistance, shape, fogData) -> {
         if (!isCameraInLevititeBlend(camera)) {
            return false;
         } else {
            float modifier = 0.03125F * AllConfigs.client().chocolateTransparencyMultiplier.getF();
            fogData.setFogShape(class_6854.field_36351);
            fogData.setNearPlaneDistance(-8.0F);
            fogData.setFarPlaneDistance(96.0F * modifier);
            return true;
         }
      });
      FogEvents.SET_COLOR.register((FogEvents.SetColor)(data, partialTicks) -> {
         if (isCameraInLevititeBlend(data.getCamera())) {
            data.setRed(0.0627451F);
            data.setGreen(0.24313726F);
            data.setBlue(0.26666668F);
         }
      });
   }

   private static boolean isCameraInLevititeBlend(class_4184 camera) {
      class_1937 level = class_310.method_1551().field_1687;
      if (level == null) {
         return false;
      } else {
         class_2338 pos = camera.method_19328();
         class_3610 fluidState = level.method_8316(pos);
         return fluidState.method_15767(LevititeBlendFluid.TAG) && camera.method_19326().field_1351 < pos.method_10264() + fluidState.method_15763(level, pos);
      }
   }

   private static void registerAssetNotice() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         if (!noticeShown && !AeroAssetPackFinder.hasAssets()) {
            if (client.field_1755 instanceof class_442 title && client.method_18506() == null) {
               noticeShown = true;
               client.method_1507(new AeroAssetRedirectScreen(title));
            }
         }
      });
   }

   private static void selfCheckFlywheelSlice() {
      try {
         TransformStack.of(new class_4587()).translate(0.0F, 0.0F, 0.0F).rotateYDegrees(0.0F);
         ShadersModHelper.isShaderPackInUse();
      } catch (Throwable var1) {
         Simulated.LOGGER.error("Ponder Flywheel compatibility self-check failed", var1);
      }
   }
}
