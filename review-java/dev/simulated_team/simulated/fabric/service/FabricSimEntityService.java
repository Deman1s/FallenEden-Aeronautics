package dev.simulated_team.simulated.fabric.service;

import com.tterrag.registrate.builders.EntityBuilder;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.index.SimEntityTypes;
import dev.simulated_team.simulated.service.SimEntityService;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2487;
import net.minecraft.class_5134;

public class FabricSimEntityService implements SimEntityService {
   private static final AttachmentType<class_2487> CUSTOM_DATA = AttachmentRegistry.createPersistent(Simulated.path("custom_data"), class_2487.field_25128);

   @Override
   public class_2487 getCustomData(class_1297 entity) {
      return (class_2487)entity.getAttachedOrCreate(CUSTOM_DATA, class_2487::new);
   }

   @Override
   public double getPlayerReach(class_1657 player) {
      return player.method_45325(class_5134.field_47758);
   }

   @Override
   public boolean isFake(class_1657 player) {
      return player.getClass().getSimpleName().toLowerCase().contains("fake");
   }

   @Override
   public <T extends class_1297, P> EntityBuilder<T, P> loaderEntityTransform(EntityBuilder<T, P> builder, SimEntityTypes.EntityLoaderData data) {
      return builder.properties(properties -> {
         if (data.immuneToFire()) {
            properties.method_19947();
         }

         properties.method_17687(data.width(), data.height());
         properties.method_27299(data.clientTrackingRange());
         properties.method_27300(data.updateFrequency());
         data.sendVelocity();
      });
   }
}
