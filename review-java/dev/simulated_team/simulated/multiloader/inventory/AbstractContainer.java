package dev.simulated_team.simulated.multiloader.inventory;

import java.util.List;
import java.util.Set;
import net.minecraft.class_1263;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import org.jetbrains.annotations.NotNull;

public interface AbstractContainer extends NBTSerializable, class_1263 {
   default int commonInsert(ItemInfoWrapper info, ContainerSlot slot, int insertAmount, boolean simulate) {
      return slot.insertStack(info, insertAmount, simulate);
   }

   default int commonExtract(ItemInfoWrapper info, ContainerSlot slot, int extractAmount, boolean simulate) {
      return slot.extractStack(info, extractAmount, simulate);
   }

   int insertGeneral(ItemInfoWrapper var1, int var2, boolean var3);

   class_1799 insertSlot(class_1799 var1, int var2, boolean var3);

   int extractGeneral(ItemInfoWrapper var1, int var2, boolean var3);

   class_1799 extractSlot(int var1, int var2, boolean var3);

   default boolean canInsertItem(ItemInfoWrapper info, ContainerSlot slot) {
      return true;
   }

   default boolean canExtractFromSlot(ContainerSlot slot) {
      return true;
   }

   default void populateFields(ContainerSlot containerSlot) {
   }

   default void onStackItemChange(ContainerSlot slot, class_1799 oldSlotStack, class_1799 newSlotStack) {
   }

   @NotNull
   default class_1799 method_5434(int slot, int amount) {
      class_1799 item = this.method_5438(slot);
      return item.method_7971(amount);
   }

   @NotNull
   default class_1799 method_5441(int slot) {
      class_1799 item = this.method_5438(slot);
      this.method_5447(slot, class_1799.field_8037);
      return item;
   }

   default boolean method_5443(@NotNull class_1657 player) {
      return true;
   }

   int method_5439();

   int method_5444();

   boolean method_5442();

   @NotNull
   class_1799 method_5438(int var1);

   void method_5447(int var1, @NotNull class_1799 var2);

   List<ContainerSlot> getInventoryAsList();

   Set<ContainerSlot> getPopulatedSlots();

   void method_5448();

   void method_5431();
}
