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

public class PropellerAirParticleData implements class_2394, ICustomParticleDataWithSprite<PropellerAirParticleData> {
   private static final MapCodec<PropellerAirParticleData> CODEC = RecordCodecBuilder.mapCodec(
      i -> i.group(Codec.BOOL.fieldOf("collision").forGetter(p -> p.enableCollision), Codec.BOOL.fieldOf("virtual").forGetter(p -> p.isVirtual))
         .apply(i, PropellerAirParticleData::new)
   );
   private static final class_9139<class_9129, PropellerAirParticleData> STREAM_CODEC = class_9139.method_56435(
      class_9135.field_48547, p -> p.enableCollision, class_9135.field_48547, p -> p.isVirtual, PropellerAirParticleData::new
   );
   boolean enableCollision;
   boolean isVirtual;

   public PropellerAirParticleData(boolean enableCollision, boolean isVirtual) {
      this.enableCollision = enableCollision;
      this.isVirtual = isVirtual;
   }

   public PropellerAirParticleData() {
      this(true, false);
   }

   public class_2396<?> method_10295() {
      return AeroParticleTypes.PROPELLER_AIR_FLOW.get();
   }

   public class_4091<PropellerAirParticleData> getMetaFactory() {
      return PropellerAirParticle.Factory::new;
   }

   public MapCodec<PropellerAirParticleData> getCodec(class_2396<PropellerAirParticleData> particleType) {
      return CODEC;
   }

   public class_9139<class_9129, PropellerAirParticleData> getStreamCodec(class_2396<PropellerAirParticleData> type) {
      return STREAM_CODEC;
   }
}
