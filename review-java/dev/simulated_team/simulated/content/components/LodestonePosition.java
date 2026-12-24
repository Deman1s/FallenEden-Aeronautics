package dev.simulated_team.simulated.content.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.class_4208;

public record LodestonePosition(long id, class_4208 associatedPos) {
   public static final Codec<LodestonePosition> CODEC = RecordCodecBuilder.create(
      i -> i.group(Codec.LONG.fieldOf("ID").forGetter(LodestonePosition::id), class_4208.field_25066.fieldOf("POS").forGetter(LodestonePosition::associatedPos))
         .apply(i, LodestonePosition::new)
   );
}
