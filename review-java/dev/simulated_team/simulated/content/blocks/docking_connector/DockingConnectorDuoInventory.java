package dev.simulated_team.simulated.content.blocks.docking_connector;

import dev.simulated_team.simulated.multiloader.inventory.AbstractContainer;
import dev.simulated_team.simulated.multiloader.inventory.ContainerSlot;
import dev.simulated_team.simulated.multiloader.inventory.ItemInfoWrapper;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1799;
import net.minecraft.class_2487;
import net.minecraft.class_7225.class_7874;
import org.apache.commons.lang3.NotImplementedException;
import org.jetbrains.annotations.NotNull;

public class DockingConnectorDuoInventory implements AbstractContainer {
   private final DockingConnectorSoloInventory ourInventory;
   private final DockingConnectorSoloInventory theirInventory;

   public DockingConnectorDuoInventory(DockingConnectorBlockEntity ourConnector, DockingConnectorBlockEntity theirConnector) {
      this.ourInventory = ourConnector.inventory;
      this.theirInventory = theirConnector.inventory;
   }

   @Override
   public int insertGeneral(ItemInfoWrapper info, int amountToInsert, boolean simulate) {
      return this.theirInventory.insertGeneral(info, amountToInsert, simulate);
   }

   @Override
   public class_1799 insertSlot(class_1799 stack, int slot, boolean simulate) {
      return slot == 0 ? this.theirInventory.insertSlot(stack, 0, simulate) : stack;
   }

   @Override
   public int extractGeneral(ItemInfoWrapper info, int amountToExtract, boolean simulate) {
      return this.ourInventory.extractGeneral(info, amountToExtract, simulate);
   }

   @Override
   public class_1799 extractSlot(int index, int amountToExtract, boolean simulate) {
      return index == 1 ? this.ourInventory.extractSlot(0, amountToExtract, simulate) : class_1799.field_8037;
   }

   @Override
   public int method_5439() {
      return 2;
   }

   @Override
   public int method_5444() {
      return 64;
   }

   @NotNull
   @Override
   public class_1799 method_5438(int slot) {
      return switch (slot) {
         case 0 -> this.theirInventory.method_5438(0);
         case 1 -> this.ourInventory.method_5438(0);
         default -> class_1799.field_8037;
      };
   }

   @Override
   public void method_5447(int slot, @NotNull class_1799 stack) {
      switch (slot) {
         case 0:
            this.theirInventory.method_5447(0, stack);
            break;
         case 1:
            this.ourInventory.method_5447(0, stack);
      }
   }

   @Override
   public void method_5448() {
   }

   @Override
   public void method_5431() {
      this.ourInventory.method_5431();
      this.theirInventory.method_5431();
   }

   @Override
   public class_2487 write(class_7874 provider) {
      throw new NotImplementedException();
   }

   @Override
   public void read(class_7874 provider, class_2487 nbt) {
      throw new NotImplementedException();
   }

   @Override
   public boolean method_5442() {
      return this.ourInventory.method_5442() && this.theirInventory.method_5442();
   }

   @Override
   public List<ContainerSlot> getInventoryAsList() {
      return List.of(this.ourInventory.slot, this.theirInventory.slot);
   }

   @Override
   public Set<ContainerSlot> getPopulatedSlots() {
      return this.theirInventory.method_5442() ? Set.of() : Set.of(this.ourInventory.slot);
   }
}
