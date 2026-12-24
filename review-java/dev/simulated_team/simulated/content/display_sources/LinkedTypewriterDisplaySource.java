package dev.simulated_team.simulated.content.display_sources;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.SingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.LinkedTypewriterBlockEntity;
import net.minecraft.class_2561;
import net.minecraft.class_5250;

public class LinkedTypewriterDisplaySource extends SingleLineDisplaySource {
   protected class_5250 provideLine(DisplayLinkContext context, DisplayTargetStats stats) {
      return context.getSourceBlockEntity() instanceof LinkedTypewriterBlockEntity be ? class_2561.method_43470(be.getTypedEntry()) : EMPTY_LINE.method_27661();
   }

   protected String getTranslationKey() {
      return "typewriter.typed_text";
   }

   protected boolean allowsLabeling(DisplayLinkContext context) {
      return true;
   }
}
