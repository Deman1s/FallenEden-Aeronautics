package dev.simulated_team.simulated.api.sound;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.simulated_team.simulated.util.SimCodecUtil;
import java.util.Locale;
import net.minecraft.class_2960;
import net.minecraft.class_3542;

public record SoundFile(class_2960 name, float volume, float pitch, int weight, boolean stream, int attenuationDistance, boolean preload, SoundFile.Type type) {
   public static final SoundFile DEFAULT = new SoundFile(class_2960.method_60656("default"), 1.0F, 1.0F, 1, false, 16, false, SoundFile.Type.FILE);
   public static final Codec<SoundFile> CODEC = RecordCodecBuilder.create(
      instance -> instance.group(
            class_2960.field_25139.fieldOf("name").forGetter(SoundFile::name),
            Codec.FLOAT.optionalFieldOf("volume", DEFAULT.volume()).forGetter(SoundFile::volume),
            Codec.FLOAT.optionalFieldOf("pitch", DEFAULT.pitch()).forGetter(SoundFile::pitch),
            Codec.INT.optionalFieldOf("weight", DEFAULT.weight()).forGetter(SoundFile::weight),
            Codec.BOOL.optionalFieldOf("stream", DEFAULT.stream()).forGetter(SoundFile::stream),
            Codec.INT.optionalFieldOf("attenuation_distance", DEFAULT.attenuationDistance()).forGetter(SoundFile::attenuationDistance),
            Codec.BOOL.optionalFieldOf("preload", DEFAULT.preload()).forGetter(SoundFile::preload),
            class_3542.method_28140(SoundFile.Type::values).optionalFieldOf("type", DEFAULT.type()).forGetter(SoundFile::type)
         )
         .apply(instance, SoundFile::new)
   );
   public static final Codec<SoundFile> SIMPLE_CODEC = class_2960.field_25139
      .flatXmap(
         rl -> DataResult.success(new SoundFile(rl)), sf -> sf.isDefault() ? DataResult.success(sf.name()) : DataResult.error(() -> "Object is not default")
      );
   public static final Codec<SoundFile> FULL_CODEC = SimCodecUtil.withAlternative(SIMPLE_CODEC, CODEC);

   public SoundFile(class_2960 name) {
      this(name, DEFAULT.volume(), DEFAULT.pitch(), DEFAULT.weight(), DEFAULT.stream(), DEFAULT.attenuationDistance(), DEFAULT.preload(), DEFAULT.type());
   }

   public boolean isDefault() {
      return this.weight == DEFAULT.weight()
         && this.pitch == DEFAULT.pitch()
         && this.volume == DEFAULT.volume()
         && this.stream == DEFAULT.stream()
         && this.preload == DEFAULT.preload()
         && this.attenuationDistance == DEFAULT.attenuationDistance()
         && this.type == DEFAULT.type();
   }

   public static enum Type implements class_3542 {
      FILE,
      EVENT;

      public String method_15434() {
         return this.name().toLowerCase(Locale.ROOT);
      }
   }
}
