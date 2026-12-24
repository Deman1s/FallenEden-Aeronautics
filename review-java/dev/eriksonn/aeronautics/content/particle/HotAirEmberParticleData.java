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

public class HotAirEmberParticleData implements class_2394, ICustomParticleDataWithSprite<HotAirEmberParticleData> {
   private static final MapCodec<HotAirEmberParticleData> CODEC = RecordCodecBuilder.mapCodec(
      i -> i.group(Codec.BOOL.fieldOf("isSoul").forGetter(p -> p.isSoul)).apply(i, HotAirEmberParticleData::new)
   );
   private static final class_9139<class_9129, HotAirEmberParticleData> STREAM_CODEC = class_9139.method_56434(
      class_9135.field_48547, p -> p.isSoul, HotAirEmberParticleData::new
   );
   protected final boolean isSoul;

   public HotAirEmberParticleData(boolean isSoul) {
      this.isSoul = isSoul;
   }

   public HotAirEmberParticleData() {
      this.isSoul = false;
   }

   public class_2396<?> method_10295() {
      return AeroParticleTypes.HOT_AIR_EMBER.get();
   }

   public class_4091<HotAirEmberParticleData> getMetaFactory() {
      return HotAirEmberParticle.Factory::new;
   }

   public MapCodec<HotAirEmberParticleData> getCodec(class_2396<HotAirEmberParticleData> particleType) {
      return CODEC;
   }

   public class_9139<class_9129, HotAirEmberParticleData> getStreamCodec(class_2396<HotAirEmberParticleData> type) {
      return STREAM_CODEC;
   }
}
