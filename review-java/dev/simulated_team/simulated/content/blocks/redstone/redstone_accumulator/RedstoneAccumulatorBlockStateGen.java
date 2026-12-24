package dev.simulated_team.simulated.content.blocks.redstone.redstone_accumulator;

import com.google.common.collect.UnmodifiableIterator;
import com.simibubi.create.foundation.data.modelgen.ModelFile;
import com.simibubi.create.foundation.data.modelgen.MultiPartBlockStateBuilder;
import com.simibubi.create.foundation.data.modelgen.ConfiguredModel.Builder;
import com.simibubi.create.foundation.data.modelgen.MultiPartBlockStateBuilder.PartBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import dev.simulated_team.simulated.Simulated;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2680;

public class RedstoneAccumulatorBlockStateGen {
   public static Builder<PartBuilder> rotateHorizontal(class_2350 direction, Builder<PartBuilder> builder) {
      int angleOffset = 0;
      builder.rotationY(((int)direction.method_10144() + 0) % 360);
      return builder;
   }

   public static <P extends RedstoneAccumulatorBlock> NonNullBiConsumer<DataGenContext<class_2248, P>, RegistrateBlockstateProvider> generate() {
      return (ctx, prov) -> {
         ModelFile backOff = sub(prov, "block_back_off");
         ModelFile backOn = sub(prov, "block_back_on");
         ModelFile front = sub(prov, "block_front");
         ModelFile middleOff = sub(prov, "block_middle_off");
         ModelFile middleOn = sub(prov, "block_middle_on");
         ModelFile torchOff = sub(prov, "torch_off");
         ModelFile torchOn = sub(prov, "torch_on");
         MultiPartBlockStateBuilder builder = prov.getMultipartBuilder((class_2248)ctx.get());
         UnmodifiableIterator var10 = ((RedstoneAccumulatorBlock)ctx.get()).method_9595().method_11662().iterator();

         while (var10.hasNext()) {
            class_2680 state = (class_2680)var10.next();
            class_2350 facing = (class_2350)state.method_11654(RedstoneAccumulatorBlock.field_11177);
            boolean powered = (Boolean)state.method_11654(RedstoneAccumulatorBlock.field_10911);
            boolean sidePowered = (Boolean)state.method_11654(RedstoneAccumulatorBlock.SIDE_POWERED);
            boolean powering = (Boolean)state.method_11654(RedstoneAccumulatorBlock.POWERING);
            int yRot = (int)facing.method_10153().method_10144();
            ((PartBuilder)((PartBuilder)((PartBuilder)((PartBuilder)builder.part().modelFile(front).rotationY(yRot).addModel())
                        .condition(RedstoneAccumulatorBlock.field_11177, new class_2350[]{facing})
                        .end()
                        .part()
                        .modelFile(powered ? backOn : backOff)
                        .rotationY(yRot)
                        .addModel())
                     .condition(RedstoneAccumulatorBlock.field_10911, new Boolean[]{powered})
                     .condition(RedstoneAccumulatorBlock.field_11177, new class_2350[]{facing})
                     .end()
                     .part()
                     .modelFile(sidePowered ? middleOn : middleOff)
                     .rotationY(yRot)
                     .addModel())
                  .condition(RedstoneAccumulatorBlock.SIDE_POWERED, new Boolean[]{sidePowered})
                  .condition(RedstoneAccumulatorBlock.field_11177, new class_2350[]{facing})
                  .end()
                  .part()
                  .modelFile(powering ? torchOn : torchOff)
                  .rotationY(yRot)
                  .addModel())
               .condition(RedstoneAccumulatorBlock.POWERING, new Boolean[]{powering})
               .condition(RedstoneAccumulatorBlock.field_11177, new class_2350[]{facing})
               .end();
         }
      };
   }

   private static ModelFile sub(RegistrateBlockstateProvider p, String suffix) {
      return p.models().getExistingFile(Simulated.path("block/redstone_accumulator/" + suffix));
   }
}
