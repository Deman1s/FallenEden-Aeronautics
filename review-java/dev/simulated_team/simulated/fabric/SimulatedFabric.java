package dev.simulated_team.simulated.fabric;

import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.events.AeronauticsCommonEvents;
import dev.eriksonn.aeronautics.index.AeroArmInteractionPoints;
import dev.eriksonn.aeronautics.index.AeroTags;
import dev.ryanhcode.offroad.Offroad;
import dev.ryanhcode.offroad.events.OffroadCommonEvents;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.command.SimCommand;
import dev.simulated_team.simulated.content.blocks.handle.ServerHandleHoldingHandler;
import dev.simulated_team.simulated.content.end_sea.EndSeaPhysicsData;
import dev.simulated_team.simulated.events.SimulatedCommonEvents;
import dev.simulated_team.simulated.fabric.service.FabricEndSeaReloadListener;
import dev.simulated_team.simulated.index.SimArmInteractions;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents.Generate;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents.Load;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.SyncDataPackContents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents.ModifyCallback;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Join;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.class_1269;
import net.minecraft.class_1761;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_2378;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3264;
import net.minecraft.class_7923;

public final class SimulatedFabric implements ModInitializer {
   public static final class_1761 TAB = FabricItemGroup.builder()
      .method_47321(class_2561.method_43471("itemGroup.simulated.group"))
      .method_47320(() -> new class_1799((class_1935)SimBlocks.PHYSICS_ASSEMBLER.get()))
      .method_47324();

   public void onInitialize() {
      class_2378.method_10230(class_7923.field_44687, Simulated.path("main_tab"), TAB);
      Simulated.init();
      FabricSimStats.register();
      Aeronautics.init();
      Offroad.init();
      FabricParticles.registerTypes();
      SimArmInteractions.init();
      AeroArmInteractionPoints.init();
      FuelRegistry.INSTANCE.add(AeroTags.ItemTags.ENVELOPE, 100);
      registerCommonEvents();
   }

   private static void registerCommonEvents() {
      CommandRegistrationCallback.EVENT
         .register((CommandRegistrationCallback)(dispatcher, registryAccess, environment) -> SimCommand.register(dispatcher, registryAccess));
      DefaultItemComponentEvents.MODIFY.register((ModifyCallback)context -> {
         SimulatedCommonEvents.modifyDefaultComponents(FabricDefaultComponents.adapter(context));
         OffroadCommonEvents.modifyDefaultComponents(FabricDefaultComponents.adapter(context));
      });
      ResourceManagerHelper.get(class_3264.field_14190).registerReloadListener(new FabricEndSeaReloadListener());
      ServerLifecycleEvents.SYNC_DATA_PACK_CONTENTS
         .register((SyncDataPackContents)(player, joined) -> EndSeaPhysicsData.syncDataPacket(packet -> player.field_13987.method_14364(packet)));
      UseBlockCallback.EVENT.register((UseBlockCallback)(player, level, hand, hitResult) -> {
         class_1799 stack = player.method_5998(hand);
         class_1269 result = SimulatedCommonEvents.rightClickBlock(level, hitResult.method_17777(), player, stack);
         if (result != null) {
            return result;
         } else {
            return !level.field_9236 && stack.method_31574((class_1792)SimItems.HONEY_GLUE.get()) ? class_1269.field_5812 : class_1269.field_5811;
         }
      });
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         ServerHandleHoldingHandler.tick(server);

         for (class_3218 level : server.method_3738()) {
            SimulatedCommonEvents.onServerTickEnd(level);
            AeronauticsCommonEvents.onServerTickEnd(level);
         }
      });
      ServerTickEvents.END_WORLD_TICK.register(OffroadCommonEvents::tickLevelEvent);
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         ServerHandleHoldingHandler.fe$reset();
         SimulatedCommonEvents.onServerStopped(server);
         AeronauticsCommonEvents.onServerStopped(server);
      });
      ServerPlayConnectionEvents.JOIN.register((Join)(handler, sender, server) -> SimulatedCommonEvents.onPlayerLoggedIn(handler.field_14140));
      ServerChunkEvents.CHUNK_LOAD.register((Load)(level, chunk) -> SimulatedCommonEvents.onChunkLoad(level, chunk, false));
      ServerChunkEvents.CHUNK_GENERATE.register((Generate)(level, chunk) -> SimulatedCommonEvents.onChunkLoad(level, chunk, true));
   }
}
