package dev.simulated_team.simulated.content.display_sources;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.SingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import com.simibubi.create.foundation.gui.ModularGuiLineBuilder;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.content.blocks.docking_connector.DockingConnectorBlockEntity;
import net.minecraft.class_2561;
import net.minecraft.class_5250;

public class DockingConnectorDisplaySource extends SingleLineDisplaySource {
   protected class_5250 provideLine(DisplayLinkContext context, DisplayTargetStats stats) {
      if (context.getSourceBlockEntity() instanceof DockingConnectorBlockEntity be) {
         DockingConnectorBlockEntity otherConnector = be.getOtherConnector();
         if (otherConnector != null) {
            SubLevel otherSubLevel = Sable.HELPER.getContaining(otherConnector);
            if (otherSubLevel != null) {
               String name = otherSubLevel.getName();
               return name != null ? class_2561.method_43470(name) : EMPTY_LINE.method_27661();
            }
         }

         return EMPTY_LINE.method_27661();
      } else {
         return EMPTY_LINE.method_27661();
      }
   }

   public void initConfigurationWidgets(DisplayLinkContext context, ModularGuiLineBuilder builder, boolean isFirstLine) {
      super.initConfigurationWidgets(context, builder, isFirstLine);
   }

   protected String getTranslationKey() {
      return "sublevel_name";
   }

   protected boolean allowsLabeling(DisplayLinkContext context) {
      return true;
   }
}
