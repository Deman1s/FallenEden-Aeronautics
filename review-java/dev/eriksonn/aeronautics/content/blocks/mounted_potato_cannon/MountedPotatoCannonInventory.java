package dev.eriksonn.aeronautics.content.blocks.mounted_potato_cannon;

import com.simibubi.create.api.equipment.potatoCannon.PotatoCannonProjectileType;
import com.simibubi.create.content.equipment.potatoCannon.PotatoCannonAmmo;
import dev.simulated_team.simulated.multiloader.inventory.ContainerSlot;
import dev.simulated_team.simulated.multiloader.inventory.ItemInfoWrapper;
import dev.simulated_team.simulated.multiloader.inventory.SingleSlotContainer;
import falleneden.aero.LeDok;
import net.minecraft.class_1799;
import org.jetbrains.annotations.Nullable;

public class MountedPotatoCannonInventory extends SingleSlotContainer {
   private final MountedPotatoCannonBlockEntity be;
   private PotatoCannonProjectileType cachedProjectileType;

   public MountedPotatoCannonInventory(MountedPotatoCannonBlockEntity be) {
      super(16);
      this.be = be;
   }

   @Override
   public void method_5431() {
      this.be.notifyUpdate();
   }

   @Override
   public void onStackItemChange(ContainerSlot slot, class_1799 oldSlotStack, class_1799 newSlotStack) {
      super.onStackItemChange(slot, oldSlotStack, newSlotStack);
      if (oldSlotStack.method_7909() != newSlotStack.method_7909()) {
         this.updateCachedType(null, newSlotStack);
         this.be.resetAndUpdate();
      }
   }

   public void updateCachedType(Object registries, class_1799 itemStack) {
      this.cachedProjectileType = LeDok.ammo(itemStack, this.be).orElse(null);
   }

   @Nullable
   public PotatoCannonAmmo getAmmo() {
      class_1799 currentStack = this.method_5438(0);
      return this.cachedProjectileType != null ? new PotatoCannonAmmo(currentStack, this.cachedProjectileType) : null;
   }

   @Override
   public boolean canInsertItem(ItemInfoWrapper info) {
      return LeDok.ammo(new class_1799(info.type()), this.be).isPresent();
   }
}
