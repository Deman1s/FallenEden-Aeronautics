package dev.simulated_team.simulated.util.assembly;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.api.contraption.BlockMovementChecks;
import com.simibubi.create.content.contraptions.AssemblyException;
import com.simibubi.create.content.contraptions.chassis.AbstractChassisBlock;
import com.simibubi.create.content.contraptions.chassis.ChassisBlockEntity;
import com.simibubi.create.content.contraptions.gantry.GantryCarriageBlock;
import com.simibubi.create.content.contraptions.glue.SuperGlueEntity;
import com.simibubi.create.content.contraptions.piston.MechanicalPistonBlock;
import com.simibubi.create.content.contraptions.piston.MechanicalPistonHeadBlock;
import com.simibubi.create.content.contraptions.piston.PistonExtensionPoleBlock;
import com.simibubi.create.content.contraptions.piston.MechanicalPistonBlock.PistonState;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorBlockEntity;
import com.simibubi.create.content.kinetics.gantry.GantryShaftBlock;
import com.simibubi.create.content.trains.bogey.AbstractBogeyBlock;
import dev.simulated_team.simulated.content.blocks.swivel_bearing.SwivelBearingBlock;
import dev.simulated_team.simulated.content.entities.honey_glue.HoneyGlueEntity;
import dev.simulated_team.simulated.index.SimBlockMovementChecks;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.service.SimAssemblyService;
import dev.simulated_team.simulated.service.SimConfigService;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import net.createmod.catnip.data.Iterate;
import net.createmod.catnip.data.UniqueLinkedList;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2745;
import net.minecraft.class_2764;
import net.minecraft.class_3619;
import net.minecraft.class_2350.class_2351;

public class SimAssemblyContraption {
   private static final class_2338[] DIRECTION_OFFSETS = new class_2338[]{
      new class_2338(1, 0, 0),
      new class_2338(-1, 0, 0),
      new class_2338(0, 1, 0),
      new class_2338(0, -1, 0),
      new class_2338(0, 0, 1),
      new class_2338(0, 0, -1),
      new class_2338(1, 1, 0),
      new class_2338(-1, -1, 0),
      new class_2338(1, -1, 0),
      new class_2338(-1, 1, 0),
      new class_2338(1, 0, 1),
      new class_2338(-1, 0, -1),
      new class_2338(1, 0, -1),
      new class_2338(-1, 0, 1),
      new class_2338(0, 1, 1),
      new class_2338(0, -1, -1),
      new class_2338(0, -1, 1),
      new class_2338(0, 1, -1)
   };
   public final class_2338 anchor;
   public final boolean ignoreEnclosingGlue;
   private final ObjectOpenHashSet<class_2338> blocks = new ObjectOpenHashSet(4096);
   private final ObjectOpenHashSet<SuperGlueEntity> glueCache = new ObjectOpenHashSet();
   private final ObjectOpenHashSet<HoneyGlueEntity> honeyGlueCache = new ObjectOpenHashSet();

   public SimAssemblyContraption(class_2338 anchor, boolean ignoreEnclosingGlue) {
      this.anchor = anchor;
      this.ignoreEnclosingGlue = ignoreEnclosingGlue;
   }

