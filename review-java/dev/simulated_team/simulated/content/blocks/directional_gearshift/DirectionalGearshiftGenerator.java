package dev.simulated_team.simulated.content.blocks.directional_gearshift;

import com.google.common.collect.UnmodifiableIterator;
import com.simibubi.create.foundation.data.modelgen.ModelFile;
import com.simibubi.create.foundation.data.modelgen.MultiPartBlockStateBuilder;
import com.simibubi.create.foundation.data.modelgen.MultiPartBlockStateBuilder.PartBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import dev.simulated_team.simulated.Simulated;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2350.class_2351;

public class DirectionalGearshiftGenerator {
   public static <P extends DirectionalGearshiftBlock> void generate(DataGenContext<class_2248, P> context, RegistrateBlockstateProvider provider) {
      MultiPartBlockStateBuilder builder = provider.getMultipartBuilder((class_2248)context.get());
      UnmodifiableIterator var3 = ((DirectionalGearshiftBlock)context.get()).method_9595().method_11662().iterator();

      while (var3.hasNext()) {
         class_2680 state = (class_2680)var3.next();
         boolean alongFirst = (Boolean)state.method_11654(DirectionalGearshiftBlock.AXIS_ALONG_FIRST_COORDINATE);
         class_2350 direction = (class_2350)state.method_11654(DirectionalGearshiftBlock.FACING);
         boolean leftOn = (Boolean)state.method_11654(DirectionalGearshiftBlock.LEFT_POWERED);
         boolean rightOn = (Boolean)state.method_11654(DirectionalGearshiftBlock.RIGHT_POWERED);
         boolean vertical = direction.method_10166().method_10179() && direction.method_10166() == class_2351.field_11048 == alongFirst;
         int xRot = direction == class_2350.field_11033 ? 270 : (direction == class_2350.field_11036 ? 90 : 0);
         int yRot = direction.method_10166().method_10178() ? (alongFirst ? 0 : 90) : (int)direction.method_10144();
         ((PartBuilder)((PartBuilder)((PartBuilder)builder.part()
                     .modelFile(model(provider, "middle", false, vertical))
                     .rotationY(yRot)
                     .rotationX(xRot)
                     .addModel())
                  .condition(DirectionalGearshiftBlock.FACING, new class_2350[]{direction})
                  .condition(DirectionalGearshiftBlock.AXIS_ALONG_FIRST_COORDINATE, new Boolean[]{alongFirst})
                  .end()
                  .part()
                  .modelFile(model(provider, "left", leftOn, vertical))
                  .rotationY(yRot)
                  .rotationX(xRot)
                  .addModel())
               .condition(DirectionalGearshiftBlock.LEFT_POWERED, new Boolean[]{leftOn})
               .condition(DirectionalGearshiftBlock.FACING, new class_2350[]{direction})
               .condition(DirectionalGearshiftBlock.AXIS_ALONG_FIRST_COORDINATE, new Boolean[]{alongFirst})
               .end()
               .part()
               .modelFile(model(provider, "right", rightOn, vertical))
               .rotationY(yRot)
               .rotationX(xRot)
               .addModel())
            .condition(DirectionalGearshiftBlock.RIGHT_POWERED, new Boolean[]{rightOn})
            .condition(DirectionalGearshiftBlock.FACING, new class_2350[]{direction})
            .condition(DirectionalGearshiftBlock.AXIS_ALONG_FIRST_COORDINATE, new Boolean[]{alongFirst})
            .end()
            .part();
      }
   }

   private static ModelFile model(RegistrateBlockstateProvider p, String part, boolean powered, boolean vertical) {
      return p.models()
         .getExistingFile(Simulated.path("block/directional_gearshift/" + (vertical ? "vertical/" : "horizontal/") + part + (powered ? "_powered" : "")));
   }
}
