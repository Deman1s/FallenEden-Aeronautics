package dev.simulated_team.simulated.content.blocks.auger_shaft;

import net.minecraft.class_1799;
import net.minecraft.class_2338;

public interface ItemReciever {
   class_1799 onRecieveItem(class_1799 var1, class_2338 var2);

   boolean removed();

   boolean isActive();
}
