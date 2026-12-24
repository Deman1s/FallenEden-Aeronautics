package dev.eriksonn.aeronautics.content.blocks.hot_air.envelope;

import com.simibubi.create.api.schematic.requirement.SpecialBlockItemRequirement;
import com.simibubi.create.content.decoration.encasing.CasingBlock;
import com.simibubi.create.content.kinetics.base.RotatedPillarKineticBlock;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import com.simibubi.create.content.schematics.requirement.ItemRequirement.ItemUseType;
import com.simibubi.create.foundation.utility.BlockHelper;
import dev.eriksonn.aeronautics.index.AeroBlocks;
import dev.simulated_team.simulated.service.SimItemService;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.List;
import java.util.Set;
import net.createmod.catnip.data.Iterate;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1767;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;

public class EnvelopeBlock extends CasingBlock implements Envelope, SpecialBlockItemRequirement {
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
   protected final class_1767 color;

   public EnvelopeBlock(class_2251 properties, class_1767 color) {
      super(properties);
      this.color = color;
   }

   protected static void applyDye(class_2680 state, class_1937 level, class_2338 pos, class_1767 color) {
      class_2680 newEnvelopeState = BlockHelper.copyProperties(state, AeroBlocks.DYED_ENVELOPE_BLOCKS.get(color).getDefaultState());
      class_2680 newEncasedEnvelopeState = BlockHelper.copyProperties(state, AeroBlocks.ENVELOPE_ENCASED_SHAFTS.get(color).getDefaultState());
      if (!selfDye(level, pos, state, color)) {
         boolean hasDyed = false;

         for (class_2350 d : Iterate.directions) {
            class_2338 offset = pos.method_10093(d);
            class_2680 adjacentState = level.method_8320(offset);
            if (selfDye(level, offset, adjacentState, color)) {
               hasDyed = true;
            }
         }

         if (!hasDyed) {
            List<class_2338> frontier = new ObjectArrayList();
            frontier.add(pos);
            Set<class_2338> visited = new ObjectOpenHashSet();
            float timeout = 125.0F;

            while (!frontier.isEmpty() && !(timeout-- < 0.0F)) {
               class_2338 currentPos = frontier.removeFirst();
               visited.add(currentPos);

               for (class_2338 dx : DIRECTION_OFFSETS) {
                  class_2338 offsetPos = currentPos.method_10081(dx);
                  if (!visited.contains(offsetPos)) {
                     class_2680 adjacentState = level.method_8320(offsetPos);
                     if (multiDye(level, offsetPos, adjacentState, newEnvelopeState) || multiDye(level, offsetPos, adjacentState, newEncasedEnvelopeState)) {
                        frontier.add(offsetPos);
                        visited.add(offsetPos);
                     }
                  }
               }
            }
         }
      }
   }

   static boolean selfDye(class_1937 level, class_2338 pos, class_2680 state, class_1767 color) {
      if (state.method_26204() instanceof EnvelopeBlock eb && eb.getColor() != color) {
         level.method_8501(pos, AeroBlocks.DYED_ENVELOPE_BLOCKS.get(color).getDefaultState());
         return true;
      } else if (state.method_26204() instanceof EnvelopeEncasedShaftBlock eb && eb.getColor() != color) {
         class_2351 axis = eb.getRotationAxis(state);
         level.method_8501(pos, (class_2680)AeroBlocks.ENVELOPE_ENCASED_SHAFTS.get(color).getDefaultState().method_11657(RotatedPillarKineticBlock.AXIS, axis));
         return true;
      } else {
         return false;
      }
   }

   static boolean multiDye(class_1937 Level, class_2338 pos, class_2680 state, class_2680 newState) {
      if (state.method_26204() instanceof EnvelopeBlock && newState.method_26204() instanceof EnvelopeBlock) {
         if (state != newState) {
            Level.method_8501(pos, newState);
         }

         return true;
      } else if (state.method_26204() instanceof EnvelopeEncasedShaftBlock && newState.method_26204() instanceof EnvelopeEncasedShaftBlock) {
         if (state != newState) {
            class_2351 axis = (class_2351)state.method_11654(RotatedPillarKineticBlock.AXIS);
            Level.method_8501(pos, (class_2680)newState.method_11657(RotatedPillarKineticBlock.AXIS, axis));
         }

         return true;
      } else {
         return false;
      }
   }

   protected int method_9505(class_2680 state, class_1922 level, class_2338 pos) {
      return 1;
   }

   protected class_9062 method_55765(
      class_1799 itemStack,
      class_2680 blockState,
      class_1937 level,
      class_2338 blockPos,
      class_1657 player,
      class_1268 interactionHand,
      class_3965 blockHitResult
   ) {
      class_1767 color = SimItemService.getDyeColor(itemStack);
      if (color != null) {
         if (!level.method_8608()) {
            level.method_8396(null, blockPos, class_3417.field_28391, class_3419.field_15245, 1.0F, 1.1F - level.field_9229.method_43057() * 0.2F);
         }

         applyDye(blockState, level, blockPos, color);
         return class_9062.field_47728;
      } else {
         return class_9062.field_47731;
      }
   }

   public class_1799 method_9574(class_4538 levelReader, class_2338 blockPos, class_2680 blockState) {
      return AeroBlocks.DYED_ENVELOPE_BLOCKS.get(this.color).asStack();
   }

   @Override
   public class_1767 getColor() {
      return this.color;
   }

   public void method_9554(class_1937 pLevel, class_2680 pState, class_2338 pPos, class_1297 pEntity, float pFallDistance) {
      if (pEntity.method_21750()) {
         super.method_9554(pLevel, pState, pPos, pEntity, pFallDistance);
      } else {
         pEntity.method_5747(pFallDistance, 0.0F, pLevel.method_48963().method_48827());
      }
   }

   public void method_9502(class_1922 pLevel, class_1297 pEntity) {
      if (pEntity.method_21750()) {
         super.method_9502(pLevel, pEntity);
      } else {
         this.bounceUp(pEntity);
      }
   }

   private void bounceUp(class_1297 entity) {
      class_243 vec3 = entity.method_18798();
      if (vec3.field_1351 < 0.0) {
         double scale = 0.65 * (entity instanceof class_1309 ? 1.0 : 0.8);
         entity.method_18800(vec3.field_1352, -vec3.field_1351 * scale, vec3.field_1350);
      }
   }

   public ItemRequirement getRequiredItems(class_2680 state, @Nullable class_2586 blockEntity) {
      class_1799 stack = AeroBlocks.WHITE_ENVELOPE_BLOCK.asStack();
      return new ItemRequirement(ItemUseType.CONSUME, stack);
   }
}
