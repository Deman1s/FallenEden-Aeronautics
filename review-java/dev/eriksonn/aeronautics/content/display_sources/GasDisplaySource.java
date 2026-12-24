package dev.eriksonn.aeronautics.content.display_sources;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.NumericSingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import com.simibubi.create.foundation.gui.ModularGuiLineBuilder;
import dev.eriksonn.aeronautics.content.blocks.hot_air.BlockEntityLiftingGasProvider;
import dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.ServerBalloon;
import dev.eriksonn.aeronautics.data.AeroLang;
import joptsimple.internal.Strings;
import net.createmod.catnip.lang.LangNumberFormat;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_3532;
import net.minecraft.class_5250;

public class GasDisplaySource extends NumericSingleLineDisplaySource {
   protected class_5250 provideLine(DisplayLinkContext displayLinkContext, DisplayTargetStats displayTargetStats) {
      if (displayLinkContext.getSourceBlockEntity() instanceof BlockEntityLiftingGasProvider provider) {
         if (provider.getBalloon() instanceof ServerBalloon info) {
            switch (displayLinkContext.sourceConfig().method_10550("GasDataSelection")) {
               case 0:
                  int totalBar = 15;
                  int capacity = info.getCapacity();
                  int targetBar = (int)Math.ceil(15.0 * info.getTotalTargetVolume() / capacity);
                  int volume = class_3532.method_15340((int)Math.ceil(15.0 * (info.getTotalFilledVolume() + info.getTotalVolumeChange()) / capacity), 0, 15);
                  return barComponent(volume, targetBar, 15);
               case 1:
                  return AeroLang.text(LangNumberFormat.format(info.getTotalLift())).component();
               default:
                  return ZERO.method_27661();
            }
         } else {
            return noBalloon();
         }
      } else {
         return ZERO.method_27661();
      }
   }

   private static class_5250 noBalloon() {
      return AeroLang.text("No Balloon above").component();
   }

   static class_5250 barComponent(int amount, int target, int total) {
      int lower = Math.min(amount, target - 1);
      int upper = Math.max(amount - target, 0);
      char filledChar = 9608;
      char halfFillChar = 9618;
      char emptyChar = 9617;
      return class_2561.method_43473()
         .method_10852(bars(Math.max(0, lower), class_124.field_1062, '█'))
         .method_10852(bars(Math.max(0, target - lower - 1), class_124.field_1063, '▒'));
   }

   private static class_5250 bars(int count, class_124 format, char ch) {
      return class_2561.method_43470(Strings.repeat(ch, count)).method_27692(format);
   }

   public void initConfigurationWidgets(DisplayLinkContext context, ModularGuiLineBuilder builder, boolean isFirstLine) {
      super.initConfigurationWidgets(context, builder, isFirstLine);
      if (!isFirstLine) {
         builder.addSelectionScrollInput(
            0,
            60,
            (selectionScrollInput, label) -> selectionScrollInput.forOptions(AeroLang.translatedOptions("display_source.lifting_gas", "volume", "total_lift")),
            "GasDataSelection"
         );
      }
   }

   protected boolean allowsLabeling(DisplayLinkContext displayLinkContext) {
      return true;
   }

   protected String getTranslationKey() {
      return "lifting_gas.data";
   }
}
