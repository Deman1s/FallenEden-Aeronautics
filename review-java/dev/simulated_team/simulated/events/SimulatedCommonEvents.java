package dev.simulated_team.simulated.events;

import com.simibubi.create.AllItems;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.index.SableAttributes;
import dev.ryanhcode.sable.platform.SableEventPlatform;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import dev.ryanhcode.sable.sublevel.system.SubLevelTrackingSystem;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.blocks.docking_connector.DockingConnectorBlockEntity;
import dev.simulated_team.simulated.content.blocks.redstone_magnet.RedstoneMagnetBlockEntity;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.ServerLevelRopeManager;
import dev.simulated_team.simulated.content.blocks.rope.strand.server.ServerRopeTrackingSystem;
import dev.simulated_team.simulated.content.blocks.spring.SpringBlock;
import dev.simulated_team.simulated.content.end_sea.EndSeaPhysicsData;
import dev.simulated_team.simulated.content.entities.diagram.DiagramEntity;
import dev.simulated_team.simulated.content.entities.launched_plunger.LaunchedPlungerServerHandler;
import dev.simulated_team.simulated.content.navigation_targets.lodestone_compass_compatability.LodestoneTrackingMap;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffServerHandler;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffSubLevelObserver;
import dev.simulated_team.simulated.content.worldgen.SimulatedWorldPreset;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.index.SimWorldPresets;
import dev.simulated_team.simulated.mixin_interface.PrimaryLevelDataExtension;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.class_1269;
import net.minecraft.class_1322;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2791;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_9274;
import net.minecraft.class_9285;
import net.minecraft.class_9334;
import net.minecraft.class_1322.class_1323;
import net.minecraft.class_9326.class_9327;
import net.minecraft.server.MinecraftServer;
import org.jetbrains.annotations.Nullable;

public class SimulatedCommonEvents {
   public static void onServerTickEnd(class_3218 level) {
      RedstoneMagnetBlockEntity.GLOBAL_REDSTONE_MAGNET_MAP.tick(level);
      DockingConnectorBlockEntity.MAGNET_CONTROLLER.tick(level);
      LodestoneTrackingMap lodestoneMap = LodestoneTrackingMap.getOrLoad(level);
      if (lodestoneMap != null) {
         lodestoneMap.tick();
      }
   }

   public static void onWorldLoad(class_1936 level) {
   }

   public static void onBlockModifiedEvent(class_1936 level, class_2338 breakPos) {
   }

   public static void onServerStopped(MinecraftServer server) {
   }

   public static void onPlayerLoggedIn(class_1657 player) {
      for (Entry<class_2960, SimulatedWorldPreset> entry : SimWorldPresets.PRESETS.entrySet()) {
         class_3218 level = (class_3218)player.method_37908();
         if (player instanceof class_3222 serverPlayer && level.method_8503().method_27728() instanceof PrimaryLevelDataExtension extension) {
            class_2960 worldPreset = extension.getPreset();
            if (entry.getValue().id().equals(worldPreset)) {
               entry.getValue().onPlayerJoin(level, serverPlayer);
            }
         }
      }

      PhysicsStaffServerHandler.sendAllData(player);
   }

   public static void onChunkLoad(class_1936 level, class_2791 chunk, boolean newChunk) {
      for (Entry<class_2960, SimulatedWorldPreset> entry : SimWorldPresets.PRESETS.entrySet()) {
         if (level instanceof class_3218 serverLevel && serverLevel.method_8503().method_27728() instanceof PrimaryLevelDataExtension extension) {
            class_2960 worldPreset = extension.getPreset();
            if (entry.getValue().id().equals(worldPreset)) {
               entry.getValue().onChunkLoad(serverLevel, chunk, newChunk);
            }
         }
      }
   }

   public static void onPhysicsTick(SubLevelPhysicsSystem physicsSystem, double timeStep) {
      class_3218 level = physicsSystem.getLevel();
      RedstoneMagnetBlockEntity.GLOBAL_REDSTONE_MAGNET_MAP.physicsTick(timeStep, level);
      DockingConnectorBlockEntity.MAGNET_CONTROLLER.physicsTick(timeStep, level);
      EndSeaPhysicsData.physicsTick(timeStep, level);
      ServerLevelRopeManager.getOrCreate(level).physicsTick(physicsSystem, timeStep);
      LaunchedPlungerServerHandler.physicsTickAllPlungers(physicsSystem, timeStep);
      PhysicsStaffServerHandler.get(level).physicsTick(physicsSystem);
   }

   @Nullable
   public static class_1269 rightClickBlock(class_1937 level, class_2338 pos, class_1657 player, class_1799 useStack) {
      if (level.method_8320(pos).method_27852((class_2248)SimBlocks.SPRING.get()) && useStack.method_31573(SimTags.Items.SPRING_ADJUSTER)) {
         return SpringBlock.tryAdjustSpring(level, pos, player) ? class_1269.field_5812 : class_1269.field_5814;
      } else {
         return null;
      }
   }

   public static void onPostPhysicsTick(SubLevelPhysicsSystem physicsSystem, double timeStep) {
      DiagramEntity.postPhysicsTick(physicsSystem.getLevel());
   }

   private static void onContainerReady(class_1937 level, SubLevelContainer subLevelContainer) {
      if (subLevelContainer instanceof ServerSubLevelContainer serverContainer) {
         serverContainer.addObserver(new PhysicsStaffSubLevelObserver(serverContainer.getLevel()));
         SubLevelTrackingSystem trackingSystem = serverContainer.trackingSystem();
         trackingSystem.addTrackingPlugin(new ServerRopeTrackingSystem(serverContainer.getLevel()));
      }
   }

   public static void register() {
      SableEventPlatform.INSTANCE.onSubLevelContainerReady(SimulatedCommonEvents::onContainerReady);
   }

   public static void modifyDefaultComponents(BiConsumer<class_1935, Consumer<class_9327>> modify) {
      class_2960 basePunchStrengthId = Simulated.path("base_punch_strength");
      class_2960 basePunchCooldownId = Simulated.path("base_punch_cooldown");
      modify.accept(
         AllItems.EXTENDO_GRIP,
         builder -> {
            class_1322 strengthModifier = new class_1322(basePunchStrengthId, 10.0, class_1323.field_6331);
            class_1322 cooldownModifier = new class_1322(basePunchCooldownId, 0.5, class_1323.field_6328);
            builder.method_57854(
               class_9334.field_49636,
               class_9285.method_57480()
                  .method_57487(SableAttributes.PUNCH_STRENGTH, strengthModifier, class_9274.field_49217)
                  .method_57487(SableAttributes.PUNCH_COOLDOWN, cooldownModifier, class_9274.field_49217)
                  .method_57486()
            );
         }
      );
      modify.accept(
         AllItems.CARDBOARD_SWORD,
         builder -> {
            class_1322 attributeModifier = new class_1322(basePunchStrengthId, 2.0, class_1323.field_6331);
            builder.method_57854(
               class_9334.field_49636,
               class_9285.method_57480().method_57487(SableAttributes.PUNCH_STRENGTH, attributeModifier, class_9274.field_49217).method_57486()
            );
         }
      );
      SimulatedRegistrate.onAddDefaultComponents(modify);
   }
}
