package dev.simulated_team.simulated.index;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.infrastructure.ponder.AllCreatePonderTags;
import dev.simulated_team.simulated.Simulated;
import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.createmod.ponder.api.registration.PonderTagRegistrationHelper;
import net.minecraft.class_1767;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_2246;
import net.minecraft.class_2960;

public class SimPonderTags {
   public static final class_2960 NAVIGATION_ITEMS = Simulated.path("navigation_items");
   public static final class_2960 PHYSICS_BEHAVIOR = Simulated.path("physics_behavior");
   public static final class_2960 THRUST_PRODUCING_BLOCKS = Simulated.path("thrust_blocks");
   public static final class_2960 PHYSICS_SENSORS = Simulated.path("physics_sensors");

   public static void register(PonderTagRegistrationHelper<class_2960> helper) {
      AllCreatePonderTags.register(helper);
      PonderTagRegistrationHelper<class_1935> itemHelper = helper.withKeyFunction(RegisteredObjectsHelper::getKeyOrThrow);
      helper.registerTag(NAVIGATION_ITEMS)
         .addToIndex()
         .item(SimBlocks.NAVIGATION_TABLE.method_8389())
         .title("Navigation Items")
         .description("Components which offer a destination to a Navigation Table")
         .register();
      itemHelper.addToTag(NAVIGATION_ITEMS)
         .add(SimBlocks.NAVIGATION_TABLE.method_8389())
         .add(class_1802.field_8251)
         .add(class_2246.field_23261)
         .add(class_1802.field_38747)
         .add(class_1802.field_8204)
         .add(SimBlocks.REDSTONE_MAGNET.method_8389());
      helper.registerTag(PHYSICS_BEHAVIOR)
         .addToIndex()
         .item(SimBlocks.PHYSICS_ASSEMBLER.method_8389())
         .title("Physics Behavior")
         .description("Components which have unique physics behavior or interactions")
         .register();
      itemHelper.addToTag(PHYSICS_BEHAVIOR)
         .add(SimBlocks.PHYSICS_ASSEMBLER.method_8389())
         .add(SimBlocks.SWIVEL_BEARING.method_8389())
         .add(AllBlocks.STICKER.method_8389())
         .add(AllBlocks.WEIGHTED_EJECTOR.method_8389())
         .add(SimBlocks.DOCKING_CONNECTOR.method_8389())
         .add(SimBlocks.REDSTONE_MAGNET.method_8389())
         .add(AllBlocks.SAIL.method_8389())
         .add(SimBlocks.WHITE_SYMMETRIC_SAIL.method_8389())
         .add(AllItems.BELT_CONNECTOR.method_8389())
         .add(SimItems.SPRING.method_8389())
         .add(SimItems.ROPE_COUPLING.method_8389());
      helper.registerTag(THRUST_PRODUCING_BLOCKS)
         .addToIndex()
         .item(AllBlocks.ENCASED_FAN.method_8389())
         .title("Thrust Producing Blocks")
         .description("Components which produce thrust on Simulated Contraptions")
         .register();
      itemHelper.addToTag(THRUST_PRODUCING_BLOCKS).add(AllBlocks.ENCASED_FAN.method_8389()).add(AllBlocks.NOZZLE.method_8389());
      helper.registerTag(PHYSICS_SENSORS)
         .addToIndex()
         .item(SimBlocks.OPTICAL_SENSOR.method_8389())
         .title("Physics Sensor Blocks")
         .description("Components which provide dynamic information about the world around them")
         .register();
      itemHelper.addToTag(PHYSICS_SENSORS)
         .add(SimBlocks.ALTITUDE_SENSOR.method_8389())
         .add(SimBlocks.VELOCITY_SENSOR.method_8389())
         .add(SimBlocks.GIMBAL_SENSOR.method_8389())
         .add(SimBlocks.OPTICAL_SENSOR.method_8389())
         .add(SimBlocks.NAVIGATION_TABLE.method_8389())
         .add(SimBlocks.LASER_SENSOR.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.KINETIC_RELAYS)
         .add(SimBlocks.DIRECTIONAL_GEARSHIFT.method_8389())
         .add(SimBlocks.TORSION_SPRING.method_8389())
         .add(SimBlocks.ANALOG_TRANSMISSION.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.KINETIC_SOURCES).add(SimBlocks.STEERING_WHEEL.method_8389()).add(SimBlocks.RED_PORTABLE_ENGINE.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.KINETIC_APPLIANCES).add(SimBlocks.SWIVEL_BEARING.method_8389()).add(SimBlocks.ROPE_WINCH.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.FLUIDS).add(SimBlocks.DOCKING_CONNECTOR.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.LOGISTICS)
         .add(SimBlocks.AUGER_SHAFT.method_8389())
         .add(SimBlocks.AUGER_COG.method_8389())
         .add(SimBlocks.DOCKING_CONNECTOR.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.REDSTONE)
         .add(SimBlocks.THROTTLE_LEVER.method_8389())
         .add(SimBlocks.LINKED_TYPEWRITER.method_8389())
         .add(SimBlocks.DIRECTIONAL_LINKED_RECEIVER.method_8389())
         .add(SimBlocks.MODULATING_LINKED_RECEIVER.method_8389())
         .add(SimBlocks.REDSTONE_ACCUMULATOR.method_8389())
         .add(SimBlocks.REDSTONE_INDUCTOR.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.MOVEMENT_ANCHOR).add(SimBlocks.PHYSICS_ASSEMBLER.method_8389()).add(SimBlocks.SWIVEL_BEARING.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.SAILS).add(SimBlocks.WHITE_SYMMETRIC_SAIL.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.ARM_TARGETS).add(SimBlocks.RED_PORTABLE_ENGINE.method_8389()).add(SimBlocks.NAVIGATION_TABLE.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.DISPLAY_SOURCES)
         .add(SimBlocks.AUGER_SHAFT.method_8389())
         .add(SimBlocks.AUGER_COG.method_8389())
         .add(SimBlocks.RED_PORTABLE_ENGINE.method_8389())
         .add(SimBlocks.ALTITUDE_SENSOR.method_8389())
         .add(SimBlocks.VELOCITY_SENSOR.method_8389())
         .add(SimBlocks.GIMBAL_SENSOR.method_8389())
         .add(SimBlocks.OPTICAL_SENSOR.method_8389())
         .add(SimBlocks.NAVIGATION_TABLE.method_8389())
         .add(SimBlocks.DOCKING_CONNECTOR.method_8389())
         .add(SimBlocks.LINKED_TYPEWRITER.method_8389());
      itemHelper.addToTag(AllCreatePonderTags.DISPLAY_TARGETS).add(SimBlocks.NAMEPLATES.get(class_1767.field_7952).method_8389());
      itemHelper.addToTag(AllCreatePonderTags.THRESHOLD_SWITCH_TARGETS).add(SimBlocks.ROPE_WINCH.method_8389());
   }
}
