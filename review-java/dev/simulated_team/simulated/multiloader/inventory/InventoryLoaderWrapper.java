package dev.simulated_team.simulated.multiloader.inventory;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.class_1799;
import net.minecraft.class_2487;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.NotNull;

public abstract class InventoryLoaderWrapper implements AbstractContainer {
   public Consumer<Boolean> callback;

   public abstract class_1799 extractAny(int var1, boolean var2, boolean var3);

   @Override
   public void method_5447(int slot, @NotNull class_1799 stack) {
   }

   @Override
   public void method_5448() {
   }

   @Override
   public void method_5431() {
   }

   @Override
   public class_2487 write(class_7874 provider) {
      return new class_2487();
   }

   @Override
   public void read(class_7874 provider, class_2487 nbt) {
   }

   @Override
   public boolean method_5442() {
      return false;
   }

   @Override
   public List<ContainerSlot> getInventoryAsList() {
      return new ArrayList<>();
   }

   @Override
   public Set<ContainerSlot> getPopulatedSlots() {
      return new HashSet<>();
   }

   public void inventoryModificationCallback(Consumer<Boolean> callback) {
      this.callback = callback;
   }
}
