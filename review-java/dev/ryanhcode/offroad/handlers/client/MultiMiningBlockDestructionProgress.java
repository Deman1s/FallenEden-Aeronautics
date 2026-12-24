package dev.ryanhcode.offroad.handlers.client;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Map;
import net.minecraft.class_2338;
import net.minecraft.class_3191;

public class MultiMiningBlockDestructionProgress extends class_3191 {
   public final Map<class_2338, class_3191> otherProgresses = new Object2ObjectOpenHashMap();

   public MultiMiningBlockDestructionProgress(int id, class_2338 pos) {
      super(id, pos);
   }
}
