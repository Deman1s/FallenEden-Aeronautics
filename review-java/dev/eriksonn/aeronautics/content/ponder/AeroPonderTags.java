package dev.eriksonn.aeronautics.content.ponder;

import com.simibubi.create.infrastructure.ponder.AllCreatePonderTags;
import dev.eriksonn.aeronautics.Aeronautics;
import dev.eriksonn.aeronautics.index.AeroBlocks;
import dev.eriksonn.aeronautics.service.AeroLevititeService;
import dev.simulated_team.simulated.index.SimPonderTags;
import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.createmod.ponder.api.registration.PonderTagRegistrationHelper;
import net.minecraft.class_1792;
import net.minecraft.class_1935;
import net.minecraft.class_2246;
import net.minecraft.class_2960;

public class AeroPonderTags {
   public static final class_2960 LEVITITE_BREAKABLE = Aeronautics.path("levitite_breakable");

   public static void register(PonderTagRegistrationHelper<class_2960> helper) {
      PonderTagRegistrationHelper<class_1935> itemHelper = helper.withKeyFunction(RegisteredObjectsHelper::getKeyOrThrow);
      class_1792 bucket = AeroLevititeService.INSTANCE.getBucket();
      helper.registerTag(LEVITITE_BREAKABLE)
         .item(bucket != null ? bucket : AeroBlocks.LEVITITE.method_8389())
         .title("Breaks When Crystallizing")
         .description("Blocks that are broken when nearby Levitite Blend crystallizes into Levitite. Useful for making molds for casting")
         .register();
      if (bucket != null) {
         itemHelper.addToTag(LEVITITE_BREAKABLE).add(bucket);
      }

      itemHelper.addToTag(LEVITITE_BREAKABLE).add(class_2246.field_10460).add(class_2246.field_37576).add(class_2246.field_37556).add(class_2246.field_10253);
      itemHelper.addToTag(SimPonderTags.PHYSICS_BEHAVIOR)
         .add(AeroBlocks.PROPELLER_BEARING.method_8389())
         .add(AeroBlocks.GYROSCOPIC_PROPELLER_BEARING.method_8389())
         .add(AeroBlocks.SMART_PROPELLER.method_8389())
         .add(AeroBlocks.ANDESITE_PROPELLER.method_8389())
         .add(AeroBlocks.WOODEN_PROPELLER.method_8389())
         .add(AeroBlocks.WHITE_ENVELOPE_BLOCK.method_8389())
         .add(AeroBlocks.HOT_AIR_BURNER.method_8389())
         .add(AeroBlocks.STEAM_VENT.method_8389())
         .add(AeroBlocks.LEVITITE.method_8389())
         .add(AeroBlocks.PEARLESCENT_LEVITITE.method_8389());
      itemHelper.addToTag(SimPonderTags.THRUST_PRODUCING_BLOCKS)
         .add(AeroBlocks.PROPELLER_BEARING.method_8389())
         .add(AeroBlocks.GYROSCOPIC_PROPELLER_BEARING.method_8389())
         .add(AeroBlocks.SMART_PROPELLER.method_8389())
         .add(AeroBlocks.ANDESITE_PROPELLER.method_8389())
         .add(AeroBlocks.WOODEN_PROPELLER.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.KINETIC_APPLIANCES)
         .add(AeroBlocks.PROPELLER_BEARING.method_8389())
         .add(AeroBlocks.GYROSCOPIC_PROPELLER_BEARING.method_8389())
         .add(AeroBlocks.SMART_PROPELLER.method_8389())
         .add(AeroBlocks.ANDESITE_PROPELLER.method_8389())
         .add(AeroBlocks.WOODEN_PROPELLER.method_8389())
         .add(AeroBlocks.MOUNTED_POTATO_CANNON.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.ARM_TARGETS).add(AeroBlocks.MOUNTED_POTATO_CANNON.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.THRESHOLD_SWITCH_TARGETS).add(AeroBlocks.HOT_AIR_BURNER.method_8389()).add(AeroBlocks.STEAM_VENT.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.DISPLAY_SOURCES)
         .add(AeroBlocks.HOT_AIR_BURNER.method_8389())
         .add(AeroBlocks.STEAM_VENT.method_8389())
         .add(AeroBlocks.PROPELLER_BEARING.method_8389())
         .add(AeroBlocks.GYROSCOPIC_PROPELLER_BEARING.method_8389())
         .add(AeroBlocks.SMART_PROPELLER.method_8389())
         .add(AeroBlocks.ANDESITE_PROPELLER.method_8389())
         .add(AeroBlocks.WOODEN_PROPELLER.method_8389());
   }
}
