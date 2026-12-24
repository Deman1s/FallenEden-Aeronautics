package dev.simulated_team.simulated.fabric;

import com.simibubi.create.foundation.particle.ICustomParticleData;
import com.simibubi.create.foundation.particle.ICustomParticleDataWithSprite;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.index.AeroParticleTypes;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.index.SimParticleTypes;
import java.util.Locale;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_2378;
import net.minecraft.class_2396;
import net.minecraft.class_7923;
import net.minecraft.class_702.class_4091;

public final class FabricParticles {
   private FabricParticles() {
   }

   public static void registerTypes() {
      for (SimParticleTypes type : SimParticleTypes.values()) {
         class_2378.method_10230(class_7923.field_41180, Simulated.path(id(type.name())), type.get());
      }

      for (AeroParticleTypes type : AeroParticleTypes.values()) {
         class_2378.method_10230(class_7923.field_41180, Aeronautics.path(id(type.name())), type.get());
      }
   }

   @Environment(EnvType.CLIENT)
   public static void registerProviders() {
      SimParticleTypes.registerClientParticles(entry -> registerProvider(entry.getObject(), entry.getTypeFactory()));
      AeroParticleTypes.registerClientParticles(entry -> registerProvider(entry.getObject(), entry.getTypeFactory()));
   }

   @Environment(EnvType.CLIENT)
   private static void registerProvider(class_2396 type, Supplier factory) {
      ICustomParticleData data = (ICustomParticleData)factory.get();
      if (data instanceof ICustomParticleDataWithSprite sprite) {
         class_4091 registration = sprite.getMetaFactory();
         ParticleFactoryRegistry.getInstance().register(type, registration::create);
      } else {
         ParticleFactoryRegistry.getInstance().register(type, data.getFactory());
      }
   }

   private static String id(String name) {
      return name.toLowerCase(Locale.ROOT);
   }
}
