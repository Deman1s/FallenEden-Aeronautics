package dev.simulated_team.simulated.ponder.instructions;

import dev.simulated_team.simulated.ponder.SmoothMovementUtils;
import dev.simulated_team.simulated.ponder.records.ScrollingSceneRecord;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.PonderInstruction;
import net.minecraft.class_243;

public class ScrollingSceneInstruction extends PonderInstruction {
   public ScrollingSceneInstruction(ScrollingSceneRecord scrollingScene, boolean moveCloseToFar) {
      class_243 movement = class_243.method_24954(scrollingScene.directionTravelling().method_10163().method_35862(scrollingScene.groundLength()));
      scrollingScene.scene()
         .addInstruction(
            CustomAnimateWorldSectionInstruction.move(
               moveCloseToFar ? scrollingScene.groundClose() : scrollingScene.groundFar(), movement.method_1021(-2.0), 0, SmoothMovementUtils.linear()
            )
         );
      scrollingScene.scene()
         .addInstruction(
            CustomAnimateWorldSectionInstruction.move(scrollingScene.groundClose(), movement, scrollingScene.ticksPerCycle(), SmoothMovementUtils.linear())
         );
      scrollingScene.scene()
         .addInstruction(
            CustomAnimateWorldSectionInstruction.move(scrollingScene.groundFar(), movement, scrollingScene.ticksPerCycle(), SmoothMovementUtils.linear())
         );
   }

   public boolean isComplete() {
      return true;
   }

   public void tick(PonderScene scene) {
   }
}
