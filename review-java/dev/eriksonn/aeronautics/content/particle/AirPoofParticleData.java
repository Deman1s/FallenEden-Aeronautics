package dev.eriksonn.aeronautics.content.particle;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.foundation.particle.ICustomParticleDataWithSprite;
import dev.eriksonn.aeronautics.index.AeroParticleTypes;
import net.minecraft.class_2394;
import net.minecraft.class_2396;
import net.minecraft.class_2540;
import net.minecraft.class_9129;
import net.minecraft.class_9139;
import net.minecraft.class_702.class_4091;

public class AirPoofParticleData implements class_2394, ICustomParticleDataWithSprite<AirPoofParticleData> {
   public static final AirPoofParticleData INSTANCE = new AirPoofParticleData();
   private static final MapCodec<AirPoofParticleData> CODEC = MapCodec.unit(INSTANCE);
   private static final class_9139<class_2540, AirPoofParticleData> STREAM_CODEC = class_9139.method_56431(INSTANCE);

   private AirPoofParticleData() {
   }

   public class_4091<AirPoofParticleData> getMetaFactory() {
      return AirPoofParticle.Factory::new;
   }

   public MapCodec<AirPoofParticleData> getCodec(class_2396<AirPoofParticleData> type) {
      return CODEC;
   }

   public class_9139<class_9129, AirPoofParticleData> getStreamCodec(class_2396<AirPoofParticleData> type) {
      return STREAM_CODEC;
   }

   public class_2396<?> method_10295() {
      return AeroParticleTypes.AIR_POOF.get();
   }
}
