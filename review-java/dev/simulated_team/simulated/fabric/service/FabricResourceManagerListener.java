package dev.simulated_team.simulated.fabric.service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.minecraft.class_2960;
import net.minecraft.class_3300;
import net.minecraft.class_3302;
import net.minecraft.class_3695;
import net.minecraft.class_3302.class_4045;

public final class FabricResourceManagerListener implements IdentifiableResourceReloadListener {
   private final class_3302 delegate;
   private final class_2960 id;

   public FabricResourceManagerListener(class_3302 delegate, class_2960 id) {
      this.delegate = delegate;
      this.id = id;
   }

   public class_2960 getFabricId() {
      return this.id;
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
