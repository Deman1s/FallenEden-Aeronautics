package dev.simulated_team.simulated.content.worldgen;

import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2791;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5454;
import net.minecraft.class_2338.class_2339;

public class EndSeaPreset extends SimulatedWorldPreset {
   public static class_243 PLAYER_SPAWN_POS = new class_243(0.0, -30.0, 0.0);

   public EndSeaPreset(class_2960 id, class_2561 description) {
      super(id, description);
   }

   @Override
   public void onPlayerJoin(class_3218 level, class_3222 player) {
      if (!level.method_27983().equals(class_1937.field_25181)) {
         player.method_26284(class_1937.field_25181, class_2338.method_49638(PLAYER_SPAWN_POS), 0.0F, true, false);
         class_3218 endLevel = level.method_8503().method_3847(class_1937.field_25181);
         class_5454 transition = new class_5454(endLevel, player, class_5454.field_52245);
         player.method_5731(transition);
         player.method_5859(PLAYER_SPAWN_POS.method_10216(), PLAYER_SPAWN_POS.method_10214(), PLAYER_SPAWN_POS.method_10215());
      }
   }

   @Override
   public void onChunkLoad(class_3218 level, class_2791 chunkAccess, boolean newChunk) {
      if (newChunk && chunkAccess.method_12004().equals(class_1923.field_35107) && level.method_27983().equals(class_1937.field_25181)) {
         SubLevelContainer container = SubLevelContainer.getContainer(level);
         Pose3d pose = new Pose3d();
         pose.position().set(-4.5, -41.0, -4.5);
         SubLevel subLevel = container.allocateNewSubLevel(pose);
         LevelPlot plot = subLevel.getPlot();
         int size = 5;
         class_2339 pos = new class_2339();
         plot.newEmptyChunk(plot.getCenterChunk());

         for (int i = -5; i < 5; i++) {
            for (int j = -5; j < 5; j++) {
               pos.method_10103(i, 0, j);
               plot.getEmbeddedLevelAccessor().method_8652(pos, class_2246.field_10340.method_9564(), 3);
            }
         }

         subLevel.updateLastPose();
      }
   }
}
