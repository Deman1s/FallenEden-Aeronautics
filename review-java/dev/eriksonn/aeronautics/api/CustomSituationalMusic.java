package dev.eriksonn.aeronautics.api;

import dev.eriksonn.aeronautics.index.client.AeroClientRegistries;
import java.util.Map.Entry;
import net.minecraft.class_5195;
import net.minecraft.class_5321;
import net.minecraft.class_638;
import net.minecraft.class_746;

public record CustomSituationalMusic(class_5195 music, CustomSituationalMusic.Condition condition) {
   public static class_5195 getSituationalMusic(class_638 level, class_746 player) {
      for (Entry<class_5321<CustomSituationalMusic>, CustomSituationalMusic> entry : AeroClientRegistries.CUSTOM_SITUATIONAL_MUSIC
         .asVanillaRegistry()
         .method_29722()) {
         CustomSituationalMusic value = entry.getValue();
         if (value.condition().test(level, player)) {
            return value.music();
         }
      }

      return null;
   }

   @FunctionalInterface
   public interface Condition {
      boolean test(class_638 var1, class_746 var2);
   }
}
