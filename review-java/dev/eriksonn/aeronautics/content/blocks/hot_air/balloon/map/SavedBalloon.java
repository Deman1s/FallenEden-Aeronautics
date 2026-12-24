package dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.map;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.eriksonn.aeronautics.content.blocks.hot_air.lifting_gas.LiftingGasHolder;
import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import java.util.List;
import net.minecraft.class_2338;

public record SavedBalloon(BoundingBox3i bounds, class_2338 controllerPos, List<LiftingGasHolder> gasData) {
   public static final Codec<SavedBalloon> CODEC = RecordCodecBuilder.create(
      instance -> instance.group(
            BoundingBox3i.CODEC.fieldOf("bounds").forGetter(SavedBalloon::bounds),
            class_2338.field_25064.fieldOf("pos").forGetter(SavedBalloon::controllerPos),
            LiftingGasHolder.CODEC.listOf().fieldOf("gasData").forGetter(SavedBalloon::gasData)
         )
         .apply(instance, SavedBalloon::new)
   );
}