   public boolean checkAndCacheGlue(class_1936 level, class_2338 blockPos, class_2338 offsetDir) {
      class_2338 targetPos = blockPos.method_10081(offsetDir);
      boolean inHoneyGlue = false;
      boolean containedByAnyHoneyGlue = false;
      ObjectIterator honeyGlueRange = this.honeyGlueCache.iterator();

      while (honeyGlueRange.hasNext()) {
         HoneyGlueEntity honeyGlueEntity = (HoneyGlueEntity)honeyGlueRange.next();
         boolean firstContained = honeyGlueEntity.contains(blockPos);
         boolean targetContained = honeyGlueEntity.contains(targetPos);
         containedByAnyHoneyGlue |= firstContained;
         containedByAnyHoneyGlue |= targetContained;
         if (firstContained && targetContained) {
            inHoneyGlue = true;
         }
      }

      if (containedByAnyHoneyGlue) {
         int honeyGlueRangex = (Integer)SimConfigService.INSTANCE.server().assembly.honeyGlueRange.get();

         for (HoneyGlueEntity honeyGlueEntity : level.method_18467(
            HoneyGlueEntity.class, SuperGlueEntity.span(blockPos, targetPos).method_1014(honeyGlueRangex)
         )) {
            if ((this.anchor == null || !this.ignoreEnclosingGlue || !honeyGlueEntity.contains(this.anchor))
               && honeyGlueEntity.contains(blockPos)
               && honeyGlueEntity.contains(targetPos)) {
               this.honeyGlueCache.add(honeyGlueEntity);
               inHoneyGlue = true;
            }
         }
      }

      honeyGlueRange = this.glueCache.iterator();

      while (honeyGlueRange.hasNext()) {
         SuperGlueEntity glueEntity = (SuperGlueEntity)honeyGlueRange.next();
         if (glueEntity.contains(blockPos) && glueEntity.contains(targetPos)) {
            return true;
         }
      }

      for (SuperGlueEntity glueEntity : level.method_18467(SuperGlueEntity.class, SuperGlueEntity.span(blockPos, targetPos).method_1014(16.0))) {
         if (glueEntity.contains(blockPos) && glueEntity.contains(targetPos)) {
            this.glueCache.add(glueEntity);
            return true;
         }
      }

      return inHoneyGlue;
   }

   public boolean searchMovedStructure(class_1937 level, class_2338 pos) throws AssemblyException {
      addInitialHoneyGlue(level, this, this.anchor, pos, this.ignoreEnclosingGlue);
      Queue<class_2338> frontier = new UniqueLinkedList();
      Set<class_2338> visited = new HashSet<>();
      Set<class_2338> immutableVisited = Collections.unmodifiableSet(visited);
      if (!BlockMovementChecks.isBrittle(level.method_8320(pos))) {
         frontier.add(pos);
      }

      int maxBlocksMoved = (Integer)SimConfigService.INSTANCE.server().assembly.maxBlocksMoved.get();

      for (int limit = maxBlocksMoved; limit > 0; limit--) {
         if (frontier.isEmpty()) {
            return true;
         }

         if (!this.moveBlock(level, frontier, visited, immutableVisited)) {
            return false;
         }
      }

      throw SimAssemblyException.structureTooLarge();
   }

   protected static void addInitialHoneyGlue(
      class_1937 level, SimAssemblyContraption contraption, class_2338 anchor, class_2338 pos, boolean ignoreEnclosingGlue
   ) {
      int honeyGlueRange = (Integer)SimConfigService.INSTANCE.server().assembly.honeyGlueRange.get();

      for (HoneyGlueEntity honeyGlueEntity : level.method_18467(HoneyGlueEntity.class, SuperGlueEntity.span(pos, pos).method_1014(honeyGlueRange))) {
         if (anchor != null
            ? (!ignoreEnclosingGlue || !honeyGlueEntity.contains(anchor)) && (honeyGlueEntity.contains(pos) || honeyGlueEntity.contains(anchor))
            : honeyGlueEntity.contains(pos)) {
            contraption.honeyGlueCache.add(honeyGlueEntity);
         }
      }
   }

