package dev.simulated_team.simulated.service;

import com.tterrag.registrate.builders.EntityBuilder;
import dev.simulated_team.simulated.index.SimEntityTypes;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2487;

public interface SimEntityService {
   SimEntityService INSTANCE = ServiceUtil.load(SimEntityService.class);

   class_2487 getCustomData(class_1297 var1);

   double getPlayerReach(class_1657 var1);

   boolean isFake(class_1657 var1);

   <T extends class_1297, P> EntityBuilder<T, P> loaderEntityTransform(EntityBuilder<T, P> var1, SimEntityTypes.EntityLoaderData var2);
}
