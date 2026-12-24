package dev.simulated_team.simulated.fabric.service;

import com.simibubi.create.content.contraptions.MountedStorageManager;
import com.tterrag.registrate.util.nullness.NonNullConsumer;
import dev.simulated_team.simulated.multiloader.energy.SingleBattery;
import dev.simulated_team.simulated.multiloader.inventory.AbstractContainer;
import dev.simulated_team.simulated.multiloader.inventory.InventoryLoaderWrapper;
import dev.simulated_team.simulated.multiloader.tanks.SingleTank;
import dev.simulated_team.simulated.service.SimInventoryService;
import falleneden.aero.LeDok;
import java.util.function.BiFunction;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.item.InventoryStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.minecraft.class_1263;
import net.minecraft.class_2350;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import org.jetbrains.annotations.Nullable;

public class FabricSimInventoryService implements SimInventoryService {
   @Override
   public <T extends InventoryLoaderWrapper> T getInventory(@Nullable class_2586 be, @Nullable class_2350 dir) {
      if (be == null) {
         return null;
      } else {
         if (be.method_11002()) {
            Storage<ItemVariant> storage = (Storage<ItemVariant>)ItemStorage.SIDED.find(be.method_10997(), be.method_11016(), be.method_11010(), be, dir);
            if (storage != null) {
               return (T)(new FabricItemStorageWrapper(storage));
            }
         }

         return (T)(be instanceof class_1263 container ? new VanillaContainerWrapper(container) : null);
      }
   }

   @Override
   public <T extends InventoryLoaderWrapper> T getWrappedAllItemsFromContraption(MountedStorageManager manager) {
      return (T)(new FabricItemStorageWrapper(LeDok::all));
   }

   @Override
   public <T extends InventoryLoaderWrapper> T getWrappedMountedItemsFromContraption(MountedStorageManager manager) {
      return (T)(new FabricItemStorageWrapper(LeDok::mounted));
   }

   @Override
   public <T extends class_2586> NonNullConsumer<class_2591<T>> registerInventory(BiFunction<T, class_2350, AbstractContainer> getter) {
      return type -> ItemStorage.SIDED.registerForBlockEntity((be, direction) -> {
         AbstractContainer container = getter.apply((T)be, direction);
         return container == null ? null : InventoryStorage.of(container, direction);
      }, type);
   }

   @Override
   public <T extends class_2586> NonNullConsumer<class_2591<T>> registerTank(BiFunction<T, class_2350, SingleTank> getter) {
      return type -> FluidStorage.SIDED.registerForBlockEntity((be, direction) -> {
         SingleTank tank = getter.apply((T)be, direction);
         return tank == null ? null : new FabricSingleTankStorage(tank);
      }, type);
   }

   @Override
   public <T extends class_2586> NonNullConsumer<class_2591<T>> registerBattery(BiFunction<T, class_2350, SingleBattery> getter) {
      return type -> {};
   }
}