   protected boolean moveBlock(class_1937 world, Queue<class_2338> frontier, Set<class_2338> visited, Set<class_2338> immutableVisitedView) throws AssemblyException {
      class_2338 pos = frontier.poll();
      if (pos == null) {
         return false;
      } else {
         visited.add(pos);
         if (world.method_31606(pos)) {
            return true;
         } else if (!world.method_8477(pos)) {
            throw AssemblyException.unloadedChunk(pos);
         } else if (this.isAnchoringBlockAt(pos)) {
            return true;
         } else {
            class_2680 state = world.method_8320(pos);
            if (state.method_26215()) {
               return true;
            } else if (!this.movementAllowed(state, world, pos)) {
               throw AssemblyException.unmovableBlock(pos, state);
            } else if (state.method_26204() instanceof AbstractChassisBlock && !this.moveChassis(world, pos, null, frontier, visited)) {
               return false;
            } else {
               if (SimBlocks.SWIVEL_BEARING.has(state)) {
                  this.moveSwivelBearing(world, pos, frontier, visited, state);
               }

               if (world.method_8321(pos) instanceof ChainConveyorBlockEntity ccbe) {
                  ccbe.notifyConnectedToValidate();
               }

               if (state.method_28498(class_2281.field_10770)
                  && state.method_28498(class_2281.field_10768)
                  && state.method_11654(class_2281.field_10770) != class_2745.field_12569) {
                  class_2350 offset = class_2281.method_9758(state);
                  class_2338 attached = pos.method_10093(offset);
                  if (!visited.contains(attached)) {
                     frontier.add(attached);
                  }
               }

               if (state.method_26204() instanceof AbstractBogeyBlock<?> bogey) {
                  for (class_2350 d : bogey.getStickySurfaces(world, pos, state)) {
                     if (!visited.contains(pos.method_10093(d))) {
                        frontier.add(pos.method_10093(d));
                     }
                  }
               }

               class_2338 posDown = pos.method_10074();
               class_2680 stateBelow = world.method_8320(posDown);
               if (!visited.contains(posDown) && AllBlocks.CART_ASSEMBLER.has(stateBelow)) {
                  frontier.add(posDown);
               }

               SimBlockMovementChecks.addAdditionalBlocks(state, world, pos, frontier, immutableVisitedView);

               for (class_2338 offsetDirection : DIRECTION_OFFSETS) {
                  int absTotal = Math.abs(offsetDirection.method_10263()) + Math.abs(offsetDirection.method_10264()) + Math.abs(offsetDirection.method_10260());
                  class_2350 offsetDirectionNullable = absTotal == 1
                     ? class_2350.method_50026(offsetDirection.method_10263(), offsetDirection.method_10264(), offsetDirection.method_10260())
                     : null;
                  class_2338 offsetPos = pos.method_10081(offsetDirection);
                  class_2680 blockState = world.method_8320(offsetPos);
                  if (!this.isAnchoringBlockAt(offsetPos) && this.movementAllowed(blockState, world, offsetPos)) {
                     boolean wasVisited = visited.contains(offsetPos);
                     boolean faceHasGlue = this.checkAndCacheGlue(world, pos, offsetDirection);
                     boolean blockAttachedTowardsFace = offsetDirectionNullable != null
                        && BlockMovementChecks.isBlockAttachedTowards(blockState, world, offsetPos, offsetDirectionNullable.method_10153());
                     blockAttachedTowardsFace |= SimBlockMovementChecks.checkIsBlockAttachedTowards(
                        blockState, world, offsetPos, offsetDirection.method_35830(-1)
                     );
                     boolean brittle = BlockMovementChecks.isBrittle(blockState);
                     boolean canStick = !brittle
                        && SimAssemblyService.INSTANCE.canStickTo(state, blockState)
                        && SimAssemblyService.INSTANCE.canStickTo(blockState, state);
                     if (canStick) {
                        if (state.method_26223() == class_3619.field_15970 || blockState.method_26223() == class_3619.field_15970) {
                           canStick = false;
                        }

                        if (offsetDirectionNullable != null) {
                           if (BlockMovementChecks.isNotSupportive(state, offsetDirectionNullable)) {
                              canStick = false;
                           }

                           if (BlockMovementChecks.isNotSupportive(blockState, offsetDirectionNullable.method_10153())) {
                              canStick = false;
                           }
                        }
                     }

                     if (!wasVisited && (canStick || blockAttachedTowardsFace || faceHasGlue)) {
                        frontier.add(offsetPos);
                     }
                  }
               }

               this.blocks.add(pos);
               if (this.blocks.size() <= (Integer)SimConfigService.INSTANCE.server().assembly.maxBlocksMoved.get()) {
                  return true;
               } else {
                  throw SimAssemblyException.structureTooLarge();
               }
            }
         }
      }
   }

