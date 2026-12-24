package dev.simulated_team.simulated.content.worldgen;

import net.minecraft.class_1928;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_1928.class_4310;
import org.jetbrains.annotations.Nullable;

public class AirshipReadyPreset extends SimulatedWorldPreset {
   public AirshipReadyPreset(class_2960 id, @Nullable class_2561 description) {
      super(id, description);
   }

   @Override
   public void modifyGameRules(class_1928 gameRules) {
      ((class_4310)gameRules.method_20746(class_1928.field_19390)).method_20758(false, null);
      ((class_4310)gameRules.method_20746(class_1928.field_21832)).method_20758(false, null);
      ((class_4310)gameRules.method_20746(class_1928.field_19406)).method_20758(false, null);
      ((class_4310)gameRules.method_20746(class_1928.field_19396)).method_20758(false, null);
   }
}
