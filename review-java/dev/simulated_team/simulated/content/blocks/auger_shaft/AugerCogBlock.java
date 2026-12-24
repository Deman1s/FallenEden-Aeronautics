package dev.simulated_team.simulated.content.blocks.auger_shaft;

import com.simibubi.create.content.kinetics.simpleRelays.ICogWheel;
import dev.simulated_team.simulated.index.SimBlocks;
import net.minecraft.class_1269;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_4538;
import net.minecraft.class_4970.class_2251;

public class AugerCogBlock extends AugerShaftBlock implements ICogWheel {
   public AugerCogBlock(class_2251 properties) {
      super(properties);
   }

   public boolean isSmallCog() {
      return true;
   }

   @Override
   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      class_1937 level = context.method_8045();
      return level.field_9236 ? class_1269.field_5812 : this.transformAuger(state, SimBlocks.AUGER_SHAFT.getDefaultState(), context, level);
   }

   protected boolean method_9558(class_2680 state, class_4538 level, class_2338 pos) {
      return super.method_9558(state, level, pos);
   }
}
