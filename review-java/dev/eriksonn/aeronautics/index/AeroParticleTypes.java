package dev.eriksonn.aeronautics.index;

import com.simibubi.create.foundation.particle.ICustomParticleData;
import dev.eriksonn.aeronautics.content.particle.AirPoofParticleData;
import dev.eriksonn.aeronautics.content.particle.GustParticleData;
import dev.eriksonn.aeronautics.content.particle.HotAirEmberParticleData;
import dev.eriksonn.aeronautics.content.particle.LevititeSparkleParticleData;
import dev.eriksonn.aeronautics.content.particle.PropellerAirParticleData;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_2394;
import net.minecraft.class_2396;

public enum AeroParticleTypes {
   PROPELLER_AIR_FLOW(PropellerAirParticleData::new),
   HOT_AIR_EMBER(HotAirEmberParticleData::new),
   LEVITITE_SPARKLE(LevititeSparkleParticleData::new),
   GUST(GustParticleData::new),
   AIR_POOF(() -> AirPoofParticleData.INSTANCE);

   public final AeroParticleTypes.ParticleEntry<?> entry;

   private <D extends class_2394> AeroParticleTypes(final Supplier<? extends ICustomParticleData<D>> typeFactory) {
      this.entry = new AeroParticleTypes.ParticleEntry<>(typeFactory);
   }

   public static void init() {
   }

   public static void registerClientParticles(Consumer<AeroParticleTypes.ParticleEntry<?>> consume) {
      for (AeroParticleTypes value : values()) {
         consume.accept(value.entry);
      }
   }

   public class_2396<?> get() {
      return this.entry.object;
   }

   public static class ParticleEntry<D extends class_2394> {
      private final Supplier<? extends ICustomParticleData<D>> typeFactory;
      private final class_2396<D> object;

      public ParticleEntry(Supplier<? extends ICustomParticleData<D>> typeFactory) {
         this.typeFactory = typeFactory;
         this.object = this.typeFactory.get().createType();
      }

      public Supplier<? extends ICustomParticleData<D>> getTypeFactory() {
         return this.typeFactory;
      }

      public class_2396<D> getObject() {
         return this.object;
      }
   }
}
