package dev.ryanhcode.offroad.content.blocks.wheel_mount;

import dev.ryanhcode.offroad.content.components.TireLike;
import dev.ryanhcode.offroad.index.OffroadDataComponents;
import dev.simulated_team.simulated.multiloader.inventory.ItemInfoWrapper;
import dev.simulated_team.simulated.multiloader.inventory.SingleSlotContainer;

public class WheelMountInventory extends SingleSlotContainer {
   private WheelMountBlockEntity be;
   public boolean suppressUpdate = false;

   public WheelMountInventory(WheelMountBlockEntity be) {
      super(1);
      this.be = be;
   }

   @Override
   public boolean canInsertItem(ItemInfoWrapper item) {
      TireLike tireLike = (TireLike)ItemInfoWrapper.generateFromInfo(item).method_57824(OffroadDataComponents.TIRE);
      return tireLike != null;
   }

   @Override
   public void method_5431() {
      if (!this.suppressUpdate) {
         this.be.notifyUpdate();
      }
   }
}
