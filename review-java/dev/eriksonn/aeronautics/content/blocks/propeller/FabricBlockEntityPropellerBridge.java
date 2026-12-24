package dev.eriksonn.aeronautics.content.blocks.propeller;

import dev.ryanhcode.sable.api.block.propeller.BlockEntityPropeller;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2586;

public interface FabricBlockEntityPropellerBridge extends BlockEntityPropeller {
   default class_1937 getLevel() {
      return this instanceof class_2586 be ? be.method_10997() : null;
   }

   default class_2338 getBlockPos() {
      return this instanceof class_2586 be ? be.method_11016() : class_2338.field_10980;
   }
}
