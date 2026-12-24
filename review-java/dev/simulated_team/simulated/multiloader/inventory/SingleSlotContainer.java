package dev.simulated_team.simulated.multiloader.inventory;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2487;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.NotNull;

public abstract class SingleSlotContainer implements AbstractContainer {
   public final ContainerSlot slot;
   public final int maxStackSize;

   public SingleSlotContainer(int maxStackSize) {
      this.maxStackSize = maxStackSize;
      this.slot = new ContainerSlot(0, class_1799.field_8037, class_1802.field_8162, this);
   }

   @Override
   public int insertGeneral(ItemInfoWrapper item, int amountToInsert, boolean simulate) {
      return this.commonInsert(item, this.slot, amountToInsert, simulate);
   }

   @Override
   public class_1799 insertSlot(class_1799 stack, int slot, boolean simulate) {
      int inserted = this.commonInsert(ItemInfoWrapper.generateFromStack(stack), this.slot, stack.method_7947(), simulate);
      if (inserted > 0) {
         class_1799 copied = stack.method_7972();
         copied.method_7934(inserted);
         return copied;
      } else {
         return stack;
      }
   }

   @Override
   public int extractGeneral(ItemInfoWrapper info, int amountToExtract, boolean simulate) {
      return this.commonExtract(info, this.slot, amountToExtract, simulate);
   }

   @Override
   public class_1799 extractSlot(int index, int amountToExtract, boolean simulate) {
      if (index != 0) {
         return class_1799.field_8037;
      } else {
         class_1799 newStack = this.slot.getStack().method_7972();
         long extracted = this.commonExtract(ItemInfoWrapper.generateFromStack(newStack), this.slot, amountToExtract, simulate);
         if (extracted > 0L) {
            newStack.method_7939((int)extracted);
            return newStack;
         } else {
            return class_1799.field_8037;
         }
      }
   }

   @Override
   public List<ContainerSlot> getInventoryAsList() {
      return List.of(this.slot);
   }

   @Override
   public Set<ContainerSlot> getPopulatedSlots() {
      return (Set<ContainerSlot>)(!this.slot.isEmpty() ? Set.of(this.slot) : new HashSet<>());
   }

   @Override
   public class_2487 write(class_7874 provider) {
      return this.slot.write(provider);
   }

   @Override
   public void read(class_7874 provider, class_2487 nbt) {
      this.slot.read(provider, nbt);
   }

   @Override
   public int method_5439() {
      return 1;
   }

   @Override
   public boolean canInsertItem(ItemInfoWrapper info, ContainerSlot slot) {
      return this.canInsertItem(info);
   }

   public abstract boolean canInsertItem(ItemInfoWrapper var1);

   @Override
   public boolean method_5442() {
      return this.slot.isEmpty();
   }

   @NotNull
   @Override
   public class_1799 method_5438(int slot) {
      return slot != 0 ? class_1799.field_8037 : this.slot.getStack();
   }

   @Override
   public void method_5447(int slot, @NotNull class_1799 stack) {
      if (slot == 0) {
         this.slot.setStack(stack);
      }
   }

   @Override
   public void onStackItemChange(ContainerSlot slot, class_1799 oldSlotStack, class_1799 newSlotStack) {
   }

   @Override
   public int method_5444() {
      return this.maxStackSize;
   }

   @Override
   public void method_5448() {
      this.slot.clear();
   }

   @Override
   public void method_5431() {
   }
}
