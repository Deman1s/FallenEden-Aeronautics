package dev.ryanhcode.offroad.content.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.Create;
import dev.ryanhcode.offroad.Offroad;
import java.util.Optional;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import org.jetbrains.annotations.Nullable;

public record TireLike(float radius, class_243 rotation, class_243 offset, Optional<class_2960> model, float minimumFriction) {
   public static final Codec<TireLike> CODEC = RecordCodecBuilder.create(
      i -> i.group(
            Codec.FLOAT.optionalFieldOf("radius", 1.0F).forGetter(TireLike::radius),
            class_243.field_38277.optionalFieldOf("rotation", new class_243(90.0, 0.0, 0.0)).forGetter(TireLike::rotation),
            class_243.field_38277.optionalFieldOf("offset", new class_243(0.0, 0.0, 0.0)).forGetter(TireLike::offset),
            class_2960.field_25139.optionalFieldOf("model").forGetter(TireLike::model),
            Codec.FLOAT.optionalFieldOf("minimumFriction", 0.0F).forGetter(TireLike::minimumFriction)
         )
         .apply(i, TireLike::new)
   );
   public static final TireLike SMALL_TIRE = new TireLike(0.75F);
   public static final TireLike TIRE = new TireLike(0.96875F);
   public static final TireLike LARGE_TIRE = new TireLike(1.25F);
   public static final TireLike MONSTROUS_TIRE = new TireLike(2.0F);
   public static final TireLike CRUSHING_WHEEL = new TireLike(1.0F);
   public static final TireLike WATER_WHEEL = new TireLike(1.0F);
   public static final TireLike FLYWHEEL = new TireLike(1.375F);
   public static final TireLike LARGE_WATER_WHEEL = new TireLike(2.4375F);
   public static final TireLike ROCKCUTTING_WHEEL = new TireLike(
      0.8F, new class_243(90.0, 0.0, 0.0), class_243.field_1353, Offroad.path("block/rockcutting_wheel/wheel"), 0.0F
   );
   public static final TireLike MECHANICAL_ROLLER = new TireLike(
      0.7F, class_243.field_1353, new class_243(0.0, -0.5, 0.0), Create.asResource("block/mechanical_roller/wheel"), 0.0F
   );

   public TireLike(float radius, class_243 rotation, class_243 offset, @Nullable class_2960 model, float minimumFriction) {
      this(radius, rotation, offset, Optional.ofNullable(model), minimumFriction);
   }

   public TireLike(float radius, class_243 rotation, class_243 offset, @Nullable class_2960 model) {
      this(radius, rotation, offset, Optional.ofNullable(model), 0.0F);
   }

   public TireLike(float radius) {
      this(radius, new class_243(90.0, 0.0, 0.0), new class_243(0.0, 0.0, 0.0), Optional.empty(), 0.0F);
   }

   public TireLike(float radius, class_2960 model) {
      this(radius, new class_243(90.0, 0.0, 0.0), new class_243(0.0, 0.0, 0.0), Optional.of(model), 0.0F);
   }
}
