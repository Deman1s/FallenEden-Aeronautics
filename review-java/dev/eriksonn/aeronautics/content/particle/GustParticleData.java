package dev.eriksonn.aeronautics.content.particle;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.foundation.particle.ICustomParticleDataWithSprite;
import dev.eriksonn.aeronautics.index.AeroParticleTypes;
import net.minecraft.class_2394;
import net.minecraft.class_2396;
import net.minecraft.class_5699;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_702.class_4091;
import org.joml.Quaternionf;

public record GustParticleData(Quaternionf orientation) implements class_2394, ICustomParticleDataWithSprite<GustParticleData> {
   private static final MapCodec<GustParticleData> CODEC = RecordCodecBuilder.mapCodec(
      instance -> instance.group(class_5699.field_42267.fieldOf("orientation").forGetter(o -> o.orientation)).apply(instance, GustParticleData::new)
   );
   private static final class_9139<class_9129, GustParticleData> STREAM_CODEC = class_9139.method_56434(
      class_9135.field_48559, o -> o.orientation, GustParticleData::new
   );

   public GustParticleData() {
      this(new Quaternionf());
   }

   public class_4091<GustParticleData> getMetaFactory() {
      return GustParticle.Factory::new;
   }

   public MapCodec<GustParticleData> getCodec(class_2396<GustParticleData> type) {
      return CODEC;
   }

   public class_9139<class_9129, GustParticleData> getStreamCodec(class_2396<GustParticleData> type) {
      return STREAM_CODEC;
   }

   public class_2396<?> method_10295() {
      return AeroParticleTypes.GUST.get();
   }
}
