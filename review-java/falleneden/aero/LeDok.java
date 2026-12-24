package falleneden.aero;

import com.simibubi.create.api.equipment.potatoCannon.PotatoCannonProjectileType;
import com.simibubi.create.content.contraptions.MountedStorageManager;
import com.simibubi.create.foundation.transfer.capability.bridge.ItemHandlerStorage;
import com.tterrag.registrate.builders.FluidBuilder;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import falleneden.aero.mixins.ItemsAccess;
import java.util.Optional;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariantAttributeHandler;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2586;

public class LeDok {
   public static <T> NonNullSupplier<T> lazy(Supplier<T> var0) {
      return NonNullSupplier.lazy(var0::get);
   }

   public static FluidBuilder<?, ?> attributes(FluidBuilder<?, ?> var0, NonNullSupplier<FluidVariantAttributeHandler> var1) {
      var0.properties(var0x -> var0x.viscosity(7));
      return var0;
   }

   public static Optional<PotatoCannonProjectileType> ammo(class_1799 var0, class_2586 var1) {
      class_1937 var2 = var1.method_10997();
      return var2 == null
         ? Optional.empty()
         : PotatoCannonProjectileType.getTypeForItem(var2.method_30349(), var0.method_7909()).map(var0x -> (PotatoCannonProjectileType)var0x.comp_349());
   }

   public static Storage<ItemVariant> all(MountedStorageManager var0) {
      return wrap(var0, new ItemHandlerStorage(var0.getAllItems()));
   }

   public static Storage<ItemVariant> mounted(MountedStorageManager var0) {
      return wrap(var0, new ItemHandlerStorage(var0.getMountedItems()));
   }

   private static Storage<ItemVariant> wrap(MountedStorageManager var0, Storage<ItemVariant> var1) {
      return var0 instanceof Gate var2 ? var2.falleneden$guard(var1) : var1;
   }

   public static boolean hasItems(MountedStorageManager var0) {
      return var0.isInitialized() ? !var0.getAllItemStorages().isEmpty() : !((ItemsAccess)var0).falleneden$itemsBuilder().isEmpty();
   }
}
