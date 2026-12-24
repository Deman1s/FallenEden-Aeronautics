package dev.simulated_team.simulated.util;

import com.simibubi.create.content.contraptions.AssemblyException;
import com.simibubi.create.content.contraptions.Contraption;
import com.simibubi.create.content.contraptions.ControlledContraptionEntity;
import com.simibubi.create.content.contraptions.StructureTransform;
import com.simibubi.create.content.contraptions.glue.SuperGlueEntity;
import dev.ryanhcode.sable.api.SubLevelAssemblyHelper;
import dev.ryanhcode.sable.api.SubLevelAssemblyHelper.AssemblyTransform;
import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import dev.ryanhcode.sable.sublevel.plot.PlotChunkHolder;
import dev.ryanhcode.sable.sublevel.plot.ServerLevelPlot;
import dev.ryanhcode.sable.sublevel.plot.heat.SubLevelHeatMapManager;
import dev.simulated_team.simulated.content.entities.honey_glue.HoneyGlueEntity;
import dev.simulated_team.simulated.index.SimSoundEvents;
import dev.simulated_team.simulated.mixin.accessor.ContraptionAccessor;
import dev.simulated_team.simulated.mixin.accessor.ControlledContraptionEntityAccessor;
import dev.simulated_team.simulated.mixin_interface.create_assembly.IControlContraptionExtension;
import dev.simulated_team.simulated.util.assembly.SimAssemblyContraption;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.class_1297;
import net.minecraft.class_1530;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2470;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3419;
import net.minecraft.class_5572;
import net.minecraft.class_5579;
import net.minecraft.class_1297.class_5529;
import org.jetbrains.annotations.NotNull;

public class SimAssemblyHelper {
   public static void disassembleSubLevel(
      @NotNull class_1937 level,
      @NotNull SubLevel toDisassemble,
      @NotNull class_2338 subLevelAnchor,
      @NotNull class_2338 disassemblyGoal,
      @NotNull class_2470 rotation,
      @NotNull boolean playSound
   ) {
      if (playSound) {
         level.method_8396(null, subLevelAnchor, SimSoundEvents.SIMULATED_CONTRAPTION_STOPS.event(), class_3419.field_15245, 1.0F, 1.0F);
      }

      BoundingBox3i plotBounds = new BoundingBox3i(toDisassemble.getPlot().getBoundingBox());
      AssemblyTransform transform = new AssemblyTransform(
         subLevelAnchor, disassemblyGoal, rotation == class_2470.field_11467 ? 0 : 4 - rotation.ordinal(), rotation, (class_3218)level
      );
      ObjectArrayList<class_2338> blocks = new ObjectArrayList();
      LevelPlot plot = toDisassemble.getPlot();

      for (PlotChunkHolder chunk : plot.getLoadedChunks()) {
         BoundingBox3ic localChunkBounds = chunk.getBoundingBox();
         if (localChunkBounds != null && localChunkBounds != BoundingBox3i.EMPTY) {
            for (int x = localChunkBounds.minX(); x <= localChunkBounds.maxX(); x++) {
               for (int y = localChunkBounds.minY(); y <= localChunkBounds.maxY(); y++) {
                  for (int z = localChunkBounds.minZ(); z <= localChunkBounds.maxZ(); z++) {
                     class_2338 pos = new class_2338(x + chunk.method_60473().method_8326(), y, z + chunk.method_60473().method_8328());
                     class_2680 state = level.method_8320(pos);
                     if (!state.method_26215()) {
                        blocks.add(pos);
                     }
                  }
               }
            }
         }
      }

      disassembleAndAddCreateContraptions(level, plot.getBoundingBox(), blocks, false, null);
      class_5579<class_1297> manager = ((class_3218)toDisassemble.getLevel()).field_26935;

      for (PlotChunkHolder chunkx : toDisassemble.getPlot().getLoadedChunks()) {
         Stream<class_5572<class_1297>> sections = manager.field_27265.method_31782(chunkx.method_60473().method_8324());

         for (class_5572<class_1297> section : sections.toList()) {
            for (class_1297 entity : section.method_31766().toList()) {
               class_238 box = entity.method_5829();
               box = new class_238(
                  transform.apply(new class_243(box.field_1323, box.field_1322, box.field_1321)),
                  transform.apply(new class_243(box.field_1320, box.field_1325, box.field_1324))
               );
               if (entity instanceof SuperGlueEntity) {
                  entity.method_5650(class_5529.field_26998);
                  level.method_8649(new SuperGlueEntity(level, box));
               } else if (entity instanceof HoneyGlueEntity) {
                  entity.method_5650(class_5529.field_26998);
                  HoneyGlueEntity newHoneyGlue = new HoneyGlueEntity(level, box);
                  level.method_8649(newHoneyGlue);
                  newHoneyGlue.setBoundsAndSync(box);
               } else {
                  class_243 newPos = transform.apply(entity.method_19538());
                  entity.method_33574(newPos);
                  entity.method_36456(entity.method_5832(transform.getRotation()));
                  entity.field_5982 = entity.method_36454();
                  if (entity instanceof class_1530 hangingEntity) {
                     hangingEntity.method_6895();
                  }

                  entity.field_26996.method_31750(class_5529.field_27002);
                  ((class_3218)level).method_18769(entity);
               }
            }
         }
      }

      if (!blocks.isEmpty()) {
         ((ServerLevelPlot)toDisassemble.getPlot()).kickAllEntities();
         SubLevelAssemblyHelper.moveBlocks((class_3218)level, transform, blocks);
      }

      SubLevelAssemblyHelper.moveTrackingPoints((class_3218)level, plotBounds, null, transform);
   }

