package dev.simulated_team.simulated.content.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.foundation.particle.ICustomParticleDataWithSprite;
import dev.simulated_team.simulated.index.SimParticleTypes;
import io.netty.buffer.ByteBuf;
import net.minecraft.class_2394;
import net.minecraft.class_2396;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_702.class_4091;

public class MagnetFieldParticleData implements class_2394, ICustomParticleDataWithSprite<MagnetFieldParticleData> {
   public static final MapCodec<MagnetFieldParticleData> CODEC = RecordCodecBuilder.mapCodec(
      i -> i.group(Codec.BOOL.fieldOf("negative").forGetter(p -> p.negative)).apply(i, MagnetFieldParticleData::new)
   );
   public static final class_9139<ByteBuf, MagnetFieldParticleData> STREAM_CODEC = class_9139.method_56434(
      class_9135.field_48547, p -> p.negative, MagnetFieldParticleData::new
   );
   private boolean negative;

   public MagnetFieldParticleData(boolean negative) {
      this.negative = negative;
   }

   public MagnetFieldParticleData() {
      this.negative = false;
   }

   public class_2396<?> method_10295() {
      return SimParticleTypes.MAGNET_FIELD.get();
   }

   public MapCodec<MagnetFieldParticleData> getCodec(class_2396<MagnetFieldParticleData> type) {
      return CODEC;
   }

   public class_4091<MagnetFieldParticleData> getMetaFactory() {
      return MagnetFieldParticle.Factory::new;
   }

   public class_9139<class_9129, MagnetFieldParticleData> getStreamCodec(class_2396<MagnetFieldParticleData> type) {
      return STREAM_CODEC;
   }

   public boolean isNegative() {
      return this.negative;
   }

   public void setNegative(boolean negative) {
      this.negative = negative;
   }
}