   private void moveSwivelBearing(class_1937 level, class_2338 pos, Queue<class_2338> frontier, Set<class_2338> visited, class_2680 state) {
      class_2350 facing = (class_2350)state.method_11654(SwivelBearingBlock.FACING);
      class_2338 attachPos = pos.method_10093(facing);
      addInitialHoneyGlue(level, this, pos, attachPos, true);
      frontier.add(attachPos);
   }

   protected void movePistonHead(class_1937 world, class_2338 pos, Queue<class_2338> frontier, Set<class_2338> visited, class_2680 state) {
      class_2350 direction = (class_2350)state.method_11654(MechanicalPistonHeadBlock.field_10927);
      class_2338 offset = pos.method_10093(direction.method_10153());
      if (!visited.contains(offset)) {
         class_2680 blockState = world.method_8320(offset);
         if (MechanicalPistonBlock.isExtensionPole(blockState)
            && ((class_2350)blockState.method_11654(PistonExtensionPoleBlock.field_10927)).method_10166() == direction.method_10166()) {
            frontier.add(offset);
         }

         if (blockState.method_26204() instanceof MechanicalPistonBlock) {
            class_2350 pistonFacing = (class_2350)blockState.method_11654(MechanicalPistonBlock.FACING);
            if (pistonFacing == direction && blockState.method_11654(MechanicalPistonBlock.STATE) == PistonState.EXTENDED) {
               frontier.add(offset);
            }
         }
      }

      if (state.method_11654(MechanicalPistonHeadBlock.TYPE) == class_2764.field_12634) {
         class_2338 attached = pos.method_10093(direction);
         if (!visited.contains(attached)) {
            frontier.add(attached);
         }
      }
   }

   protected void movePistonPole(class_1937 world, class_2338 pos, Queue<class_2338> frontier, Set<class_2338> visited, class_2680 state) {
      for (class_2350 d : Iterate.directionsInAxis(((class_2350)state.method_11654(PistonExtensionPoleBlock.field_10927)).method_10166())) {
         class_2338 offset = pos.method_10093(d);
         if (!visited.contains(offset)) {
            class_2680 blockState = world.method_8320(offset);
            if (MechanicalPistonBlock.isExtensionPole(blockState)
               && ((class_2350)blockState.method_11654(PistonExtensionPoleBlock.field_10927)).method_10166() == d.method_10166()) {
               frontier.add(offset);
            }

            if (MechanicalPistonBlock.isPistonHead(blockState)
               && ((class_2350)blockState.method_11654(MechanicalPistonHeadBlock.field_10927)).method_10166() == d.method_10166()) {
               frontier.add(offset);
            }

            if (blockState.method_26204() instanceof MechanicalPistonBlock) {
               class_2350 pistonFacing = (class_2350)blockState.method_11654(MechanicalPistonBlock.FACING);
               if (pistonFacing == d || pistonFacing == d.method_10153() && blockState.method_11654(MechanicalPistonBlock.STATE) == PistonState.EXTENDED) {
                  frontier.add(offset);
               }
            }
         }
      }
   }

