package dev.simulated_team.simulated.fabric.service;

import dev.simulated_team.simulated.config.client.SimClient;
import dev.simulated_team.simulated.config.server.SimServer;
import dev.simulated_team.simulated.service.SimConfigService;
import falleneden.aero.StressBridge;
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeConfigRegistry;
import net.neoforged.fml.config.ModConfig.Type;

public class FabricSimConfigService implements SimConfigService {
   private SimServer server;
   private SimClient client;
   private boolean serverRegistered;
   private boolean clientRegistered;

   private synchronized void ensureServerRegistered() {
      if (!this.serverRegistered) {
         this.serverRegistered = true;
         this.server = FabricConfigSupport.build(SimServer::new);
         FabricConfigSupport.listen("aeronautics", this.server);
         NeoForgeConfigRegistry.INSTANCE.register("aeronautics", Type.SERVER, this.server.specification, "simulated-server.toml");
         StressBridge.register("simulated", this.server.kinetics.stressValues);
      }
   }

   private synchronized void ensureClientRegistered() {
      if (!this.clientRegistered) {
         this.clientRegistered = true;
         this.client = FabricConfigSupport.build(SimClient::new);
         FabricConfigSupport.listen("aeronautics", this.client);
         NeoForgeConfigRegistry.INSTANCE.register("aeronautics", Type.CLIENT, this.client.specification, "simulated-client.toml");
      }
   }

   @Override
   public SimServer server() {
      this.ensureServerRegistered();
      return this.server;
   }

   @Override
   public boolean serverLoaded() {
      return FabricConfigSupport.isLoaded(this.server);
   }

   @Override
   public SimClient client() {
      this.ensureClientRegistered();
      return this.client;
   }

   @Override
   public boolean clientLoaded() {
      return FabricConfigSupport.isLoaded(this.client);
   }
}
