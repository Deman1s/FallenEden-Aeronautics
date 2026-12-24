package dev.simulated_team.simulated.index;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.api.contraption.BlockMovementChecks;
import com.simibubi.create.api.contraption.BlockMovementChecks.CheckResult;
import com.simibubi.create.content.contraptions.bearing.BearingBlock;
import com.simibubi.create.content.contraptions.bearing.SailBlock;
import com.simibubi.create.content.contraptions.bearing.WindmillBearingBlock;
import com.simibubi.create.content.contraptions.bearing.WindmillBearingBlockEntity;
import com.simibubi.create.content.contraptions.chassis.StickerBlock;
import com.simibubi.create.content.contraptions.gantry.GantryCarriageBlock;
import com.simibubi.create.content.contraptions.piston.MechanicalPistonBlock;
import com.simibubi.create.content.contraptions.piston.MechanicalPistonHeadBlock;
import com.simibubi.create.content.contraptions.piston.PistonExtensionPoleBlock;
import com.simibubi.create.content.contraptions.piston.MechanicalPistonBlock.PistonState;
import com.simibubi.create.content.contraptions.pulley.PulleyBlock;
import com.simibubi.create.content.contraptions.pulley.PulleyBlock.MagnetBlock;
import com.simibubi.create.content.contraptions.pulley.PulleyBlock.RopeBlock;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.belt.BeltBlock;
import com.simibubi.create.content.kinetics.gantry.GantryShaftBlock;
import com.simibubi.create.infrastructure.config.AllConfigs;
import dev.simulated_team.simulated.content.blocks.spring.SpringBlock;
import dev.simulated_team.simulated.content.blocks.symmetric_sail.SymmetricSailBlock;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import net.createmod.catnip.data.Iterate;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2764;
import net.minecraft.class_2350.class_2351;
import org.jetbrains.annotations.ApiStatus.Internal;

public class SimBlockMovementChecks {
   private static final List<class_2338> TEMP_DEFAULT_POSITIONS = new ArrayList<>();
   private static final ObjectList<SimBlockMovementChecks.AdditionalBlocks> ADDITIONAL_BLOCK_REGISTRATIONS = new ObjectArrayList();
   private static final ObjectList<SimBlockMovementChecks.AttachedCheck> ATTACHED_CHECKS = new ObjectArrayList();

   private static CheckResult registerDefaultBlockAttachedTowards(class_2680 state, class_1937 world, class_2338 pos, class_2350 direction) {
      class_2248 block = state.method_26204();
      class_2680 relativeState = world.method_8320(pos.method_10093(direction));
      class_2248 relativeBlock = relativeState.method_26204();
      Objects.requireNonNull(block);

      return switch (block) {
         case SymmetricSailBlock ignored when relativeBlock instanceof SailBlock -> CheckResult.FAIL;
         case SailBlock ignoredx when relativeBlock instanceof SymmetricSailBlock -> CheckResult.FAIL;
         case SymmetricSailBlock ignoredxx -> direction.method_10166() == state.method_11654(SymmetricSailBlock.field_11459)
            ? CheckResult.FAIL
            : CheckResult.SUCCESS;
         case SpringBlock ignoredxxx -> direction.method_10153() == state.method_11654(SpringBlock.field_10927) ? CheckResult.SUCCESS : CheckResult.FAIL;
         default -> CheckResult.PASS;
      };
   }

