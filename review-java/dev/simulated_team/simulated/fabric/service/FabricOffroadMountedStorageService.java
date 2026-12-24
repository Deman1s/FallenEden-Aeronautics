package dev.simulated_team.simulated.fabric.service;

import com.simibubi.create.content.contraptions.MountedStorageManager;
import dev.ryanhcode.offroad.content.blocks.borehead_bearing.BoreheadAttachedStorage;
import dev.ryanhcode.offroad.content.blocks.borehead_bearing.BoreheadBearingBlockEntity;
import dev.ryanhcode.offroad.service.OffroadMountedStorageService;
import falleneden.aero.CommitBridge;
import falleneden.aero.Gate;
import falleneden.aero.LeDok;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import org.jetbrains.annotations.NotNull;

public class FabricOffroadMountedStorageService implements OffroadMountedStorageService {
   @Override
   public <T extends MountedStorageManager & BoreheadAttachedStorage> T getSidedBoreheadContraptionMountedStorage() {
      return (T)(new FabricOffroadMountedStorageService.SidedBoreheadStorage());
   }

   public static class SidedBoreheadStorage extends MountedStorageManager implements BoreheadAttachedStorage, Gate {
      private WeakReference<BoreheadBearingBlockEntity> attachedBoreheadBearing = new WeakReference<>(null);
      private boolean insertAllowed;

      @Override
      public Storage falleneden$guard(Storage var1) {
         return new FabricOffroadMountedStorageService.SidedBoreheadStorage.BoreheadItemStorage(var1);
      }

      @Override
      public void attachBlockEntity(BoreheadBearingBlockEntity be) {
         this.attachedBoreheadBearing = new WeakReference<>(be);
      }

      @Override
      public void setInsertAllowed(boolean insertionAllowed) {
         this.insertAllowed = insertionAllowed;
      }

      @Override
      public void invokeUnstall() {
         BoreheadBearingBlockEntity be = this.attachedBoreheadBearing.get();
         if (be != null) {
            be.startUnstalling();
         }
      }

      @Override
      public boolean hasItems() {
         return LeDok.hasItems(this);
      }

      private boolean isInsertAllowed() {
         return this.insertAllowed;
      }

      private boolean hasAttachedBorehead() {
         return this.attachedBoreheadBearing.get() != null;
      }

      private final class BoreheadItemStorage implements Storage<ItemVariant> {
         private final Storage<ItemVariant> delegate;

         private BoreheadItemStorage(Storage<ItemVariant> delegate) {
            this.delegate = delegate;
         }

         public boolean supportsInsertion() {
            return SidedBoreheadStorage.this.isInsertAllowed() && this.delegate.supportsInsertion();
         }

         public boolean supportsExtraction() {
            return SidedBoreheadStorage.this.hasAttachedBorehead() && this.delegate.supportsExtraction();
         }

         public long insert(ItemVariant resource, long maxAmount, TransactionContext transaction) {
            return !SidedBoreheadStorage.this.isInsertAllowed() ? 0L : this.delegate.insert(resource, maxAmount, transaction);
         }

         public long extract(ItemVariant resource, long maxAmount, TransactionContext transaction) {
            if (!SidedBoreheadStorage.this.hasAttachedBorehead()) {
               return 0L;
            } else {
               long extracted = this.delegate.extract(resource, maxAmount, transaction);
               if (extracted > 0L) {
                  CommitBridge.onSuccess(transaction, () -> SidedBoreheadStorage.this.invokeUnstall());
               }

               return extracted;
            }
         }

         @NotNull
         public Iterator<StorageView<ItemVariant>> iterator() {
            final Iterator<StorageView<ItemVariant>> iterator = this.delegate.iterator();
            return new Iterator<StorageView<ItemVariant>>() {
               @Override
               public boolean hasNext() {
                  return iterator.hasNext();
               }

               public StorageView<ItemVariant> next() {
                  return SidedBoreheadStorage.this.new BoreheadItemView(iterator.next());
               }
            };
         }
      }

      private final class BoreheadItemView implements StorageView<ItemVariant> {
         private final StorageView<ItemVariant> delegate;

         private BoreheadItemView(StorageView<ItemVariant> delegate) {
            this.delegate = delegate;
         }

         public long extract(ItemVariant resource, long maxAmount, TransactionContext transaction) {
            if (!SidedBoreheadStorage.this.hasAttachedBorehead()) {
               return 0L;
            } else {
               long extracted = this.delegate.extract(resource, maxAmount, transaction);
               if (extracted > 0L) {
                  CommitBridge.onSuccess(transaction, () -> SidedBoreheadStorage.this.invokeUnstall());
               }

               return extracted;
            }
         }

         public boolean isResourceBlank() {
            return this.delegate.isResourceBlank();
         }

         public ItemVariant getResource() {
            return (ItemVariant)this.delegate.getResource();
         }

         public long getAmount() {
            return this.delegate.getAmount();
         }

         public long getCapacity() {
            return this.delegate.getCapacity();
         }

         public StorageView<ItemVariant> getUnderlyingView() {
            return this.delegate.getUnderlyingView();
         }
      }
   }
}
