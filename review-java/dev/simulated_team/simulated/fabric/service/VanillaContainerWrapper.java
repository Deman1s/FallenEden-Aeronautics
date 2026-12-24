package dev.simulated_team.simulated.fabric.service;

import dev.simulated_team.simulated.multiloader.inventory.ContainerSlot;
import dev.simulated_team.simulated.multiloader.inventory.InventoryLoaderWrapper;
import dev.simulated_team.simulated.multiloader.inventory.ItemInfoWrapper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1263;
import net.minecraft.class_1799;

public class VanillaContainerWrapper extends InventoryLoaderWrapper {
   private final class_1263 container;

   public VanillaContainerWrapper(class_1263 container) {
      this.container = container;
   }

   @Override
   public int method_5439() {
      return this.container.method_5439();
   }

   @Override
   public int method_5444() {
      return this.container.method_5444();
   }

   @Override
   public boolean method_5442() {
      return this.container.method_5442();
   }

   @Override
   public class_1799 method_5438(int slot) {
      return this.container.method_5438(slot);
   }

   @Override
   public void method_5447(int slot, class_1799 stack) {
      this.container.method_5447(slot, stack);
   }

   @Override
   public int insertGeneral(ItemInfoWrapper info, int amount, boolean simulate) {
      class_1799 toInsert = ItemInfoWrapper.generateFromInfo(info);
      int remaining = amount;

      for (int i = 0; i < this.method_5439() && remaining > 0; i++) {
         class_1799 existing = this.method_5438(i);
         if (existing.method_7960()) {
            int moved = Math.min(remaining, Math.min(this.method_5444(), toInsert.method_7914()));
            if (!simulate) {
               class_1799 copy = toInsert.method_7972();
               copy.method_7939(moved);
               this.method_5447(i, copy);
            }

            remaining -= moved;
         } else if (class_1799.method_31577(existing, toInsert)) {
            int moved = Math.min(remaining, Math.min(this.method_5444(), existing.method_7914()) - existing.method_7947());
            if (moved > 0 && !simulate) {
               existing.method_7933(moved);
               this.method_5431();
            }

            remaining -= Math.max(0, moved);
         }
      }

      return amount - remaining;
   }

   @Override
   public class_1799 insertSlot(class_1799 stack, int slot, boolean simulate) {
      if (slot >= 0 && slot < this.method_5439() && !stack.method_7960()) {
         class_1799 existing = this.method_5438(slot);
         int limit = Math.min(this.method_5444(), stack.method_7914());
         if (!existing.method_7960() && !class_1799.method_31577(existing, stack)) {
            return stack;
         } else {
            int space = limit - existing.method_7947();
            int moved = Math.min(space, stack.method_7947());
            if (moved <= 0) {
               return stack;
            } else {
               class_1799 remaining = stack.method_7972();
               remaining.method_7934(moved);
               if (!simulate) {
                  if (existing.method_7960()) {
                     class_1799 copy = stack.method_7972();
                     copy.method_7939(moved);
                     this.method_5447(slot, copy);
                  } else {
                     existing.method_7933(moved);
                     this.method_5431();
                  }
               }

               return remaining;
            }
         }
      } else {
         return stack;
      }
   }

   @Override
   public int extractGeneral(ItemInfoWrapper info, int amount, boolean simulate) {
      class_1799 wanted = ItemInfoWrapper.generateFromInfo(info);
      int remaining = amount;

      for (int i = 0; i < this.method_5439() && remaining > 0; i++) {
         class_1799 existing = this.method_5438(i);
         if (!existing.method_7960() && class_1799.method_31577(existing, wanted)) {
            int moved = Math.min(remaining, existing.method_7947());
            if (!simulate) {
               existing.method_7934(moved);
               if (existing.method_7960()) {
                  this.method_5447(i, class_1799.field_8037);
               } else {
                  this.method_5431();
               }
            }

            remaining -= moved;
         }
      }

      return amount - remaining;
   }

   @Override
   public class_1799 extractSlot(int slot, int amount, boolean simulate) {
      if (slot >= 0 && slot < this.method_5439()) {
         class_1799 existing = this.method_5438(slot);
         if (existing.method_7960()) {
            return class_1799.field_8037;
         } else {
            class_1799 extracted = existing.method_7972();
            extracted.method_7939(Math.min(amount, existing.method_7947()));
            if (!simulate) {
               existing.method_7934(extracted.method_7947());
               if (existing.method_7960()) {
                  this.method_5447(slot, class_1799.field_8037);
               } else {
                  this.method_5431();
               }
            }

            return extracted;
         }
      } else {
         return class_1799.field_8037;
      }
   }

   @Override
   public class_1799 extractAny(int amount, boolean simulate, boolean emptyOnly) {
      for (int i = 0; i < this.method_5439(); i++) {
         class_1799 stack = this.method_5438(i);
         if (!stack.method_7960()) {
            return this.extractSlot(i, amount, simulate);
         }
      }

      return class_1799.field_8037;
   }

   @Override
   public void method_5448() {
      this.container.method_5448();
   }

   @Override
   public void method_5431() {
      this.container.method_5431();
   }

   @Override
   public List<ContainerSlot> getInventoryAsList() {
      List<ContainerSlot> slots = new ArrayList<>(this.method_5439());

      for (int i = 0; i < this.method_5439(); i++) {
         slots.add(ContainerSlot.of(i, this.method_5438(i), this));
      }

      return slots;
   }

   @Override
   public Set<ContainerSlot> getPopulatedSlots() {
      Set<ContainerSlot> slots = new HashSet<>();

      for (int i = 0; i < this.method_5439(); i++) {
         if (!this.method_5438(i).method_7960()) {
            slots.add(ContainerSlot.of(i, this.method_5438(i), this));
         }
      }

      return slots;
   }
}
