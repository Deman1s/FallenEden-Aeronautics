package dev.simulated_team.simulated.content.blocks.docking_connector;

import dev.simulated_team.simulated.multiloader.tanks.CFluidType;
import dev.simulated_team.simulated.multiloader.tanks.SingleTank;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_3545;
import org.jetbrains.annotations.Nullable;

public class DockingConnectorTank extends SingleTank {
   private final DockingConnectorBlockEntity blockEntity;
   private class_2338 connectedPos;
   private DockingConnectorTank connectedTank;
   private boolean inserting = false;

   public DockingConnectorTank(DockingConnectorBlockEntity blockEntity) {
      super(1000);
      this.blockEntity = blockEntity;
   }

   public void connect(class_2338 pos, DockingConnectorTank other) {
      this.connectedPos = pos;
      this.connectedTank = other;
   }

   public void disconnect() {
      this.connectedPos = null;
      this.connectedTank = null;
   }

   private boolean canInteract() {
      class_1937 level = this.blockEntity.method_10997();
      if (level == null) {
         return false;
      } else {
         return this.connectedPos != null && level.method_8321(this.connectedPos) instanceof DockingConnectorBlockEntity other
            ? this.connectedTank == other.tank
            : false;
      }
   }

   @Override
   public long insert(CFluidType insertedType, long maxAmount, boolean simulate, Runnable beforeApply) {
      if (!this.canInteract()) {
         return 0L;
      } else {
         this.inserting = true;
         long v = calculateInsert(this.connectedTank, insertedType, maxAmount);
         if (!simulate) {
            if (beforeApply != null) {
               beforeApply.run();
            }

            applyInsert(this.connectedTank, insertedType, v);
         }

         return v;
      }
   }

   @Override
   public long extract(CFluidType extractedType, long maxAmount, boolean simulate, @Nullable Runnable beforeApply) {
      this.inserting = false;
      return super.extract(extractedType, maxAmount, simulate, beforeApply);
   }

   @Override
   public class_3545<CFluidType, Long> createSnapshot() {
      return this.inserting && this.canInteract() ? new class_3545(this.connectedTank.type, this.connectedTank.amount) : super.createSnapshot();
   }

   @Override
   public void readSnapshot(CFluidType type, long amount) {
      if (this.inserting && this.canInteract()) {
         this.connectedTank.type = type;
         this.connectedTank.amount = amount;
      } else {
         super.readSnapshot(type, amount);
      }
   }
}