   protected void moveGantryPinion(class_1937 world, class_2338 pos, Queue<class_2338> frontier, Set<class_2338> visited, class_2680 state) {
      class_2338 offset = pos.method_10093((class_2350)state.method_11654(GantryCarriageBlock.FACING));
      if (!visited.contains(offset)) {
         frontier.add(offset);
      }

      class_2351 rotationAxis = ((IRotate)state.method_26204()).getRotationAxis(state);

      for (class_2350 d : Iterate.directionsInAxis(rotationAxis)) {
         offset = pos.method_10093(d);
         class_2680 offsetState = world.method_8320(offset);
         if (AllBlocks.GANTRY_SHAFT.has(offsetState)
            && ((class_2350)offsetState.method_11654(GantryShaftBlock.FACING)).method_10166() == d.method_10166()
            && !visited.contains(offset)) {
            frontier.add(offset);
         }
      }
   }

   protected void moveGantryShaft(class_1937 world, class_2338 pos, Queue<class_2338> frontier, Set<class_2338> visited, class_2680 state) {
      for (class_2350 d : Iterate.directions) {
         class_2338 offset = pos.method_10093(d);
         if (!visited.contains(offset)) {
            class_2680 offsetState = world.method_8320(offset);
            class_2350 facing = (class_2350)state.method_11654(GantryShaftBlock.FACING);
            if (d.method_10166() == facing.method_10166()
               && AllBlocks.GANTRY_SHAFT.has(offsetState)
               && offsetState.method_11654(GantryShaftBlock.FACING) == facing) {
               frontier.add(offset);
            } else if (AllBlocks.GANTRY_CARRIAGE.has(offsetState) && offsetState.method_11654(GantryCarriageBlock.FACING) == d) {
               frontier.add(offset);
            }
         }
      }
   }

   private boolean moveMechanicalPiston(class_1937 world, class_2338 pos, Queue<class_2338> frontier, Set<class_2338> visited, class_2680 state) throws AssemblyException {
      class_2350 direction = (class_2350)state.method_11654(MechanicalPistonBlock.FACING);
      PistonState pistonState = (PistonState)state.method_11654(MechanicalPistonBlock.STATE);
      if (pistonState == PistonState.MOVING) {
         return false;
      } else {
         class_2338 offset = pos.method_10093(direction.method_10153());
         if (!visited.contains(offset)) {
            class_2680 poleState = world.method_8320(offset);
            if (AllBlocks.PISTON_EXTENSION_POLE.has(poleState)
               && ((class_2350)poleState.method_11654(PistonExtensionPoleBlock.field_10927)).method_10166() == direction.method_10166()) {
               frontier.add(offset);
            }
         }

         if (pistonState == PistonState.EXTENDED || MechanicalPistonBlock.isStickyPiston(state)) {
            offset = pos.method_10093(direction);
            if (!visited.contains(offset)) {
               frontier.add(offset);
            }
         }

         return true;
      }
   }

   private boolean moveChassis(class_1937 world, class_2338 pos, class_2350 movementDirection, Queue<class_2338> frontier, Set<class_2338> visited) {
      if (world.method_8321(pos) instanceof ChassisBlockEntity chassis) {
         chassis.addAttachedChasses(frontier, visited);
         List<class_2338> includedBlockPositions = chassis.getIncludedBlockPositions(movementDirection, false);
         if (includedBlockPositions == null) {
            return false;
         } else {
            for (class_2338 blockPos : includedBlockPositions) {
               if (!visited.contains(blockPos)) {
                  frontier.add(blockPos);
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   protected boolean movementAllowed(class_2680 state, class_1937 world, class_2338 pos) {
      return state.method_26214(world, pos) != -1.0F && !state.method_26164(SimTags.Blocks.NON_MOVABLE);
   }

   protected boolean isAnchoringBlockAt(class_2338 pos) {
      return pos.equals(this.anchor);
   }

   public Collection<SuperGlueEntity> getGlues() {
      return this.glueCache;
   }

   public Collection<HoneyGlueEntity> getHoneyGlues() {
      return this.honeyGlueCache;
   }

   public Collection<class_2338> getBlocks() {
      return this.blocks;
   }
}
