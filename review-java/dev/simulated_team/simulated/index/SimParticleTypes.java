package dev.simulated_team.simulated.index;

import com.simibubi.create.foundation.particle.ICustomParticleData;
import dev.simulated_team.simulated.content.particle.AugerIndicatorParticleData;
import dev.simulated_team.simulated.content.particle.MagnetFieldParticleData;
import dev.simulated_team.simulated.content.particle.MagnetFieldParticleData2;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_2394;
import net.minecraft.class_2396;

public enum SimParticleTypes {
   MAGNET_FIELD(MagnetFieldParticleData::new),
   MAGNET_FIELD2(MagnetFieldParticleData2::new),
   AUGER_INDICATOR(AugerIndicatorParticleData::new);

   public final SimParticleTypes.ParticleEntry<?> entry;

   private <D extends class_2394> SimParticleTypes(final Supplier<? extends ICustomParticleData<D>> typeFactory) {
      this.entry = new SimParticleTypes.ParticleEntry<>(typeFactory);
   }

   public static void register() {
   }

   public static void registerClientParticles(Consumer<SimParticleTypes.ParticleEntry<?>> consume) {
      for (SimParticleTypes value : values()) {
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
