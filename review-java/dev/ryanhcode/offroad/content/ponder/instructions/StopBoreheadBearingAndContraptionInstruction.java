package dev.ryanhcode.offroad.content.ponder.instructions;

import dev.ryanhcode.offroad.content.blocks.borehead_bearing.BoreheadBearingBlockEntity;
import dev.ryanhcode.offroad.index.OffroadBlockEntityTypes;
import java.util.Optional;
import net.createmod.ponder.foundation.PonderScene;
import net.createmod.ponder.foundation.instruction.PonderInstruction;
import net.minecraft.class_2338;
import net.minecraft.class_2591;

public class StopBoreheadBearingAndContraptionInstruction extends PonderInstruction {
   private final ChangeBoreheadAndContraptionSpeedInstruction instruction;
   private final class_2338 boreheadPos;
   private final boolean forced;

   public StopBoreheadBearingAndContraptionInstruction(class_2338 boreheadPos, ChangeBoreheadAndContraptionSpeedInstruction instruction, boolean forced) {
      this.instruction = instruction;
      this.boreheadPos = boreheadPos;
      this.forced = forced;
   }

   public boolean isComplete() {
      return true;
   }

   public void tick(PonderScene scene) {
      Optional<BoreheadBearingBlockEntity> be = scene.getWorld().method_35230(this.boreheadPos, (class_2591)OffroadBlockEntityTypes.BOREHEAD_BEARING.get());
      be.ifPresent(bhb -> bhb.setSpeed(0.0F));
      if (this.forced) {
         this.instruction.forcedStop = true;
      } else {
         this.instruction.startSlowing = true;
      }
   }
}
