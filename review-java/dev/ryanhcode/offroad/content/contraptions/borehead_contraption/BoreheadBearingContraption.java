package dev.ryanhcode.offroad.content.contraptions.borehead_contraption;

import com.simibubi.create.api.contraption.ContraptionType;
import com.simibubi.create.content.contraptions.AssemblyException;
import com.simibubi.create.content.contraptions.bearing.BearingContraption;
import dev.ryanhcode.offroad.content.blocks.borehead_bearing.BoreheadAttachedStorage;
import dev.ryanhcode.offroad.content.blocks.rock_cutting_wheel.RockCuttingWheelBlock;
import dev.ryanhcode.offroad.data.OffroadLang;
import dev.ryanhcode.offroad.index.OffroadContraptionTypes;
import dev.ryanhcode.offroad.service.OffroadMountedStorageService;
import dev.simulated_team.simulated.multiloader.inventory.InventoryLoaderWrapper;
import dev.simulated_team.simulated.service.SimInventoryService;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_3499.class_3501;
import org.apache.commons.lang3.tuple.Pair;

public class BoreheadBearingContraption extends BearingContraption {
   public int rockCuttingWheelAmount = 0;
   private InventoryLoaderWrapper multiLoaderWrappedInventory;

   public BoreheadBearingContraption() {
      this.storage = OffroadMountedStorageService.INSTANCE.getSidedBoreheadContraptionMountedStorage();
   }

   public BoreheadBearingContraption(class_2350 direction) {
      super(false, direction);
      this.storage = OffroadMountedStorageService.INSTANCE.getSidedBoreheadContraptionMountedStorage();
   }

   public boolean assemble(class_1937 world, class_2338 pos) throws AssemblyException {
      boolean assemble = super.assemble(world, pos);
      if (this.rockCuttingWheelAmount < 1) {
         throw new AssemblyException(OffroadLang.translate("exceptions.borehead_bearing.insuffecient_rockcutting_wheels").component());
      } else if (!((BoreheadAttachedStorage)this.storage).hasItems()) {
         throw new AssemblyException(OffroadLang.translate("exceptions.borehead_bearing.insuffecient_inventory_blocks").component());
      } else {
         return assemble;
      }
   }

   public ContraptionType getType() {
      return OffroadContraptionTypes.BOREHEAD_CONTRAPTION_TYPE;
   }

   public void addBlock(class_1937 var1, class_2338 var2, Pair var3) {
      super.addBlock(var1, var2, var3);
      if (((class_3501)var3.getKey()).comp_1342().method_26204() instanceof RockCuttingWheelBlock) {
         this.rockCuttingWheelAmount++;
      }
   }

   public InventoryLoaderWrapper getSimWrappedStorage() {
      if (this.multiLoaderWrappedInventory == null) {
         this.multiLoaderWrappedInventory = SimInventoryService.INSTANCE.getWrappedAllItemsFromContraption(this.storage);
      }

      return this.multiLoaderWrappedInventory;
   }
}
