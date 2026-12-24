package dev.simulated_team.simulated.content.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.foundation.particle.ICustomParticleDataWithSprite;
import dev.simulated_team.simulated.index.SimParticleTypes;
import io.netty.buffer.ByteBuf;
import net.createmod.catnip.codecs.stream.CatnipStreamCodecs;
import net.minecraft.class_2394;
import net.minecraft.class_2396;
import net.minecraft.class_243;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_702.class_4091;

public class MagnetFieldParticleData2 implements class_2394, ICustomParticleDataWithSprite<MagnetFieldParticleData2> {
   public static final MapCodec<MagnetFieldParticleData2> CODEC = RecordCodecBuilder.mapCodec(
      instance -> instance.group(
            class_243.field_38277.fieldOf("previous_offset").forGetter(p -> p.previousOffset),
            class_243.field_38277.fieldOf("next_offset").forGetter(p -> p.nextOffset),
            Codec.BOOL.fieldOf("negative").forGetter(p -> p.negative),
            Codec.INT.fieldOf("timeUntilEnd").forGetter(p -> p.timeUntilEnd)
         )
         .apply(instance, MagnetFieldParticleData2::new)
   );
   public static final class_9139<ByteBuf, MagnetFieldParticleData2> STREAM_CODEC = class_9139.method_56905(
      CatnipStreamCodecs.VEC3,
      p -> p.previousOffset,
      CatnipStreamCodecs.VEC3,
      p -> p.nextOffset,
      class_9135.field_48547,
      p -> p.negative,
      class_9135.field_49675,
      p -> p.timeUntilEnd,
      MagnetFieldParticleData2::new
   );
   class_243 previousOffset;
   class_243 nextOffset;
   private boolean negative;
   private int timeUntilEnd;

   public MagnetFieldParticleData2(class_243 previousOffset, class_243 nextOffset, boolean negative, int timeUntilEnd) {
      this.negative = negative;
      this.previousOffset = previousOffset;
      this.nextOffset = nextOffset;
      this.timeUntilEnd = timeUntilEnd;
   }

   public MagnetFieldParticleData2() {
      this.negative = false;
   }

   public class_2396<?> method_10295() {
      return SimParticleTypes.MAGNET_FIELD2.get();
   }

   public MapCodec<MagnetFieldParticleData2> getCodec(class_2396<MagnetFieldParticleData2> type) {
      return CODEC;
   }

   public class_4091<MagnetFieldParticleData2> getMetaFactory() {
      return MagnetFieldParticle2.Factory::new;
   }

   public class_9139<class_9129, MagnetFieldParticleData2> getStreamCodec(class_2396<MagnetFieldParticleData2> type) {
      return STREAM_CODEC;
   }

   public boolean isNegative() {
      return this.negative;
   }

   public int getTimeUntilEnd() {
      return this.timeUntilEnd;
   }

   public void setNegative(boolean negative) {
      this.negative = negative;
   }
}
