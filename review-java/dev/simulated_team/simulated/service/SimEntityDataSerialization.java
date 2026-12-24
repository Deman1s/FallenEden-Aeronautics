package dev.simulated_team.simulated.service;

import net.minecraft.class_2941;

public interface SimEntityDataSerialization {
   SimEntityDataSerialization INSTANCE = ServiceUtil.load(SimEntityDataSerialization.class);

   <A, T extends class_2941<A>> void registerDataSerializer(String var1, T var2);
}
