package dev.eriksonn.aeronautics.content.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.eriksonn.aeronautics.index.AeroDataComponents;
import dev.eriksonn.aeronautics.index.AeroItems;
import dev.eriksonn.aeronautics.index.AeroSoundEvents;
import java.util.Optional;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2394;
import net.minecraft.class_2396;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_7923;

public record Converter(class_1799 item, int ticks, Optional<class_2960> sound, Optional<class_2960> particle) {
   public static final Codec<Converter> CODEC = RecordCodecBuilder.create(
      instance -> instance.group(
            class_1799.field_24671.fieldOf("item").forGetter(Converter::item),
            Codec.INT.fieldOf("ticks").forGetter(Converter::ticks),
            class_2960.field_25139.optionalFieldOf("sound").forGetter(Converter::sound),
            class_2960.field_25139.optionalFieldOf("particle").forGetter(Converter::particle)
         )
         .apply(instance, Converter::new)
   );

   public Converter(Converter converter, int ticks) {
      this(converter.item(), ticks, converter.sound(), converter.particle());
   }

   public static Converter cloudSkipper() {
      return new Converter(
         AeroItems.MUSIC_DISC_CLOUD_SKIPPER.asStack(),
         60,
         Optional.of(AeroSoundEvents.CLOUD_SKIPPER_TRANSFORM.id()),
         Optional.of(class_2960.method_60656("white_smoke"))
      );
   }

   public static void tick(class_1937 level, class_1542 entity, class_1799 stack, Converter converter) {
      if (!converter.item().method_7960()) {
         if (converter.ticks() > 0) {
            stack.method_57379(AeroDataComponents.CONVERTER, new Converter(converter, converter.ticks() - 1));
         } else {
            int count = stack.method_7947();
            entity.method_6979(converter.item().method_7972());
            class_1799 newItem = entity.method_6983();
            newItem.method_57381(AeroDataComponents.CONVERTER);
            newItem.method_7939(count);
            if (converter.sound().isPresent()) {
               class_2960 soundLocation = converter.sound().get();
               class_3414 sound = (class_3414)class_7923.field_41172.method_10223(soundLocation);
               if (sound != null) {
                  level.method_45445(entity, entity.method_24515(), sound, class_3419.field_15256, 5.0F, 1.0F);
               }
            }

            if (converter.particle().isPresent() && level instanceof class_3218 serverLevel) {
               class_2396<?> particle = (class_2396<?>)class_7923.field_41180.method_10223(converter.particle().get());
               if (particle instanceof class_2394 particleOptions) {
                  class_243 pos = entity.method_19538();
                  float offset = entity.method_17682() + entity.method_17682() / 2.0F;
                  serverLevel.method_14199(particleOptions, pos.method_10216(), pos.method_10214() + offset, pos.method_10215(), 20, 0.0, 0.0, 0.0, 0.05);
               }
            }
         }
      }
   }
}
