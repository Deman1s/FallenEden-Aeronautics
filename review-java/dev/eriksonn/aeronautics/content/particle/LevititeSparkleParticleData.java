package dev.eriksonn.aeronautics.content.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.foundation.particle.ICustomParticleDataWithSprite;
import dev.eriksonn.aeronautics.index.AeroParticleTypes;
import net.minecraft.class_2394;
import net.minecraft.class_2396;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_702.class_4091;

public class LevititeSparkleParticleData implements class_2394, ICustomParticleDataWithSprite<LevititeSparkleParticleData> {
   public static final int LEVITITE_GREEN = 9424022;
   public static final int LEVITITE_PINK = 15521489;
   public static final MapCodec<LevititeSparkleParticleData> CODEC = RecordCodecBuilder.mapCodec(
      instance -> instance.group(Codec.INT.fieldOf("color").forGetter(p -> p.color)).apply(instance, LevititeSparkleParticleData::new)
   );
   public static final class_9139<class_9129, LevititeSparkleParticleData> STREAM_CODEC = class_9139.method_56434(
      class_9135.field_49675, p -> p.color, LevititeSparkleParticleData::new
   );
   public final int color;

   public LevititeSparkleParticleData(int color) {
      this.color = color;
   }

   public LevititeSparkleParticleData() {
      this(9424022);
   }

   public class_4091<LevititeSparkleParticleData> getMetaFactory() {
      return LevititeSparkleParticle.Factory::new;
   }

   public MapCodec<LevititeSparkleParticleData> getCodec(class_2396<LevititeSparkleParticleData> type) {
      return CODEC;
   }

   public class_9139<class_9129, LevititeSparkleParticleData> getStreamCodec(class_2396<LevititeSparkleParticleData> type) {
      return STREAM_CODEC;
   }

   public class_2396<?> method_10295() {
      return AeroParticleTypes.LEVITITE_SPARKLE.get();
   }
}
