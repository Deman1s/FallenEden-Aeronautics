package dev.ryanhcode.offroad.events;

import com.simibubi.create.AllBlocks;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import dev.ryanhcode.offroad.content.components.TireLike;
import dev.ryanhcode.offroad.handlers.ClientMultiMiningBridge;
import dev.ryanhcode.offroad.handlers.server.MultiMiningServerManager;
import dev.ryanhcode.offroad.index.OffroadDataComponents;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_3218;
import net.minecraft.class_9326.class_9327;

public class OffroadCommonEvents {
   public static void modifyDefaultComponents(BiConsumer<class_1935, Consumer<class_9327>> modify) {
      modify.accept(AllBlocks.FLYWHEEL, builder -> builder.method_57854(OffroadDataComponents.TIRE, TireLike.FLYWHEEL));
      modify.accept(AllBlocks.LARGE_WATER_WHEEL, builder -> builder.method_57854(OffroadDataComponents.TIRE, TireLike.LARGE_WATER_WHEEL));
      modify.accept(AllBlocks.CRUSHING_WHEEL, builder -> builder.method_57854(OffroadDataComponents.TIRE, TireLike.CRUSHING_WHEEL));
      modify.accept(AllBlocks.WATER_WHEEL, builder -> builder.method_57854(OffroadDataComponents.TIRE, TireLike.WATER_WHEEL));
      modify.accept(AllBlocks.MECHANICAL_ROLLER, builder -> builder.method_57854(OffroadDataComponents.TIRE, TireLike.MECHANICAL_ROLLER));
   }

   public static void physicsTick(SubLevelPhysicsSystem physicsSystem, double timeStep) {
      class_3218 level = physicsSystem.getLevel();
      WheelMountBlockEntity.applyAllBatchedForces(level, timeStep);
   }

   public static void tickLevelEvent(class_1937 level) {
      if (!level.field_9236) {
         MultiMiningServerManager.tick(level);
      } else {
         ClientMultiMiningBridge.tick(level);
      }
   }
}
