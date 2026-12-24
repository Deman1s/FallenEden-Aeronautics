package dev.simulated_team.simulated.util.hold_interaction;

import com.simibubi.create.CreateClient;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.simulated_team.simulated.content.blocks.behaviour.HoldTipBehaviour;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_5250;
import net.minecraft.class_638;

public class HoldTipManager {
   public static void tick() {
      class_310 mc = class_310.method_1551();
      class_239 target = mc.field_1765;
      if (target != null && target instanceof class_3965 result) {
         class_638 world = mc.field_1687;
         class_2338 pos = result.method_17777();
         if (world.method_8321(pos) instanceof SmartBlockEntity sbe) {
            for (BlockEntityBehaviour blockEntityBehaviour : sbe.getAllBehaviours()) {
               if (blockEntityBehaviour instanceof HoldTipBehaviour behaviour) {
                  class_5250 hoverTip = behaviour.getHoverTip(mc.field_1724, pos, sbe.method_11010());
                  if (hoverTip != null) {
                     List<class_5250> tip = new ArrayList<>();
                     tip.add(class_2561.method_43470(""));
                     tip.add(hoverTip);
                     CreateClient.VALUE_SETTINGS_HANDLER.showHoverTip(tip);
                  }
               }
            }
         }
      }
   }
}
