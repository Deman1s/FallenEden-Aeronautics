package dev.ryanhcode.offroad.index;

import com.simibubi.create.content.contraptions.render.ContraptionEntityRenderer;
import com.tterrag.registrate.builders.EntityBuilder;
import com.tterrag.registrate.util.entry.EntityEntry;
import dev.ryanhcode.offroad.Offroad;
import dev.ryanhcode.offroad.content.entities.BoreheadContraptionEntity;
import dev.simulated_team.simulated.index.SimEntityTypes;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import net.minecraft.class_1311;

public class OffroadEntityTypes {
   private static final SimulatedRegistrate REGISTRATE = Offroad.getRegistrate();
   public static final EntityEntry<BoreheadContraptionEntity> BOREHEAD_CONTRAPTION_ENTITY = ((EntityBuilder)REGISTRATE.entity(
            "borehead_contraption_entity", BoreheadContraptionEntity::new, class_1311.field_17715
         )
         .renderer(() -> ContraptionEntityRenderer::new)
         .transform(
            builder -> SimEntityTypes.applyLoaderSpecificTransform(builder, new SimEntityTypes.EntityLoaderData(20, 40, 1.0F, 1.0F, 0.0F, true, true, false))
         ))
      .register();

   public static void init() {
   }
}
