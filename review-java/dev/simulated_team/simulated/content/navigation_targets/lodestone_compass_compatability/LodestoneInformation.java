package dev.simulated_team.simulated.content.navigation_targets.lodestone_compass_compatability;

import java.util.UUID;
import net.minecraft.class_2487;
import org.joml.Vector3d;

public record LodestoneInformation(UUID id, Vector3d projectedPos) {
   public class_2487 saveAsCompound() {
      class_2487 data = new class_2487();
      data.method_25927("trackerID", this.id);
      return data;
   }

   public static LodestoneInformation loadFromCompound(class_2487 tag) {
      return new LodestoneInformation(tag.method_25926("trackerID"), new Vector3d());
   }
}
