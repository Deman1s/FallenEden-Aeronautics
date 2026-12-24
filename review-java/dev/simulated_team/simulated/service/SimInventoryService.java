package dev.simulated_team.simulated.service;

import com.simibubi.create.content.contraptions.MountedStorageManager;
import com.tterrag.registrate.util.nullness.NonNullConsumer;
import dev.simulated_team.simulated.multiloader.energy.SingleBattery;
import dev.simulated_team.simulated.multiloader.inventory.AbstractContainer;
import dev.simulated_team.simulated.multiloader.inventory.InventoryLoaderWrapper;
import dev.simulated_team.simulated.multiloader.tanks.SingleTank;
import java.util.function.BiFunction;
import net.minecraft.class_2350;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import org.jetbrains.annotations.Nullable;

public interface SimInventoryService {
   SimInventoryService INSTANCE = ServiceUtil.load(SimInventoryService.class);

   <T extends InventoryLoaderWrapper> T getInventory(@Nullable class_2586 var1, @Nullable class_2350 var2);

   <T extends InventoryLoaderWrapper> T getWrappedAllItemsFromContraption(MountedStorageManager var1);

   <T extends InventoryLoaderWrapper> T getWrappedMountedItemsFromContraption(MountedStorageManager var1);

   <T extends class_2586> NonNullConsumer<class_2591<T>> registerInventory(BiFunction<T, class_2350, AbstractContainer> var1);

   <T extends class_2586> NonNullConsumer<class_2591<T>> registerTank(BiFunction<T, class_2350, SingleTank> var1);

   <T extends class_2586> NonNullConsumer<class_2591<T>> registerBattery(BiFunction<T, class_2350, SingleBattery> var1);
}
