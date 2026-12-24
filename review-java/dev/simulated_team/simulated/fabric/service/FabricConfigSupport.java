package dev.simulated_team.simulated.fabric.service;

import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeModConfigEvents;
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeModConfigEvents.Loading;
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeModConfigEvents.Reloading;
import java.util.function.Supplier;
import net.createmod.catnip.config.ConfigBase;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.Builder;
import org.apache.commons.lang3.tuple.Pair;

public final class FabricConfigSupport {
   public static final String HOST_MOD_ID = "aeronautics";

   private FabricConfigSupport() {
   }

   public static <T extends ConfigBase> T build(Supplier<T> factory) {
      Pair<T, ModConfigSpec> pair = new Builder().configure(builder -> {
         T configx = factory.get();

         try {
            configx.registerAll(builder);
         } catch (NullPointerException var4) {
         }

         return configx;
      });
      T config = (T)pair.getLeft();
      config.specification = (ModConfigSpec)pair.getRight();
      return config;
   }

   public static void listen(String modId, ConfigBase config) {
      NeoForgeModConfigEvents.loading(modId).register((Loading)modConfig -> {
         if (modConfig.getSpec() == config.specification) {
            config.onLoad();
         }
      });
      NeoForgeModConfigEvents.reloading(modId).register((Reloading)modConfig -> {
         if (modConfig.getSpec() == config.specification) {
            config.onReload();
         }
      });
   }

   public static boolean isLoaded(ConfigBase config) {
      return config != null && config.specification != null && config.specification.isLoaded();
   }
}
