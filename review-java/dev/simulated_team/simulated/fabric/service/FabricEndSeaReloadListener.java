package dev.simulated_team.simulated.fabric.service;

import dev.simulated_team.simulated.content.end_sea.EndSeaPhysicsData;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.minecraft.class_2960;
import net.minecraft.class_3300;
import net.minecraft.class_3695;
import net.minecraft.class_3302.class_4045;

public final class FabricEndSeaReloadListener implements IdentifiableResourceReloadListener {
   private final EndSeaPhysicsData.ReloadListener delegate = EndSeaPhysicsData.ReloadListener.INSTANCE;

   public class_2960 getFabricId() {
      return EndSeaPhysicsData.ReloadListener.ID;
   }

   public CompletableFuture<Void> method_25931(
      class_4045 barrier,
      class_3300 resourceManager,
      class_3695 preparationsProfiler,
      class_3695 reloadProfiler,
      Executor backgroundExecutor,
      Executor gameExecutor
   ) {
      return this.delegate.method_25931(barrier, resourceManager, preparationsProfiler, reloadProfiler, backgroundExecutor, gameExecutor);
   }
}
