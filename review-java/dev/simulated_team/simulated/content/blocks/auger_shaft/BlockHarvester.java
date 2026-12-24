package dev.simulated_team.simulated.content.blocks.auger_shaft;

import dev.simulated_team.simulated.content.blocks.auger_shaft.auger_groups.AugerDistributor;
import net.minecraft.class_1799;
import net.minecraft.class_2338;

public interface BlockHarvester {
   AugerDistributor simulated$getAssociatedDistributor();

   void simulated$setDistributor(AugerDistributor var1);

   default class_1799 depositItemStack(class_2338 fromPos, class_1799 stack) {
      if (stack.method_7960()) {
         return stack;
      } else {
         AugerDistributor group = this.simulated$getAssociatedDistributor();
         return group != null ? group.distributeItem(stack, fromPos) : stack;
      }
   }
}
