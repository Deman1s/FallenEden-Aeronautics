package dev.simulated_team.simulated.content.display_sources;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import dev.simulated_team.simulated.content.blocks.portable_engine.PortableEngineBlockEntity;
import dev.simulated_team.simulated.data.SimLang;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_5250;

public class PortableEngineDisplaySource extends AbstractNumericDisplaysource {
   @Override
   List<class_2561> getOptions() {
      return SimLang.translatedOptions("display_source.portable_engine", "current_burn", "total_burn");
   }

   @Override
   String getKey() {
      return "portable_engine.data";
   }

   @Override
   String getSelectionKey() {
      return "PortableEngineSelection";
   }

   protected class_5250 provideLine(DisplayLinkContext displayLinkContext, DisplayTargetStats displayTargetStats) {
      if (displayLinkContext.getSourceBlockEntity() instanceof PortableEngineBlockEntity be) {
         switch (displayLinkContext.sourceConfig().method_10550(this.getSelectionKey())) {
            case 0:
               if (be.isCurrentFuelInfinite()) {
                  return SimLang.translate("portable_engine.infinite").component();
               }

               return SimLang.number(be.getCurrentBurnTime() / 20.0).component();
            case 1:
               if (be.isCurrentFuelInfinite()) {
                  return SimLang.translate("portable_engine.infinite").component();
               }

               return SimLang.number(be.getTotalBurnTime() / 20.0).component();
            default:
               return ZERO.method_27661();
         }
      } else {
         return ZERO.method_27661();
      }
   }
}
