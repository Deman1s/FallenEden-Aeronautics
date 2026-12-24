package dev.simulated_team.simulated.content.worldgen;

import net.minecraft.class_1928;
import net.minecraft.class_2561;
import net.minecraft.class_2791;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import org.jetbrains.annotations.Nullable;

public class SimulatedWorldPreset {
   private final class_2960 id;
   @Nullable
   private final class_2561 description;

   public SimulatedWorldPreset(class_2960 id, @Nullable class_2561 description) {
      this.id = id;
      this.description = description;
   }

   public void onPlayerJoin(class_3218 level, class_3222 player) {
   }

   public void onChunkLoad(class_3218 level, class_2791 chunkAccess, boolean newChunk) {
   }

   public void modifyGameRules(class_1928 gameRules) {
   }

   public class_2960 id() {
      return this.id;
   }

   @Nullable
   public class_2561 description() {
      return this.description;
   }
}