   public static SimAssemblyHelper.AssemblyResult assembleFromSingleBlock(
      class_1937 level, class_2338 selfPos, class_2338 toAssemble, boolean includeStart, boolean includeEncasingGlue
   ) throws AssemblyException {
      if (level.method_8320(toAssemble).method_26215()) {
         return null;
      } else {
         SimAssemblyContraption contraption = new SimAssemblyContraption(includeStart ? null : selfPos, !includeEncasingGlue);
         contraption.searchMovedStructure(level, toAssemble);
         Collection<class_2338> blocks = contraption.getBlocks();
         if (!blocks.isEmpty()) {
            BoundingBox3i bounds = BoundingBox3i.from(blocks);
            Collection<SuperGlueEntity> superGlues = contraption.getGlues();
            Collection<HoneyGlueEntity> honeyGlues = contraption.getHoneyGlues();
            ObjectArrayList<class_238> collectedContraptionGlues = new ObjectArrayList();
            disassembleAndAddCreateContraptions(level, bounds, blocks, true, collectedContraptionGlues);
            class_2338 anchor = blocks.stream().findFirst().get();
            SubLevel subLevel = SubLevelAssemblyHelper.assembleBlocks((class_3218)level, anchor, blocks, bounds);
            if (subLevel != null) {
               class_2338 offsetBlocks = subLevel.getPlot().getCenterBlock().method_10059(anchor);
               ObjectListIterator var14 = collectedContraptionGlues.iterator();

               while (var14.hasNext()) {
                  class_238 box = (class_238)var14.next();
                  level.method_8649(new SuperGlueEntity(level, box.method_997(class_243.method_24954(offsetBlocks))));
               }

               for (SuperGlueEntity glue : superGlues) {
                  glue.method_5650(class_5529.field_26998);
                  level.method_8649(new SuperGlueEntity(level, glue.method_5829().method_997(class_243.method_24954(offsetBlocks))));
               }

               for (HoneyGlueEntity glue : honeyGlues) {
                  glue.method_5650(class_5529.field_26998);
                  class_238 newBB = glue.method_5829().method_997(class_243.method_24954(offsetBlocks));
                  HoneyGlueEntity entity = new HoneyGlueEntity(level, newBB);
                  level.method_8649(entity);
                  entity.setBoundsAndSync(newBB);
               }

               level.method_8396(null, selfPos, SimSoundEvents.SIMULATED_CONTRAPTION_MOVES.event(), class_3419.field_15245, 1.0F, 1.0F);
               return new SimAssemblyHelper.AssemblyResult(subLevel, offsetBlocks);
            }
         }

         return null;
      }
   }

   private static void disassembleAndAddCreateContraptions(
      class_1937 level, BoundingBox3ic assemblyBounds, Collection<class_2338> blocks, boolean passGluesBack, List<class_238> collectedGlues
   ) {
      assert assemblyBounds != null;

      class_238 assemblyBoundsD = new class_238(
         assemblyBounds.minX(), assemblyBounds.minY(), assemblyBounds.minZ(), assemblyBounds.maxX() + 1, assemblyBounds.maxY() + 1, assemblyBounds.maxZ() + 1
      );

      for (ControlledContraptionEntity contraptionEntity : level.method_18467(ControlledContraptionEntity.class, assemblyBoundsD.method_1014(2.0))) {
         ControlledContraptionEntityAccessor accessor = (ControlledContraptionEntityAccessor)contraptionEntity;
         class_2338 controllerPos = accessor.getControllerPos();
         if (blocks.contains(controllerPos)) {
            Contraption contraption = contraptionEntity.getContraption();
            StructureTransform transform = accessor.invokeMakeStructureTransform();

            for (class_2338 contraptionBlock : contraption.getBlocks().keySet()) {
               class_2338 targetPos = transform.apply(contraptionBlock);
               blocks.add(targetPos);
            }

            if (passGluesBack) {
               List<class_238> superGlue = ((ContraptionAccessor)contraption).getSuperGlue();

               for (class_238 aabb : superGlue) {
                  aabb = new class_238(
                     transform.apply(new class_243(aabb.field_1323, aabb.field_1322, aabb.field_1321)),
                     transform.apply(new class_243(aabb.field_1320, aabb.field_1325, aabb.field_1324))
                  );
                  collectedGlues.add(aabb);
               }

               superGlue.clear();
            }

            contraptionEntity.disassemble();
            if (level.method_8321(controllerPos) instanceof IControlContraptionExtension controlContraption) {
               controlContraption.sable$disassemble();
            }
         }
      }
   }

   public static class_2470 rotationFrom90DegRots(int rots) {
      return switch (Math.floorMod(rots, 4)) {
         case 0 -> class_2470.field_11467;
         case 1 -> class_2470.field_11465;
         case 2 -> class_2470.field_11464;
         case 3 -> class_2470.field_11463;
         default -> throw new AssertionError();
      };
   }

   public static void register() {
      SubLevelHeatMapManager.addSplitListener(SimAssemblyHelper::addSplitBlocks);
   }

   private static void addSplitBlocks(class_1937 level, BoundingBox3ic boundingBox3ic, Collection<class_2338> blocks) {
      disassembleAndAddCreateContraptions(level, boundingBox3ic, blocks, false, null);
   }

   public record AssemblyResult(SubLevel subLevel, class_2338 offset) {
   }
}
