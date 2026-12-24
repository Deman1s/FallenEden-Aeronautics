package dev.simulated_team.simulated.fabric.service;

import dev.ryanhcode.offroad.config.OffroadConfig;
import dev.ryanhcode.offroad.config.client.OffroadClientConfig;
import dev.ryanhcode.offroad.config.server.OffroadServer;
import falleneden.aero.StressBridge;
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeConfigRegistry;
import net.neoforged.fml.config.ModConfig.Type;

public class FabricOffroadConfig implements OffroadConfig {
   private OffroadServer server;
   private OffroadClientConfig client;
   private boolean serverRegistered;
   private boolean clientRegistered;

   private synchronized void ensureServerRegistered() {
      if (!this.serverRegistered) {
         this.serverRegistered = true;
         this.server = FabricConfigSupport.build(OffroadServer::new);
         FabricConfigSupport.listen("aeronautics", this.server);
         NeoForgeConfigRegistry.INSTANCE.register("aeronautics", Type.SERVER, this.server.specification, "offroad-server.toml");
         StressBridge.register("offroad", this.server.kinetics.stressValues);
      }
   }

   private synchronized void ensureClientRegistered() {
      if (!this.clientRegistered) {
         this.clientRegistered = true;
         this.client = FabricConfigSupport.build(OffroadClientConfig::new);
         FabricConfigSupport.listen("aeronautics", this.client);
         NeoForgeConfigRegistry.INSTANCE.register("aeronautics", Type.CLIENT, this.client.specification, "offroad-client.toml");
      }
   }

   @Override
   public OffroadServer getServerConfig() {
      this.ensureServerRegistered();
      return this.server;
   }

   @Override
   public OffroadClientConfig getClientConfig() {
      this.ensureClientRegistered();
      return this.client;
   }

   public boolean serverLoaded() {
      return FabricConfigSupport.isLoaded(this.server);
   }

   public boolean clientLoaded() {
      return FabricConfigSupport.isLoaded(this.client);
   }
}
