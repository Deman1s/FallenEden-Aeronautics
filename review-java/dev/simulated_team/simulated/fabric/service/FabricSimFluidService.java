package dev.simulated_team.simulated.fabric.service;

import dev.simulated_team.simulated.service.SimFluidService;
import net.fabricmc.fabric.api.transfer.v1.context.ContainerItemContext;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.minecraft.class_1799;
import net.minecraft.class_3611;
import net.minecraft.class_3612;

public class FabricSimFluidService implements SimFluidService {
   @Override
   public long mbToLoaderUnits(long mb) {
      return mb * 81L;
   }

   @Override
   public class_3611 getFluidInItem(class_1799 stack) {
      if (stack.method_7960()) {
         return null;
      } else {
         ContainerItemContext context = ContainerItemContext.withConstant(stack);
         Storage<FluidVariant> storage = (Storage<FluidVariant>)FluidStorage.ITEM.find(stack, context);
         if (storage == null) {
            return null;
         } else {
            for (StorageView<FluidVariant> view : storage.nonEmptyViews()) {
               FluidVariant variant = (FluidVariant)view.getResource();
               if (!variant.isBlank() && !variant.getFluid().method_15780(class_3612.field_15906)) {
                  return variant.getFluid();
               }
            }

            return null;
         }
      }
   }
}
