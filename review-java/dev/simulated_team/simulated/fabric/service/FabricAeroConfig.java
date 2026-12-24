package dev.simulated_team.simulated.fabric.service;

import dev.eriksonn.aeronautics.config.AeroConfig;
import dev.eriksonn.aeronautics.config.client.AeroClient;
import dev.eriksonn.aeronautics.config.server.AeroServer;
import falleneden.aero.StressBridge;
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeConfigRegistry;
import net.neoforged.fml.config.ModConfig.Type;

public class FabricAeroConfig implements AeroConfig {
   private AeroServer server;
   private AeroClient client;
   private boolean serverRegistered;
   private boolean clientRegistered;

   private synchronized void ensureServerRegistered() {
      if (!this.serverRegistered) {
         this.serverRegistered = true;
         this.server = FabricConfigSupport.build(AeroServer::new);
         FabricConfigSupport.listen("aeronautics", this.server);
         NeoForgeConfigRegistry.INSTANCE.register("aeronautics", Type.SERVER, this.server.specification, "aeronautics-server.toml");
         StressBridge.register("aeronautics", this.server.kinetics.stressValues);
      }
   }

   private synchronized void ensureClientRegistered() {
      if (!this.clientRegistered) {
         this.clientRegistered = true;
         this.client = FabricConfigSupport.build(AeroClient::new);
         FabricConfigSupport.listen("aeronautics", this.client);
         NeoForgeConfigRegistry.INSTANCE.register("aeronautics", Type.CLIENT, this.client.specification, "aeronautics-client.toml");
      }
   }

   @Override
   public AeroServer getServerConfig() {
      this.ensureServerRegistered();
      return this.server;
   }

   @Override
   public AeroClient getClientConfig() {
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
