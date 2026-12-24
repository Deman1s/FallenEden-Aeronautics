package dev.simulated_team.simulated.content.blocks.auger_shaft.auger_groups;

import dev.ryanhcode.sable.util.LevelAccelerator;
import dev.simulated_team.simulated.content.blocks.auger_shaft.BlockHarvester;
import dev.simulated_team.simulated.content.blocks.auger_shaft.ItemReciever;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import org.apache.commons.lang3.mutable.MutableInt;

public record AugerDistributor(List<ItemReciever> receivers, List<BlockHarvester> harvesters, MutableInt index) {
   public AugerDistributor() {
      this(new ArrayList<>(), new ArrayList<>(), new MutableInt());
   }

   public class_1799 distributeItem(class_1799 stack, class_2338 fromPos) {
      if (this.receivers.isEmpty()) {
         return stack;
      } else if (this.checkAndCleanReceivers()) {
         return stack;
      } else {
         class_1799 modifiedStack = stack;
         int startIndex = this.index.getValue();

         do {
            ItemReciever nextReceiver = this.receivers.get(this.index.getValue());
            if (nextReceiver.isActive()) {
               modifiedStack = nextReceiver.onRecieveItem(stack, fromPos);
            }

            this.index.increment();
            this.index.setValue(this.index.getValue() % this.receivers.size());
         } while (startIndex != this.index.getValue() && modifiedStack.equals(stack));

         return modifiedStack;
      }
   }

   private boolean checkAndCleanReceivers() {
      if (this.receivers.removeIf(ItemReciever::removed)) {
         if (this.receivers.isEmpty()) {
            return true;
         }

         this.index.setValue(this.index.getValue() % this.receivers.size());
      }

      return false;
   }

   public void gatherAndAssociateHarvesters(class_2350[] surrounding, class_2338 startingPos, class_1937 level, LevelAccelerator accelerator) {
      Set<class_2338> visited = new HashSet<>();
      Queue<class_2338> frontier = new ArrayDeque<>(16);

      for (BlockHarvester harvester : this.harvesters) {
         harvester.simulated$setDistributor(null);
      }

      this.harvesters.clear();
      frontier.add(startingPos);

      while (!frontier.isEmpty()) {
         class_2338 pos = frontier.poll();
         if (!visited.contains(pos)) {
            visited.add(pos);
            if (level.method_8321(pos) instanceof BlockHarvester harvester) {
               this.harvesters.add(harvester);
               harvester.simulated$setDistributor(this);
            }

            for (class_2350 d : surrounding) {
               class_2338 newp = pos.method_10093(d);
               if (accelerator.method_8320(newp).method_31709()) {
                  frontier.add(newp);
               }
            }
         }
      }

      accelerator.clearCache();
      visited.clear();
      frontier.clear();
   }

   public void addReceiver(ItemReciever receiver) {
      this.receivers.add(receiver);
   }

   public void removeReceiver(ItemReciever receiver) {
      this.receivers.remove(receiver);
   }
}
