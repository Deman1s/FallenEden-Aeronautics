package dev.simulated_team.simulated.util;

import dev.simulated_team.simulated.network.packets.BlockEntityObservedPacket;
import foundry.veil.api.network.VeilPacketManager;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_8710;

public interface Observable {
   default void onObserved(class_1657 player) {
   }

   default void sendObserved(class_2338 pos) {
      VeilPacketManager.server().sendPacket(new class_8710[]{new BlockEntityObservedPacket(pos)});
   }
}
