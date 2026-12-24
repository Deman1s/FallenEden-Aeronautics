package dev.eriksonn.aeronautics.index;

import com.simibubi.create.foundation.transfer.fluid.BaseFlowingFluid.Flowing;
import com.tterrag.registrate.builders.FluidBuilder;
import com.tterrag.registrate.util.entry.FluidEntry;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.content.blocks.levitite.LevititeBlendSource;
import dev.eriksonn.aeronautics.content.fluids.LevititeBlendFluid;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import falleneden.aero.LeDok;

public class AeroFluids {
   private static final SimulatedRegistrate REGISTRATE = Aeronautics.getRegistrate();
   public static final FluidEntry<Flowing> LEVITITE_BLEND = ((FluidBuilder)((FluidBuilder)LeDok.attributes(
               REGISTRATE.fluid("levitite_blend", Aeronautics.path("fluid/levitite_blend_still"), Aeronautics.path("fluid/levitite_blend_flow"))
                  .lang("Levitite Blend")
                  .fluidProperties(p -> p.levelDecreasePerBlock(2).tickRate(25).slopeFindDistance(3).explosionResistance(100.0F)),
               LevititeBlendFluid.AttributeHandler::new
            )
            .source(LevititeBlendSource::new)
            .block()
            .build())
         .bucket()
         .build())
      .register();

   public static void init() {
   }
}
