package dev.ryanhcode.offroad.index;

import com.simibubi.create.api.contraption.ContraptionType;
import dev.ryanhcode.offroad.content.contraptions.borehead_contraption.BoreheadBearingContraption;
import falleneden.aero.RegistryBridge;

public class OffroadContraptionTypes {
   public static final ContraptionType BOREHEAD_CONTRAPTION_TYPE = RegistryBridge.contraption("offroad:borehead_contraption", BoreheadBearingContraption::new);

   public static void init() {
   }
}