   private static synchronized Iterable<class_2338> registerDefaultAdditionalBlocks(class_2680 state, class_1937 level, class_2338 pos, Set<class_2338> visited) {
      TEMP_DEFAULT_POSITIONS.clear();
      class_2248 block = state.method_26204();
      switch (block) {
         case BeltBlock ignored:
            class_2338 nextPos = BeltBlock.nextSegmentPosition(state, pos, true);
            if (nextPos != null && !visited.contains(nextPos)) {
               TEMP_DEFAULT_POSITIONS.add(nextPos);
            }

            class_2338 prevPos = BeltBlock.nextSegmentPosition(state, pos, false);
            if (prevPos != null && !visited.contains(prevPos)) {
               TEMP_DEFAULT_POSITIONS.add(prevPos);
            }
            break;
         case PulleyBlock ignoredx:
            int limit = (Integer)AllConfigs.server().kinetics.maxRopeLength.get();
            class_2338 ropePos = pos;

            while (limit-- >= 0) {
               ropePos = ropePos.method_10074();
               if (!level.method_8477(ropePos)) {
                  return TEMP_DEFAULT_POSITIONS;
               }

               class_2680 ropeState = level.method_8320(ropePos);
               class_2248 ropeBlock = ropeState.method_26204();
               if (!(ropeBlock instanceof RopeBlock) && !(ropeBlock instanceof MagnetBlock)) {
                  if (!visited.contains(ropePos)) {
                     TEMP_DEFAULT_POSITIONS.add(ropePos);
                  }

                  return TEMP_DEFAULT_POSITIONS;
               }

               if (!visited.contains(ropePos)) {
                  TEMP_DEFAULT_POSITIONS.add(ropePos);
               }
            }
            break;
         case WindmillBearingBlock ignoredxx:
            if (level.method_8321(pos) instanceof WindmillBearingBlockEntity wwbe) {
               wwbe.disassembleForMovement();
            }

            class_2338 relativex = pos.method_10093((class_2350)state.method_11654(BearingBlock.FACING));
            if (!visited.contains(relativex)) {
               TEMP_DEFAULT_POSITIONS.add(relativex);
            }
            break;
         case BearingBlock ignoredxxx:
            class_2338 relative = pos.method_10093((class_2350)state.method_11654(BearingBlock.FACING));
            if (!visited.contains(relative)) {
               TEMP_DEFAULT_POSITIONS.add(relative);
            }
            break;
         case MechanicalPistonBlock ignoredxxxx:
            PistonState s = (PistonState)state.method_11654(MechanicalPistonBlock.STATE);
            if (s != PistonState.MOVING) {
               class_2350 dir = (class_2350)state.method_11654(MechanicalPistonBlock.FACING);
               class_2338 reverseOffset = pos.method_10093(dir.method_10153());
               if (!visited.contains(reverseOffset)) {
                  class_2680 poleState = level.method_8320(reverseOffset);
                  if (poleState.method_26204() instanceof PistonExtensionPoleBlock
                     && ((class_2350)poleState.method_11654(PistonExtensionPoleBlock.field_10927)).method_10166() == dir.method_10166()) {
                     TEMP_DEFAULT_POSITIONS.add(reverseOffset);
                  }
               }

               if (s == PistonState.EXTENDED || MechanicalPistonBlock.isStickyPiston(state)) {
                  reverseOffset = pos.method_10093(dir);
                  if (!visited.contains(reverseOffset)) {
                     TEMP_DEFAULT_POSITIONS.add(reverseOffset);
                  }
               }
            }
            break;
         case PistonExtensionPoleBlock ignoredxxxxx:
            for (class_2350 dxx : Iterate.directionsInAxis(((class_2350)state.method_11654(PistonExtensionPoleBlock.field_10927)).method_10166())) {
               class_2338 offsetx = pos.method_10093(dxx);
               if (!visited.contains(offsetx)) {
                  class_2680 blockStatex = level.method_8320(offsetx);
                  if (MechanicalPistonBlock.isExtensionPole(blockStatex)
                     && ((class_2350)blockStatex.method_11654(PistonExtensionPoleBlock.field_10927)).method_10166() == dxx.method_10166()) {
                     TEMP_DEFAULT_POSITIONS.add(offsetx);
                  }

                  if (MechanicalPistonBlock.isPistonHead(blockStatex)
                     && ((class_2350)blockStatex.method_11654(MechanicalPistonHeadBlock.field_10927)).method_10166() == dxx.method_10166()) {
                     TEMP_DEFAULT_POSITIONS.add(offsetx);
                  }

                  if (blockStatex.method_26204() instanceof MechanicalPistonBlock) {
                     class_2350 pistonFacing = (class_2350)blockStatex.method_11654(MechanicalPistonBlock.FACING);
                     if (pistonFacing == dxx
                        || pistonFacing == dxx.method_10153() && blockStatex.method_11654(MechanicalPistonBlock.STATE) == PistonState.EXTENDED) {
                        TEMP_DEFAULT_POSITIONS.add(offsetx);
                     }
                  }
               }
            }
            break;
         case MechanicalPistonHeadBlock ignore:
            class_2350 direction = (class_2350)state.method_11654(MechanicalPistonHeadBlock.field_10927);
            class_2338 offset = pos.method_10093(direction.method_10153());
            if (!visited.contains(offset)) {
               class_2680 blockState = level.method_8320(offset);
               if (MechanicalPistonBlock.isExtensionPole(blockState)
                  && ((class_2350)blockState.method_11654(PistonExtensionPoleBlock.field_10927)).method_10166() == direction.method_10166()) {
                  TEMP_DEFAULT_POSITIONS.add(offset);
               }

               if (blockState.method_26204() instanceof MechanicalPistonBlock) {
                  class_2350 pistonFacing = (class_2350)blockState.method_11654(MechanicalPistonBlock.FACING);
                  if (pistonFacing == direction && blockState.method_11654(MechanicalPistonBlock.STATE) == PistonState.EXTENDED) {
                     TEMP_DEFAULT_POSITIONS.add(offset);
                  }
               }
            }

            if (state.method_11654(MechanicalPistonHeadBlock.TYPE) == class_2764.field_12634) {
               class_2338 attached = pos.method_10093(direction);
               if (!visited.contains(attached)) {
                  TEMP_DEFAULT_POSITIONS.add(attached);
               }
            }
            break;
         case GantryCarriageBlock ignoredxxxxxx:
            class_2338 carriageOffset = pos.method_10093((class_2350)state.method_11654(GantryCarriageBlock.FACING));
            if (!visited.contains(carriageOffset)) {
               TEMP_DEFAULT_POSITIONS.add(carriageOffset);
            }

            class_2351 rotationAxis = ((IRotate)state.method_26204()).getRotationAxis(state);

            for (class_2350 dx : Iterate.directionsInAxis(rotationAxis)) {
               class_2338 shaftOffset = pos.method_10093(dx);
               class_2680 offsetState = level.method_8320(shaftOffset);
               if (AllBlocks.GANTRY_SHAFT.has(offsetState)
                  && ((class_2350)offsetState.method_11654(GantryShaftBlock.FACING)).method_10166() == dx.method_10166()
                  && !visited.contains(shaftOffset)) {
                  TEMP_DEFAULT_POSITIONS.add(shaftOffset);
               }
            }
            break;
         case GantryShaftBlock ignoredxxxxxxx:
            for (class_2350 d : Iterate.directions) {
               class_2338 shaftOffset = pos.method_10093(d);
               if (!visited.contains(shaftOffset)) {
                  class_2680 offsetState = level.method_8320(shaftOffset);
                  class_2350 facing = (class_2350)state.method_11654(GantryShaftBlock.FACING);
                  if (d.method_10166() == facing.method_10166()
                     && AllBlocks.GANTRY_SHAFT.has(offsetState)
                     && offsetState.method_11654(GantryShaftBlock.FACING) == facing) {
                     TEMP_DEFAULT_POSITIONS.add(shaftOffset);
                  } else if (AllBlocks.GANTRY_CARRIAGE.has(offsetState) && offsetState.method_11654(GantryCarriageBlock.FACING) == d) {
                     TEMP_DEFAULT_POSITIONS.add(shaftOffset);
                  }
               }
            }
            break;
         case StickerBlock ignoredxxxxxxxx:
            if ((Boolean)state.method_11654(StickerBlock.EXTENDED)) {
               class_2350 stickerOffset = (class_2350)state.method_11654(StickerBlock.field_10927);
               class_2338 attached = pos.method_10093(stickerOffset);
               if (!visited.contains(attached) && !BlockMovementChecks.isNotSupportive(level.method_8320(attached), stickerOffset.method_10153())) {
                  TEMP_DEFAULT_POSITIONS.add(attached);
               }
            }
            break;
         default:
      }

      return TEMP_DEFAULT_POSITIONS;
   }

