package dev.simulated_team.simulated.ponder.instructions;

import dev.simulated_team.simulated.content.blocks.docking_connector.DockingConnectorBlockEntity;
import net.createmod.ponder.api.level.PonderLevel;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.PonderInstruction;
import net.minecraft.class_2338;

public class LinkDockingConnectorsInstruction extends PonderInstruction {
   final class_2338 fromPos;
   final class_2338 toPos;

   public LinkDockingConnectorsInstruction(class_2338 fromPos, class_2338 toPos) {
      this.fromPos = fromPos;
      this.toPos = toPos;
   }

   public boolean isComplete() {
      return true;
   }

   public void tick(PonderScene scene) {
      PonderLevel world = scene.getWorld();
      if (world.method_8321(this.fromPos) instanceof DockingConnectorBlockEntity be1
         && world.method_8321(this.toPos) instanceof DockingConnectorBlockEntity be2) {
         be1.tank.connect(this.toPos, be2.tank);
      }
   }
}
