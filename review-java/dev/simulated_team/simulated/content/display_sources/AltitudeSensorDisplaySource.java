package dev.simulated_team.simulated.content.display_sources;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.NumericSingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import com.simibubi.create.foundation.gui.ModularGuiLineBuilder;
import dev.simulated_team.simulated.content.blocks.altitude_sensor.AltitudeSensorBlockEntity;
import dev.simulated_team.simulated.data.SimLang;
import net.minecraft.class_2561;
import net.minecraft.class_5250;

public class AltitudeSensorDisplaySource extends NumericSingleLineDisplaySource {
   protected class_5250 provideLine(DisplayLinkContext context, DisplayTargetStats stats) {
      if (context.getSourceBlockEntity() instanceof AltitudeSensorBlockEntity be) {
         switch (context.sourceConfig().method_10550("AltitudeSensorSelection")) {
            case 0:
               assert be.method_11002();

               float airPressure = (float)be.getAirPressure() * 100.0F;
               return class_2561.method_43470(String.format("%.2f%%", airPressure));
            case 1:
               return class_2561.method_43470(String.format("%.2f", be.getWorldHeight()));
            default:
               return EMPTY_LINE.method_27661();
         }
      } else {
         return ZERO.method_27661();
      }
   }

   public void initConfigurationWidgets(DisplayLinkContext context, ModularGuiLineBuilder builder, boolean isFirstLine) {
      super.initConfigurationWidgets(context, builder, isFirstLine);
      if (!isFirstLine) {
         builder.addSelectionScrollInput(
            0,
            95,
            (selectionScrollInput, label) -> selectionScrollInput.forOptions(
               SimLang.translatedOptions("display_source.altitude_sensor", "air_pressure", "height")
            ),
            "AltitudeSensorSelection"
         );
      }
   }

   protected String getTranslationKey() {
      return "altitude_sensor.data";
   }

   protected boolean allowsLabeling(DisplayLinkContext context) {
      return true;
   }
}
