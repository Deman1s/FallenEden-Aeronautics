package dev.simulated_team.simulated.ponder.instructions;

import dev.simulated_team.simulated.content.blocks.docking_connector.DockingConnectorBlockEntity;
import net.createmod.ponder.api.level.PonderLevel;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.PonderInstruction;
import net.minecraft.class_2338;

public class ToggleConnectorLockInstruction extends PonderInstruction {
   class_2338 pos;
   boolean lock;

   public ToggleConnectorLockInstruction(class_2338 pos, boolean lock) {
      this.pos = pos;
      this.lock = lock;
   }

   public boolean isComplete() {
      return true;
   }

   public void tick(PonderScene scene) {
      PonderLevel world = scene.getWorld();
      if (world.method_8321(this.pos) instanceof DockingConnectorBlockEntity be) {
         be.setVirtualLock(this.lock);
         if (!this.lock) {
            be.tank.disconnect();
         }
      }
   }
}
