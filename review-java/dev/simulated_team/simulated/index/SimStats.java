package dev.simulated_team.simulated.index;

import java.util.function.Supplier;
import net.createmod.catnip.lang.LangNumberFormat;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3446;

public abstract class SimStats {
   public static class_3446 FORMAT_MEALS = val -> val == 0
      ? String.valueOf(val)
      : class_2561.method_43469("stat.simulated.format.meals", new Object[]{val}).getString();
   private static final double CHARACTERS_PER_SHORT_STORY = 30000.0;
   public static class_3446 FORMAT_SHORT_STORIES = val -> val < 7500.0
      ? String.valueOf(val)
      : class_2561.method_43469("stat.simulated.format.short_stories", new Object[]{LangNumberFormat.format(val / 30000.0)}).getString();
   public static SimStats.Stat INTERACT_WITH_ASSEMBLER;
   public static SimStats.Stat INTERACT_WITH_CONTRAPTION_DIAGRAM;
   public static SimStats.Stat INTERACT_WITH_HANDLE;
   public static SimStats.Stat INTERACT_WITH_STEERING_WHEEL;
   public static SimStats.Stat PORTABLE_ENGINES_FED;
   public static SimStats.Stat SIMULATED_CONTRAPTIONS_NAMED;
   public static SimStats.Stat TYPEWRITER_KEY_PRESSES;

   public void init() {
      INTERACT_WITH_ASSEMBLER = this.makeCustomStat("interact_with_assembler", class_3446.field_16975);
      INTERACT_WITH_CONTRAPTION_DIAGRAM = this.makeCustomStat("interact_with_contraption_diagram", class_3446.field_16975);
      INTERACT_WITH_HANDLE = this.makeCustomStat("interact_with_handle", class_3446.field_16975);
      INTERACT_WITH_STEERING_WHEEL = this.makeCustomStat("interact_with_steering_wheel", class_3446.field_16975);
      PORTABLE_ENGINES_FED = this.makeCustomStat("portable_engines_fed", FORMAT_MEALS);
      SIMULATED_CONTRAPTIONS_NAMED = this.makeCustomStat("simulated_contraptions_named", class_3446.field_16975);
      TYPEWRITER_KEY_PRESSES = this.makeCustomStat("typewriter_key_presses", FORMAT_SHORT_STORIES);
   }

   protected abstract SimStats.Stat makeCustomStat(String var1, class_3446 var2);

   public record Stat(Supplier<class_2960> identifier, class_3446 formatter) {
      public void awardTo(class_1657 player) {
         player.method_7281(this.identifier.get());
      }
   }
}
