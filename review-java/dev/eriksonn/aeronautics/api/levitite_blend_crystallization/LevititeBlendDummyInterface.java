package dev.eriksonn.aeronautics.api.levitite_blend_crystallization;

import java.util.Set;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_3610;

public interface LevititeBlendDummyInterface {
   default void levititeBlendTick(class_1937 level, class_2338 pos, class_3610 state) {
      Set<class_2338> tickedPositions = LevititeCrystallizerManager.getTickedPositions(level);
      if (!tickedPositions.contains(pos)) {
         LevititeBlendHelper.checkSurroundingSources(level, pos, state);
      }
   }
}
