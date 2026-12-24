package dev.simulated_team.simulated.fabric.service;

import dev.simulated_team.simulated.multiloader.inventory.ContainerSlot;
import dev.simulated_team.simulated.multiloader.inventory.InventoryLoaderWrapper;
import dev.simulated_team.simulated.multiloader.inventory.ItemInfoWrapper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.SlottedStorage;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleSlotStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.minecraft.class_1799;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FabricItemStorageWrapper extends InventoryLoaderWrapper {
   private final Supplier<Storage<ItemVariant>> storageSupplier;

   public FabricItemStorageWrapper(Storage<ItemVariant> storage) {
      this((Supplier<Storage<ItemVariant>>)(() -> storage));
   }

   public FabricItemStorageWrapper(Supplier<Storage<ItemVariant>> storageSupplier) {
      this.storageSupplier = Objects.requireNonNull(storageSupplier, "storageSupplier");
   }

   private Storage<ItemVariant> storage() {
      Storage<ItemVariant> storage = this.storageSupplier.get();
      return storage == null ? Storage.empty() : storage;
   }

   private static Transaction openTransaction() {
      TransactionContext current = Transaction.getCurrentUnsafe();
      return current == null ? Transaction.openOuter() : current.openNested();
   }

   @Nullable
   private StorageView<ItemVariant> viewAt(int slot) {
      if (slot < 0) {
         return null;
      } else {
         Storage<ItemVariant> storage = this.storage();
         if (storage instanceof SlottedStorage<?> slottedStorage) {
            return slot >= slottedStorage.getSlotCount() ? null : slottedStorage.getSlot(slot);
         } else {
            int index = 0;

            for (StorageView<ItemVariant> view : storage) {
               if (index++ == slot) {
                  return view;
               }
            }

            return null;
         }
      }
   }

   @Override
   public int method_5439() {
      Storage<ItemVariant> storage = this.storage();
      if (storage instanceof SlottedStorage<?> slottedStorage) {
         return slottedStorage.getSlotCount();
      } else {
         int size = 0;

         for (StorageView<ItemVariant> ignored : storage) {
            size++;
         }

         return size;
      }
   }

   @Override
   public int method_5444() {
      return class_1799.field_8037.method_7914();
   }

   @Override
   public boolean method_5442() {
      return !this.storage().nonEmptyIterator().hasNext();
   }

   @NotNull
   @Override
   public class_1799 method_5438(int slot) {
      StorageView<ItemVariant> view = this.viewAt(slot);
      return view != null && !view.isResourceBlank() && view.getAmount() > 0L
         ? ((ItemVariant)view.getResource()).toStack((int)Math.min(view.getAmount(), 2147483647L))
         : class_1799.field_8037;
   }

   @Override
   public void method_5447(int slot, @NotNull class_1799 stack) {
      if (this.storage() instanceof SlottedStorage<?> slottedStorage && slot >= 0 && slot < slottedStorage.getSlotCount()) {
         SingleSlotStorage<ItemVariant> target = slottedStorage.getSlot(slot);
         Transaction transaction = openTransaction();

         try {
            ItemVariant current = (ItemVariant)target.getResource();
            if (!current.isBlank() && target.getAmount() > 0L) {
               target.extract(current, target.getAmount(), transaction);
            }

            long inserted = stack.method_7960() ? 0L : target.insert(ItemVariant.of(stack), stack.method_7947(), transaction);
            if (stack.method_7960() || inserted == stack.method_7947()) {
               transaction.commit();
            }
         } catch (Throwable var10) {
            if (transaction != null) {
               try {
                  transaction.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         if (transaction != null) {
            transaction.close();
         }

         this.method_5431();
      }
   }

   @Override
   public int insertGeneral(ItemInfoWrapper info, int amount, boolean simulate) {
      if (amount <= 0) {
         return 0;
      } else {
         ItemVariant variant = ItemVariant.of(ItemInfoWrapper.generateFromInfo(info));
         Transaction transaction = openTransaction();

         long inserted;
         try {
            inserted = this.storage().insert(variant, amount, transaction);
            if (!simulate && inserted > 0L) {
               transaction.commit();
            }
         } catch (Throwable var11) {
            if (transaction != null) {
               try {
                  transaction.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (transaction != null) {
            transaction.close();
         }

         int result = (int)Math.min(inserted, 2147483647L);
         if (this.callback != null && result > 0 && !simulate) {
            this.callback.accept(false);
         }

         return result;
      }
   }

   @Override
   public class_1799 insertSlot(class_1799 stack, int slot, boolean simulate) {
      if (stack.method_7960()) {
         return stack;
      } else if (this.storage() instanceof SlottedStorage<?> slottedStorage && slot >= 0 && slot < slottedStorage.getSlotCount()) {
         SingleSlotStorage<ItemVariant> target = slottedStorage.getSlot(slot);
         Transaction transaction = openTransaction();

         long inserted;
         try {
            inserted = target.insert(ItemVariant.of(stack), stack.method_7947(), transaction);
            if (!simulate && inserted > 0L) {
               transaction.commit();
            }
         } catch (Throwable var13) {
            if (transaction != null) {
               try {
                  transaction.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (transaction != null) {
            transaction.close();
         }

         if (inserted <= 0L) {
            return stack;
         } else {
            if (this.callback != null && !simulate) {
               this.callback.accept(false);
            }

            class_1799 remaining = stack.method_7972();
            remaining.method_7934((int)Math.min(inserted, 2147483647L));
            return remaining;
         }
      } else {
         int insertedx = this.insertGeneral(ItemInfoWrapper.generateFromStack(stack), stack.method_7947(), simulate);
         if (insertedx <= 0) {
            return stack;
         } else {
            class_1799 remaining = stack.method_7972();
            remaining.method_7934(insertedx);
            return remaining;
         }
      }
   }

   @Override
   public int extractGeneral(ItemInfoWrapper info, int amount, boolean simulate) {
      if (amount <= 0) {
         return 0;
      } else {
         long extracted = 0L;
         Transaction transaction = openTransaction();

         try {
            for (StorageView<ItemVariant> view : this.storage().nonEmptyViews()) {
               ItemVariant resource = (ItemVariant)view.getResource();
               if (!resource.isBlank() && resource.getItem() == info.type()) {
                  extracted += view.extract(resource, amount - extracted, transaction);
                  if (extracted >= amount) {
                     break;
                  }
               }
            }

            if (!simulate && extracted > 0L) {
               transaction.commit();
            }
         } catch (Throwable var11) {
            if (transaction != null) {
               try {
                  transaction.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (transaction != null) {
            transaction.close();
         }

         int result = (int)Math.min(extracted, 2147483647L);
         if (this.callback != null && result > 0 && !simulate) {
            this.callback.accept(true);
         }

         return result;
      }
   }

   @Override
   public class_1799 extractSlot(int slot, int amount, boolean simulate) {
      if (amount <= 0) {
         return class_1799.field_8037;
      } else {
         StorageView<ItemVariant> view = this.viewAt(slot);
         if (view != null && !view.isResourceBlank() && view.getAmount() > 0L) {
            ItemVariant resource = (ItemVariant)view.getResource();
            Transaction transaction = openTransaction();

            long extracted;
            try {
               extracted = view.extract(resource, amount, transaction);
               if (!simulate && extracted > 0L) {
                  transaction.commit();
               }
            } catch (Throwable var12) {
               if (transaction != null) {
                  try {
                     transaction.close();
                  } catch (Throwable var11) {
                     var12.addSuppressed(var11);
                  }
               }

               throw var12;
            }

            if (transaction != null) {
               transaction.close();
            }

            if (extracted <= 0L) {
               return class_1799.field_8037;
            } else {
               if (this.callback != null && !simulate) {
                  this.callback.accept(true);
               }

               return resource.toStack((int)Math.min(extracted, 2147483647L));
            }
         } else {
            return class_1799.field_8037;
         }
      }
   }

   @Override
   public class_1799 extractAny(int amount, boolean simulate, boolean emptyOnly) {
      if (amount <= 0) {
         return class_1799.field_8037;
      } else {
         for (StorageView<ItemVariant> view : this.storage().nonEmptyViews()) {
            ItemVariant resource = (ItemVariant)view.getResource();
            if (!resource.isBlank()) {
               Transaction transaction = openTransaction();

               long extracted;
               try {
                  extracted = view.extract(resource, amount, transaction);
                  if (!simulate && extracted > 0L) {
                     transaction.commit();
                  }
               } catch (Throwable var13) {
                  if (transaction != null) {
                     try {
                        transaction.close();
                     } catch (Throwable var12) {
                        var13.addSuppressed(var12);
                     }
                  }

                  throw var13;
               }

               if (transaction != null) {
                  transaction.close();
               }

               if (extracted > 0L) {
                  if (this.callback != null && !simulate) {
                     this.callback.accept(true);
                  }

                  return resource.toStack((int)Math.min(extracted, 2147483647L));
               }
            }
         }

         return class_1799.field_8037;
      }
   }

   @Override
   public void method_5448() {
      List<StorageView<ItemVariant>> views = new ArrayList<>();
      this.storage().nonEmptyIterator().forEachRemaining(views::add);
      Transaction transaction = openTransaction();

      try {
         for (StorageView<ItemVariant> view : views) {
            ItemVariant resource = (ItemVariant)view.getResource();
            if (!resource.isBlank() && view.getAmount() > 0L) {
               view.extract(resource, view.getAmount(), transaction);
            }
         }

         transaction.commit();
      } catch (Throwable var7) {
         if (transaction != null) {
            try {
               transaction.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (transaction != null) {
         transaction.close();
      }
   }

   @Override
   public void method_5431() {
   }

   @Override
   public List<ContainerSlot> getInventoryAsList() {
      List<ContainerSlot> slots = new ArrayList<>();
      int index = 0;

      for (StorageView<ItemVariant> view : this.storage()) {
         class_1799 stack = !view.isResourceBlank() && view.getAmount() > 0L
            ? ((ItemVariant)view.getResource()).toStack((int)Math.min(view.getAmount(), 2147483647L))
            : class_1799.field_8037;
         slots.add(ContainerSlot.of(index++, stack, this));
      }

      return slots;
   }

   @Override
   public Set<ContainerSlot> getPopulatedSlots() {
      Set<ContainerSlot> slots = new HashSet<>();
      int index = 0;

      for (StorageView<ItemVariant> view : this.storage()) {
         if (!view.isResourceBlank() && view.getAmount() > 0L) {
            class_1799 stack = ((ItemVariant)view.getResource()).toStack((int)Math.min(view.getAmount(), 2147483647L));
            slots.add(ContainerSlot.of(index, stack, this));
         }

         index++;
      }

      return slots;
   }
}
