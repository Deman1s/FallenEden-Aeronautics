package dev.eriksonn.aeronautics.content.blocks.propeller.small.andesite;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.eriksonn.aeronautics.content.blocks.propeller.small.BasePropellerBlock;
import dev.eriksonn.aeronautics.content.blocks.propeller.small.SimplePropellerRenderer;
import dev.eriksonn.aeronautics.index.AeroPartialModels;
import net.minecraft.class_2350;
import net.minecraft.class_5614.class_5615;

public class AndesitePropellerRenderer extends SimplePropellerRenderer<AndesitePropellerBlockEntity> {
   public AndesitePropellerRenderer(class_5615 context) {
      super(context);
   }

   public PartialModel getCurrentModel(AndesitePropellerBlockEntity be) {
      return be.method_11010().method_11654(BasePropellerBlock.REVERSED) ? AeroPartialModels.ANDESITE_PROPELLER_REVERSED : AeroPartialModels.ANDESITE_PROPELLER;
   }

   public float getAngle(float partialTicks, class_2350 dir, AndesitePropellerBlockEntity be) {
      return super.getAngle(partialTicks, dir, be) + getRotationOffsetForPosition(be, be.method_11016(), dir.method_10166());
   }
}
