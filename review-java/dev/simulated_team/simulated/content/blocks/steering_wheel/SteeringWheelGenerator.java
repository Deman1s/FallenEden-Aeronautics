package dev.simulated_team.simulated.content.blocks.steering_wheel;

import com.simibubi.create.content.redstone.thresholdSwitch.ThresholdSwitchBlock;
import com.simibubi.create.foundation.data.SpecialBlockStateGen;
import com.simibubi.create.foundation.data.modelgen.ModelFile;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import dev.simulated_team.simulated.Simulated;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2680;

public class SteeringWheelGenerator extends SpecialBlockStateGen {
   protected int getXRotation(class_2680 state) {
      return 0;
   }

   protected int getYRotation(class_2680 state) {
      return this.horizontalAngle((class_2350)state.method_11654(ThresholdSwitchBlock.field_11177)) + 180;
   }

   public <T extends class_2248> ModelFile getModel(DataGenContext<class_2248, T> ctx, RegistrateBlockstateProvider prov, class_2680 state) {
      return prov.models()
         .getExistingFile(Simulated.path(state.method_11654(SteeringWheelBlock.ON_FLOOR) ? "block/steering_wheel/block" : "block/steering_wheel/block_up"));
   }
}
