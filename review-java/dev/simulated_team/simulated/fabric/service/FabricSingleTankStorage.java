package dev.simulated_team.simulated.fabric.service;

import dev.simulated_team.simulated.multiloader.tanks.CFluidType;
import dev.simulated_team.simulated.multiloader.tanks.SingleTank;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.minecraft.class_9326;

public final class FabricSingleTankStorage implements Storage<FluidVariant> {
   private final SingleTank tank;
   private final StorageView<FluidVariant> view = new FabricSingleTankStorage.TankView();

   public FabricSingleTankStorage(SingleTank tank) {
      this.tank = tank;
   }

   private static FluidVariant variantOf(CFluidType type) {
      if (type != null && !type.isBlank()) {
         class_9326 components = type.data();
         return FluidVariant.of(type.fluid(), components);
      } else {
         return FluidVariant.blank();
      }
   }

   private static CFluidType typeOf(FluidVariant variant) {
      return variant.isBlank() ? CFluidType.BLANK : new CFluidType(variant.getFluid(), variant.getComponents());
   }

   public boolean supportsInsertion() {
      return true;
   }

   public boolean supportsExtraction() {
      return true;
   }

   public long insert(FluidVariant resource, long maxAmount, TransactionContext transaction) {
      CFluidType insertedType = typeOf(resource);
      long inserted = SingleTank.calculateInsert(this.tank, insertedType, maxAmount);
      if (inserted <= 0L) {
         return 0L;
      } else {
         this.applyWithRollback(() -> SingleTank.applyInsert(this.tank, insertedType, inserted), transaction);
         return inserted;
      }
   }

   public long extract(FluidVariant resource, long maxAmount, TransactionContext transaction) {
      CFluidType extractedType = typeOf(resource);
      long extracted = SingleTank.calculateExtract(this.tank, extractedType, maxAmount);
      if (extracted <= 0L) {
         return 0L;
      } else {
         this.applyWithRollback(() -> SingleTank.applyExtract(this.tank, extracted), transaction);
         return extracted;
      }
   }

   private void applyWithRollback(Runnable mutation, TransactionContext transaction) {
      CFluidType previousType = this.tank.type;
      long previousAmount = this.tank.amount;
      mutation.run();
      transaction.addCloseCallback((closedTransaction, result) -> {
         if (result.wasAborted()) {
            this.tank.type = previousType;
            this.tank.amount = previousAmount;
         }
      });
      transaction.addOuterCloseCallback(result -> {
         if (result.wasAborted()) {
            this.tank.type = previousType;
            this.tank.amount = previousAmount;
         }
      });
   }

   public Iterator<StorageView<FluidVariant>> iterator() {
      return List.of(this.view).iterator();
   }

   private final class TankView implements StorageView<FluidVariant> {
      public long extract(FluidVariant resource, long maxAmount, TransactionContext transaction) {
         return FabricSingleTankStorage.this.extract(resource, maxAmount, transaction);
      }

      public boolean isResourceBlank() {
         return FabricSingleTankStorage.this.tank.type.isBlank() || FabricSingleTankStorage.this.tank.amount <= 0L;
      }

      public FluidVariant getResource() {
         return FabricSingleTankStorage.variantOf(FabricSingleTankStorage.this.tank.type);
      }

      public long getAmount() {
         return FabricSingleTankStorage.this.tank.amount;
      }

      public long getCapacity() {
         return FabricSingleTankStorage.this.tank.capacity;
      }

      public StorageView<FluidVariant> getUnderlyingView() {
         return this;
      }

      @Override
      public String toString() {
         return "FabricSingleTankStorage["
            + FabricSingleTankStorage.this.tank.type
            + " x "
            + FabricSingleTankStorage.this.tank.amount
            + "/"
            + FabricSingleTankStorage.this.tank.capacity
            + "]";
      }
   }
}
