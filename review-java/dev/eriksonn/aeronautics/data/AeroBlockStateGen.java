package dev.eriksonn.aeronautics.data;

import com.simibubi.create.content.kinetics.base.DirectionalAxisKineticBlock;
import com.simibubi.create.foundation.data.BlockStateGen;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import net.minecraft.class_2248;
import net.minecraft.class_2741;

public class AeroBlockStateGen {
   public static <T extends DirectionalAxisKineticBlock> void directionalPoweredAxisBlockstate(
      DataGenContext<class_2248, T> ctx, RegistrateBlockstateProvider prov
   ) {
      BlockStateGen.directionalAxisBlock(
         ctx,
         prov,
         (blockState, vertical) -> prov.models()
            .getExistingFile(
               prov.modLoc(
                  "block/"
                     + ctx.getName()
                     + "/block_"
                     + (vertical ? "vertical" : "horizontal")
                     + (blockState.method_11654(class_2741.field_12484) ? "_powered" : "")
               )
            )
      );
   }
}
