package dev.simulated_team.simulated.content.blocks.redstone_magnet;

import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2586;

@FunctionalInterface
public interface MagnetConsumer<T extends class_2586 & SimMagnet> {
   MagnetPair<T> apply(class_1937 var1, class_2338 var2, class_2338 var3);
}
