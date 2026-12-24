package dev.simulated_team.simulated.multiloader.inventory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiFunction;
import net.minecraft.class_1264;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_3532;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class MultiSlotContainer implements AbstractContainer {
   private final List<ContainerSlot> inventory;
   private final Set<ContainerSlot> populatedSlots;
   private final Map<class_1792, Set<ContainerSlot>> filteredSlots;
   public int maxStackSize;
   public int storedItemCount;

   public MultiSlotContainer(int size) {
      this(size, 64);
   }

   public MultiSlotContainer(int size, int maxStackSize) {
      this.maxStackSize = maxStackSize;
      this.inventory = new ArrayList<>(size);
      this.populatedSlots = new HashSet<>();
      this.filteredSlots = new HashMap<>();

      for (int i = 0; i < size; i++) {
         this.inventory.add(i, ContainerSlot.of(i, class_1799.field_8037, this));
      }

      this.maxStackSize = maxStackSize;
   }

   @Override
   public int insertGeneral(ItemInfoWrapper info, int amountToInsert, boolean simulate) {
      int inserted = 0;

      for (ContainerSlot slot : this.getInsertableSlotsFor(info.type(), true)) {
         inserted += this.commonInsert(info, slot, amountToInsert - inserted, simulate);
         if (inserted >= amountToInsert) {
            break;
         }
      }

      return inserted;
   }

   @Override
   public class_1799 insertSlot(class_1799 stack, int slot, boolean simulate) {
      int amountInserted = this.commonInsert(ItemInfoWrapper.generateFromStack(stack), this.inventory.get(slot), stack.method_7947(), simulate);
      if (amountInserted > 0) {
         class_1799 copyIncoming = stack.method_7972();
         copyIncoming.method_7934(amountInserted);
         return copyIncoming;
      } else {
         return stack;
      }
   }

   @Override
   public int extractGeneral(ItemInfoWrapper info, int amountToExtract, boolean simulate) {
      Set<ContainerSlot> populatedSlots = this.getFilteredSlots(info.type());
      if (populatedSlots.isEmpty()) {
         return 0;
      } else {
         int extracted = 0;

         for (ContainerSlot slot : populatedSlots) {
            extracted += this.commonExtract(info, slot, amountToExtract - extracted, simulate);
            if (extracted >= amountToExtract) {
               break;
            }
         }

         return extracted;
      }
   }

   @Override
   public class_1799 extractSlot(int index, int amountToExtract, boolean simulate) {
      ContainerSlot slot = this.getSlot(index);
      if (slot.isEmpty()) {
         return class_1799.field_8037;
      } else {
         class_1799 toExtract = slot.getStack().method_7972();
         long extracted = this.commonExtract(ItemInfoWrapper.generateFromStack(toExtract), slot, amountToExtract, simulate);
         if (extracted > 0L) {
            toExtract.method_7939((int)extracted);
            return toExtract;
         } else {
            return class_1799.field_8037;
         }
      }
   }

   public Set<class_1799> extractAny(int amountToExtract, boolean simulated) {
      HashSet<class_1799> extracted = new HashSet<>();

      for (ContainerSlot slot : this.populatedSlots) {
         if (amountToExtract <= 0) {
            break;
         }

         int amountExtracted = slot.extractStack(null, amountToExtract, simulated);
         if (amountExtracted > 0) {
            amountToExtract -= amountExtracted;
            extracted.add(new class_1799(slot.getType(), amountExtracted));
         }
      }

      return extracted;
   }

   public class_1799 extractSingle(boolean entireStack, boolean simulated) {
      Optional<ContainerSlot> first = this.populatedSlots.stream().findFirst();
      if (first.isPresent()) {
         ContainerSlot slot = first.get();
         class_1792 beforeType = slot.getType();
         long extracted = slot.extractStack(null, entireStack ? slot.getStack().method_7947() : 1, simulated);
         if (extracted > 0L) {
            return new class_1799(beforeType, (int)extracted);
         }
      }

      return class_1799.field_8037;
   }

   public void shiftSlots(int shiftBy, BiFunction<ContainerSlot, Integer, Boolean> onEnd) {
      if (shiftBy != 0) {
         List<MultiSlotContainer.SlotAndItemHolder> holders = new ArrayList<>();
         int direction = class_3532.method_17822(shiftBy);

         for (ContainerSlot slot : this.inventory) {
            if (!slot.isEmpty()) {
               int newIndex = slot.getIndex() + shiftBy;
               if (newIndex > this.method_5439() - 1 || newIndex < 0) {
                  if (onEnd.apply(slot, direction)) {
                     continue;
                  }

                  newIndex = direction == 1 ? this.method_5439() - 1 : 0;
               }

               holders.add(new MultiSlotContainer.SlotAndItemHolder(slot.getIndex(), newIndex, slot.getStack()));
            }
         }

         if (!holders.isEmpty() && holders.size() != this.method_5439()) {
            this.processHolders(holders, direction);
         }
      }
   }

   private void processHolders(List<MultiSlotContainer.SlotAndItemHolder> holders, int direction) {
      if (direction == 1) {
         for (int i = holders.size() - 1; i >= 0; i--) {
            this.shiftSlot(holders.get(i));
         }
      } else {
         for (MultiSlotContainer.SlotAndItemHolder holder : holders) {
            this.shiftSlot(holder);
         }
      }
   }

   private void shiftSlot(MultiSlotContainer.SlotAndItemHolder holder) {
      ContainerSlot next = this.getSlot(holder.nextIndex());
      if (next.isEmpty()) {
         next.setStack(holder.stack());
         this.getSlot(holder.currentIndex()).setStack(class_1799.field_8037);
      }
   }

   public static void setOtherAndEmptyCurrent(ContainerSlot current, ContainerSlot other) {
      other.setStack(current.getStack());
      current.setStack(class_1799.field_8037);
   }

   @NotNull
   public Set<ContainerSlot> getFilteredSlots(@Nullable class_1792 type) {
      if (type == null) {
         return this.populatedSlots;
      } else {
         return this.filteredSlots.containsKey(type) ? new HashSet<>(this.filteredSlots.get(type)) : new HashSet<>();
      }
   }

   public Set<ContainerSlot> getInsertableSlotsFor(class_1792 type, boolean shouldIncludeEmpty) {
      Set<ContainerSlot> filteredSlots = this.getFilteredSlots(type);
      if (shouldIncludeEmpty) {
         filteredSlots.addAll(this.getFilteredSlots(class_1802.field_8162));
      }

      return filteredSlots;
   }

   @Override
   public int method_5439() {
      return this.inventory.size();
   }

   @Override
   public boolean method_5442() {
      return this.populatedSlots.isEmpty();
   }

   @NotNull
   @Override
   public class_1799 method_5438(int slot) {
      return this.inventory.get(slot).getStack();
   }

   public ContainerSlot getSlot(int slot) {
      return this.inventory.get(slot);
   }

   @Override
   public void method_5447(int slot, @NotNull class_1799 stack) {
      this.inventory.get(slot).setStack(stack);
   }

   public void clearAndDropContents(class_1937 level, class_2338 dropPos) {
      for (ContainerSlot slot : this.populatedSlots) {
         class_1264.method_5449(level, dropPos.method_10263(), dropPos.method_10264(), dropPos.method_10260(), slot.getStack());
      }

      this.method_5448();
   }

   @Override
   public void onStackItemChange(ContainerSlot slot, class_1799 oldSlotStack, class_1799 newSlotStack) {
      int oldcount = oldSlotStack.method_7947();
      int newCount = newSlotStack.method_7947();
      this.storedItemCount += newCount - oldcount;
      if (!class_1799.method_7984(oldSlotStack, newSlotStack)) {
         class_1792 newItem = newSlotStack.method_7909();
         class_1792 oldItem = oldSlotStack.method_7909();
         this.filteredSlots.computeIfAbsent(newItem, $ -> new HashSet<>()).add(slot);
         if (this.filteredSlots.containsKey(oldItem)) {
            Set<ContainerSlot> oldFilteredSlot = this.filteredSlots.get(oldItem);
            oldFilteredSlot.remove(slot);
            if (oldFilteredSlot.isEmpty()) {
               this.filteredSlots.remove(oldItem);
            }
         }

         if (newSlotStack.method_7960()) {
            this.populatedSlots.remove(slot);
         } else if (oldSlotStack.method_7960() != newSlotStack.method_7960()) {
            this.populatedSlots.add(slot);
         }
      }
   }

   @Override
   public class_2487 write(class_7874 provider) {
      class_2487 invCompound = new class_2487();
      invCompound.method_10569("Stored Count", this.storedItemCount);
      class_2499 inv = new class_2499();

      for (ContainerSlot slot : this.inventory) {
         inv.add(slot.write(provider));
      }

      invCompound.method_10566("Items", inv);
      return invCompound;
   }

   @Override
   public void populateFields(ContainerSlot slot) {
      this.filteredSlots.computeIfAbsent(slot.getType(), $ -> new HashSet<>()).add(slot);
      if (!slot.getStack().method_7960()) {
         this.populatedSlots.add(slot);
      }
   }

   @Override
   public int method_5444() {
      return this.maxStackSize;
   }

   @Override
   public List<ContainerSlot> getInventoryAsList() {
      return this.inventory;
   }

   @Override
   public Set<ContainerSlot> getPopulatedSlots() {
      return this.populatedSlots;
   }

   public float getFillLevel() {
      return (float)(this.method_5439() * this.method_5444()) / this.storedItemCount;
   }

   public boolean isFull() {
      return this.getFillLevel() == 1.0F;
   }

   public ContainerSlot getFirst() {
      return this.getSlot(0);
   }

   public ContainerSlot getLast() {
      return this.getSlot(this.method_5439() - 1);
   }

   private void fe$reset() {
      this.populatedSlots.clear();
      this.filteredSlots.clear();
      this.storedItemCount = 0;

      for (int var1 = 0; var1 < this.inventory.size(); var1++) {
         this.inventory.set(var1, ContainerSlot.of(var1, class_1799.field_8037, this));
      }
   }

   @Override
   public void method_5448() {
      this.fe$reset();
      this.method_5431();
   }

   @Override
   public void read(class_7874 var1, class_2487 var2) {
      this.fe$reset();
      class_2499 var3 = var2.method_10554("Items", 10);

      for (int var4 = 0; var4 < var3.size(); var4++) {
         class_2487 var5 = (class_2487)var3.get(var4);
         if (var5.method_10545("index")) {
            int var6 = var5.method_10550("index");
            if (var6 >= 0 && var6 < this.inventory.size()) {
               this.inventory.get(var6).read(var1, var5);
            }
         }
      }

      this.filteredSlots.clear();
      this.populatedSlots.clear();

      for (ContainerSlot var8 : this.inventory) {
         this.populateFields(var8);
         this.storedItemCount = this.storedItemCount + var8.getStack().method_7947();
      }
   }

   public record SlotAndItemHolder(int currentIndex, int nextIndex, class_1799 stack) {
   }
}
