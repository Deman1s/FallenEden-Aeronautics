package dev.eriksonn.aeronautics.index;

import com.simibubi.create.content.contraptions.render.ContraptionEntityRenderer;
import com.tterrag.registrate.builders.EntityBuilder;
import com.tterrag.registrate.util.entry.EntityEntry;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.content.blocks.hot_air.gust.GustEntity;
import dev.eriksonn.aeronautics.content.blocks.propeller.bearing.contraption.PropellerBearingContraptionEntity;
import dev.simulated_team.simulated.index.SimEntityTypes;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import net.minecraft.class_1311;
import net.minecraft.class_6344;

public class AeroEntityTypes {
   private static final SimulatedRegistrate REGISTRATE = Aeronautics.getRegistrate();
   public static final EntityEntry<PropellerBearingContraptionEntity> PROPELLER_CONTROLLED_CONTRAPTION = ((EntityBuilder)REGISTRATE.entity(
            "propeller_bearing_contraption", PropellerBearingContraptionEntity::new, class_1311.field_17715
         )
         .renderer(() -> ContraptionEntityRenderer::new)
         .transform(
            builder -> SimEntityTypes.applyLoaderSpecificTransform(builder, new SimEntityTypes.EntityLoaderData(20, 40, 1.0F, 1.0F, 0.0F, true, true, false))
         ))
      .register();
   public static final EntityEntry<GustEntity> GUST = ((EntityBuilder)REGISTRATE.entity("gust", GustEntity::new, class_1311.field_17715)
         .renderer(() -> class_6344::new)
         .transform(
            builder -> SimEntityTypes.applyLoaderSpecificTransform(builder, new SimEntityTypes.EntityLoaderData(20, 3, 1.0F, 1.0F, 0.0F, true, true, false))
         ))
      .register();

   public static void init() {
   }
}
