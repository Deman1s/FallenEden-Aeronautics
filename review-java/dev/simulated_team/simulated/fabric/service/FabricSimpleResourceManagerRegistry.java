package dev.simulated_team.simulated.fabric.service;

import dev.simulated_team.simulated.api.SimpleResourceManager;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_3302;

public class FabricSimpleResourceManagerRegistry implements SimpleResourceManager.Registry {
   public static final List<class_3302> LISTENERS = new ArrayList<>();

   @Override
   public void registerListener(class_3302 listener) {
      LISTENERS.add(listener);
   }
}
