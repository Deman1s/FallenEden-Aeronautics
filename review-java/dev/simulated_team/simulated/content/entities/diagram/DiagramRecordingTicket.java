package dev.simulated_team.simulated.content.entities.diagram;

import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import java.util.List;
import net.minecraft.class_3222;

record DiagramRecordingTicket(ServerSubLevel subLevel, List<class_3222> players) {
   public boolean isValid() {
      for (class_3222 player : this.players) {
         if (player.method_31481() || player.method_37908() != this.subLevel.getLevel()) {
            return false;
         }
      }

      return this.subLevel != null && !this.subLevel.isRemoved();
   }
}
