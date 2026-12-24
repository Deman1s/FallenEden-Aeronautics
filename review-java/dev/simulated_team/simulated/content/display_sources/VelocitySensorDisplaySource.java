package dev.simulated_team.simulated.content.display_sources;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import dev.simulated_team.simulated.content.blocks.velocity_sensor.VelocitySensorBlockEntity;
import dev.simulated_team.simulated.data.SimLang;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_5250;

public class VelocitySensorDisplaySource extends AbstractNumericDisplaysource {
   @Override
   List<class_2561> getOptions() {
      return SimLang.translatedOptions("display_source.velocity_sensor", "speed");
   }

   @Override
   String getKey() {
      return "velocity_sensor.data";
   }

   @Override
   String getSelectionKey() {
      return "VeclotySensorSelection";
   }

   @Override
   public int getWidth() {
      return 90;
   }

   protected class_5250 provideLine(DisplayLinkContext displayLinkContext, DisplayTargetStats displayTargetStats) {
      if (displayLinkContext.getSourceBlockEntity() instanceof VelocitySensorBlockEntity vbe) {
         return displayLinkContext.sourceConfig().method_10550(this.getSelectionKey()) == 0
            ? SimLang.number(Math.abs(vbe.getAdjustedVelocity())).text(" m/s").component()
            : ZERO.method_27661();
      } else {
         return ZERO.method_27661();
      }
   }
}