   public static void addAdditionalBlocks(class_2680 state, class_1937 world, class_2338 pos, Queue<class_2338> frontier, Set<class_2338> visited) {
      ObjectListIterator var5 = ADDITIONAL_BLOCK_REGISTRATIONS.iterator();

      while (var5.hasNext()) {
         SimBlockMovementChecks.AdditionalBlocks additional = (SimBlockMovementChecks.AdditionalBlocks)var5.next();
         additional.addAdditionalBlocks(state, world, pos, visited).forEach(frontier::add);
      }
   }

   public static boolean checkIsBlockAttachedTowards(class_2680 state, class_1937 world, class_2338 pos, class_2338 direction) {
      ObjectListIterator var4 = ATTACHED_CHECKS.iterator();

      while (var4.hasNext()) {
         SimBlockMovementChecks.AttachedCheck check = (SimBlockMovementChecks.AttachedCheck)var4.next();
         CheckResult result = check.isBlockAttachedTowards(state, world, pos, direction);
         if (result != CheckResult.PASS) {
            return Boolean.valueOf(result.toBoolean());
         }
      }

      return false;
   }

   @Internal
   public static void register() {
      BlockMovementChecks.registerAttachedCheck(SimBlockMovementChecks::registerDefaultBlockAttachedTowards);
      registerAdditionalBlocks(SimBlockMovementChecks::registerDefaultAdditionalBlocks);
   }

   public static synchronized void registerAttachedCheck(SimBlockMovementChecks.AttachedCheck check) {
      ATTACHED_CHECKS.addFirst(check);
   }

   public static synchronized void registerAdditionalBlocks(SimBlockMovementChecks.AdditionalBlocks additionalBlocks) {
      ADDITIONAL_BLOCK_REGISTRATIONS.addFirst(additionalBlocks);
   }

   @FunctionalInterface
   public interface AdditionalBlocks {
      Iterable<class_2338> addAdditionalBlocks(class_2680 var1, class_1937 var2, class_2338 var3, Set<class_2338> var4);
   }

   @FunctionalInterface
   public interface AttachedCheck {
      CheckResult isBlockAttachedTowards(class_2680 var1, class_1937 var2, class_2338 var3, class_2338 var4);
   }
}
