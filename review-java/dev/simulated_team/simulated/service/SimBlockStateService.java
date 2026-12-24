package dev.simulated_team.simulated.service;

import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import dev.simulated_team.simulated.content.blocks.auger_shaft.AugerShaftBlock;
import dev.simulated_team.simulated.content.blocks.util.AbstractDirectionalAxisBlock;
import dev.simulated_team.simulated.data.SimBlockStateGen;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.class_2248;
import net.minecraft.class_2680;

public interface SimBlockStateService {
   SimBlockStateService INSTANCE = ServiceUtil.load(SimBlockStateService.class);

   <T extends class_2248> void genericModelBuilder(
      DataGenContext<class_2248, T> var1,
      RegistrateBlockstateProvider var2,
      Function<class_2680, SimBlockStateGen.XYHolder> var3,
      Function<class_2680, Object> var4
   );

   <P extends AugerShaftBlock> NonNullBiConsumer<DataGenContext<class_2248, P>, RegistrateBlockstateProvider> augerShaftGenerate(String var1, boolean var2);

   <T extends AbstractDirectionalAxisBlock> void directionalAxisBlock(
      DataGenContext<class_2248, T> var1, RegistrateBlockstateProvider var2, BiFunction<class_2680, Boolean, Object> var3
   );
}
