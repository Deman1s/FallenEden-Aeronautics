package dev.simulated_team.simulated.data;

import com.simibubi.create.content.kinetics.base.DirectionalAxisKineticBlock;
import com.simibubi.create.content.redstone.DirectedDirectionalBlock;
import com.simibubi.create.foundation.data.BlockStateGen;
import com.simibubi.create.foundation.data.modelgen.ItemModelBuilder;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.providers.RegistrateItemModelProvider;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import dev.simulated_team.simulated.content.blocks.redstone.redstone_inductor.RedstoneInductorBlock;
import dev.simulated_team.simulated.content.blocks.symmetric_sail.SymmetricSailBlock;
import dev.simulated_team.simulated.content.blocks.util.AbstractDirectionalAxisBlock;
import dev.simulated_team.simulated.service.SimBlockStateService;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2363;
import net.minecraft.class_2680;
import net.minecraft.class_2738;
import net.minecraft.class_2741;
import net.minecraft.class_2960;
import net.minecraft.class_2350.class_2351;

public class SimBlockStateGen {
   public static <T extends DirectionalAxisKineticBlock> void directionalKineticAxisBlockstate(
      DataGenContext<class_2248, T> ctx, RegistrateBlockstateProvider prov
   ) {
      BlockStateGen.directionalAxisBlock(
         ctx,
         prov,
         (blockState, vertical) -> prov.models().getExistingFile(prov.modLoc("block/" + ctx.getName() + "/block_" + (vertical ? "vertical" : "horizontal")))
      );
   }

   public static <T extends class_2248> void facingPoweredAxisBlockstate(DataGenContext<class_2248, T> ctx, RegistrateBlockstateProvider prov) {
      prov.directionalBlock(
         (class_2248)ctx.getEntry(),
         blockState -> prov.models()
            .getExistingFile(prov.modLoc("block/" + ctx.getName() + "/block" + (blockState.method_11654(class_2741.field_12484) ? "_powered" : "")))
      );
   }

   public static <T extends class_2248> void facingBlockstate(DataGenContext<class_2248, T> ctx, RegistrateBlockstateProvider prov, String modelPath) {
      prov.directionalBlock((class_2248)ctx.getEntry(), blockState -> prov.models().getExistingFile(prov.modLoc(modelPath)));
   }

   public static <T extends class_2248> void horizontalFacingLitBlockstate(DataGenContext<class_2248, T> ctx, RegistrateBlockstateProvider prov) {
      prov.horizontalBlock(
         (class_2248)ctx.get(),
         blockState -> prov.models()
            .getExistingFile(prov.modLoc("block/" + ctx.getName() + "/block" + (blockState.method_11654(class_2363.field_11105) ? "_lit" : "")))
      );
   }

   public static <T extends class_2248> void redstoneInductorBlockstate(DataGenContext<class_2248, T> ctx, RegistrateBlockstateProvider prov) {
      prov.horizontalBlock(
         (class_2248)ctx.getEntry(),
         blockState -> {
            boolean inverted = (Boolean)blockState.method_11654(RedstoneInductorBlock.INVERTED);
            return prov.models()
               .getExistingFile(
                  prov.modLoc(
                     "block/" + ctx.getName() + "/block" + (inverted ? "_inverted" : "") + (blockState.method_11654(class_2741.field_12484) ? "_powered" : "")
                  )
               );
         }
      );
   }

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

   public static <I extends class_1747> NonNullBiConsumer<DataGenContext<class_1792, I>, RegistrateItemModelProvider> coloredBlockItemModel(
      String texture, String... folders
   ) {
      return (c, p) -> {
         String path = "block";

         for (String folder : folders) {
            path = path + "/" + ("_".equals(folder) ? c.getName() : folder);
         }

         ((ItemModelBuilder)p.withExistingParent(c.getName(), p.modLoc(path))).texture("0", p.modLoc("block/" + texture));
      };
   }

   public static <T extends AbstractDirectionalAxisBlock> void directionalAxisBlock(DataGenContext<class_2248, T> ctx, RegistrateBlockstateProvider prov) {
      SimBlockStateService.INSTANCE
         .directionalAxisBlock(
            ctx,
            prov,
            (blockState, vertical) -> prov.models().getExistingFile(prov.modLoc("block/" + ctx.getName() + "/block_" + (vertical ? "vertical" : "horizontal")))
         );
   }

   public static SimBlockStateGen.XYHolder xySymmetricSail(class_2680 state) {
      class_2351 axis = (class_2351)state.method_11654(SymmetricSailBlock.field_11459);
      return new SimBlockStateGen.XYHolder(
         axis == class_2351.field_11052 ? 0 : 90, axis == class_2351.field_11048 ? 90 : (axis == class_2351.field_11051 ? 180 : 0)
      );
   }

   public static SimBlockStateGen.XYHolder xyAltitudeSensor(class_2680 state) {
      int yRot = ((int)((class_2350)state.method_11654(class_2741.field_12481)).method_10144() + 180) % 360;
      int xRot = ((class_2738)state.method_11654(class_2741.field_12555)).ordinal() * 90;
      return new SimBlockStateGen.XYHolder(xRot, yRot);
   }

   public static <I extends class_1747, P> NonNullFunction<ItemBuilder<I, P>, P> customItemModel(class_2960 path) {
      return b -> b.model(customBlockItemModel(path)).build();
   }

   public static <I extends class_1747> NonNullBiConsumer<DataGenContext<class_1792, I>, RegistrateItemModelProvider> customBlockItemModel(class_2960 path) {
      return (c, p) -> p.withExistingParent(c.getName(), path);
   }

   public static SimBlockStateGen.XYHolder xyLaser(class_2680 state) {
      class_2350 dir = (class_2350)state.method_11654(class_2741.field_12481);
      int yRot = (int)((dir.method_10166().method_10178() ? 0.0F : dir.method_10144()) + 180.0F);

      int xRot = switch ((class_2738)state.method_11654(DirectedDirectionalBlock.TARGET)) {
         case field_12473 -> -90;
         case field_12471 -> 0;
         case field_12475 -> 90;
         default -> throw new MatchException(null, null);
      };
      return new SimBlockStateGen.XYHolder((xRot + 360) % 360, (yRot + 360) % 360);
   }

   public record XYHolder(int xRot, int yRot) {
   }
}
