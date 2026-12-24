package dev.simulated_team.simulated.multiloader.inventory;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2487;
import net.minecraft.class_7225.class_7874;

public class ContainerSlot implements NBTSerializable {
   public static final ContainerSlot EMPTY = new ContainerSlot();
   private final int index;
   private final AbstractContainer parent;
   private class_1792 type;
   private class_1799 stack;

   public ContainerSlot() {
      this.index = -1;
      this.parent = null;
      this.type = class_1799.field_8037.method_7909();
      this.stack = class_1799.field_8037;
   }

   public ContainerSlot(int slot, class_1799 stack, class_1792 type, AbstractContainer parent) {
      this.index = slot;
      this.stack = stack;
      this.type = type;
      this.parent = parent;
      parent.populateFields(this);
   }

   public static ContainerSlot of(int slot, class_1792 type, AbstractContainer parent) {
      return of(slot, new class_1799(type), parent);
   }

   public static ContainerSlot of(int slot, class_1799 stack, AbstractContainer parent) {
      return new ContainerSlot(slot, stack, stack.method_7909(), parent);
   }

   public void shrink(long amountToShrink) {
      class_1799 copied = this.getStack().method_7972();
      if (copied.method_7947() - amountToShrink <= 0L) {
         copied = class_1799.field_8037;
      } else {
         copied.method_7934((int)amountToShrink);
      }

      this.setStack(copied);
   }

   public boolean canInsert(ItemInfoWrapper info) {
      return this.parent.canInsertItem(info, this);
   }

   public boolean canExtract() {
      return this.parent.canExtractFromSlot(this);
   }

   public boolean isEmpty() {
      return this == EMPTY || this.getStack().method_7960();
   }

   public void setStack(class_1799 stack) {
      this.parent.onStackItemChange(this, this.getStack(), stack);
      this.stack = stack;
      this.type = stack.method_7909();
      this.parent.method_5431();
   }

   public int getIndex() {
      return this.index;
   }

   public class_1799 getStack() {
      return this.stack;
   }

   public class_1792 getType() {
      return this.type;
   }

   public AbstractContainer getParent() {
      return this.parent;
   }

   public void clear() {
      this.stack = class_1799.field_8037;
      this.type = class_1802.field_8162;
   }

   @Override
   public class_2487 write(class_7874 provider) {
      class_2487 slotTag = new class_2487();
      slotTag.method_10569("index", this.getIndex());
      if (!this.getStack().method_7960()) {
         slotTag.method_10566("item", this.getStack().method_57358(provider));
      }

      return slotTag;
   }

   @Override
   public void read(class_7874 provider, class_2487 nbt) {
      this.stack = class_1799.field_8037;
      if (nbt.method_10545("item")) {
         this.stack = class_1799.method_57359(provider, nbt.method_10562("item"));
      }

      this.type = this.stack.method_7909();
   }

   public int insertStack(ItemInfoWrapper var1, int var2, boolean var3) {
      if (var2 > 0 && this.canInsert(var1)) {
         class_1799 var4 = ItemInfoWrapper.generateFromInfo(var1);
         class_1799 var5 = this.getStack();
         if (!var4.method_7960() && (var5.method_7960() || class_1799.method_31577(var5, var4))) {
            int var6 = Math.min(this.parent.method_5444(), var4.method_7914()) - var5.method_7947();
            int var7 = Math.min(var2, Math.max(0, var6));
            if (!var3 && var7 > 0) {
               var4.method_7939(var5.method_7947() + var7);
               this.setStack(var4);
            }

            return var7;
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   public int extractStack(ItemInfoWrapper var1, int var2, boolean var3) {
      class_1799 var4 = this.getStack();
      if (var2 <= 0 || !this.canExtract() || var4.method_7960()) {
         return 0;
      } else if (var1 != null && !class_1799.method_31577(var4, ItemInfoWrapper.generateFromInfo(var1))) {
         return 0;
      } else {
         int var5 = Math.min(var2, var4.method_7947());
         if (!var3) {
            class_1799 var6 = var4.method_7972();
            var6.method_7934(var5);
            this.setStack(var6);
         }

         return var5;
      }
   }
}
