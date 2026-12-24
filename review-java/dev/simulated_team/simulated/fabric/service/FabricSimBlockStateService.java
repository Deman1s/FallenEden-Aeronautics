package dev.simulated_team.simulated.fabric.service;

import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import dev.simulated_team.simulated.content.blocks.auger_shaft.AugerShaftBlock;
import dev.simulated_team.simulated.content.blocks.util.AbstractDirectionalAxisBlock;
import dev.simulated_team.simulated.data.SimBlockStateGen;
import dev.simulated_team.simulated.service.SimBlockStateService;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.class_2248;
import net.minecraft.class_2680;

public class FabricSimBlockStateService implements SimBlockStateService {
   @Override
   public <T extends class_2248> void genericModelBuilder(
      DataGenContext<class_2248, T> ctx,
      RegistrateBlockstateProvider prov,
      Function<class_2680, SimBlockStateGen.XYHolder> xyGetter,
      Function<class_2680, Object> modelGetter
   ) {
   }

   @Override
   public <P extends AugerShaftBlock> NonNullBiConsumer<DataGenContext<class_2248, P>, RegistrateBlockstateProvider> augerShaftGenerate(
      String name, boolean cog
   ) {
      return (ctx, prov) -> {};
   }

   @Override
   public <T extends AbstractDirectionalAxisBlock> void directionalAxisBlock(
      DataGenContext<class_2248, T> ctx, RegistrateBlockstateProvider prov, BiFunction<class_2680, Boolean, Object> modelFunc
   ) {
   }
}
