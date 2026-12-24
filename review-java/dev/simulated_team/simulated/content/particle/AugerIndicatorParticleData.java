package dev.simulated_team.simulated.content.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.foundation.particle.ICustomParticleDataWithSprite;
import dev.simulated_team.simulated.index.SimParticleTypes;
import io.netty.buffer.ByteBuf;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2350;
import net.minecraft.class_2394;
import net.minecraft.class_2396;
import net.minecraft.class_9129;
import net.minecraft.class_9135;
import net.minecraft.class_9139;
import net.minecraft.class_702.class_4091;

public class AugerIndicatorParticleData implements class_2394, ICustomParticleDataWithSprite<AugerIndicatorParticleData> {
   public static final MapCodec<AugerIndicatorParticleData> CODEC = RecordCodecBuilder.mapCodec(
      i -> i.group(
            Codec.INT.fieldOf("color").forGetter(p -> p.color),
            Codec.FLOAT.fieldOf("speed").forGetter(p -> p.speed),
            Codec.FLOAT.fieldOf("radius1").forGetter(p -> p.radius1),
            Codec.FLOAT.fieldOf("radius2").forGetter(p -> p.radius2),
            Codec.FLOAT.fieldOf("angle_offset").forGetter(p -> p.angleOffset),
            Codec.INT.fieldOf("life_span").forGetter(p -> p.lifeSpan),
            class_2350.field_29502.fieldOf("direction").forGetter(p -> p.direction)
         )
         .apply(i, AugerIndicatorParticleData::new)
   );
   public static final class_9139<ByteBuf, AugerIndicatorParticleData> STREAM_CODEC = class_9135.method_56368(CODEC.codec());
   public final int color;
   public final float speed;
   public final float radius1;
   public final float radius2;
   public float angleOffset;
   public final int lifeSpan;
   public final class_2350 direction;

   public AugerIndicatorParticleData(int color, float speed, float radius1, float radius2, float angleOffset, int lifeSpan, class_2350 direction) {
      this.color = color;
      this.speed = speed;
      this.radius1 = radius1;
      this.radius2 = radius2;
      this.angleOffset = angleOffset;
      this.lifeSpan = lifeSpan;
      this.direction = direction;
   }

   public AugerIndicatorParticleData() {
      this(0, 0.0F, 0.0F, 0.0F, 0.0F, 0, class_2350.field_11043);
   }

   public class_2396<?> method_10295() {
      return SimParticleTypes.AUGER_INDICATOR.get();
   }

   public MapCodec<AugerIndicatorParticleData> getCodec(class_2396<AugerIndicatorParticleData> type) {
      return CODEC;
   }

   public class_9139<class_9129, AugerIndicatorParticleData> getStreamCodec(class_2396<AugerIndicatorParticleData> type) {
      return STREAM_CODEC;
   }

   @Environment(EnvType.CLIENT)
   public class_4091<AugerIndicatorParticleData> getMetaFactory() {
      return AugerIndicatorParticle.Factory::new;
   }
}
