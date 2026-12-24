package dev.simulated_team.simulated.content.blocks.symmetric_sail;

import com.simibubi.create.api.schematic.requirement.SpecialBlockItemRequirement;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import com.simibubi.create.content.schematics.requirement.ItemRequirement.ItemUseType;
import com.simibubi.create.foundation.utility.BlockHelper;
import dev.ryanhcode.sable.api.block.BlockSubLevelLiftProvider;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.service.SimItemService;
import dev.simulated_team.simulated.util.placement_helpers.SymmetricSailPlacementHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.createmod.catnip.data.Iterate;
import net.createmod.catnip.placement.IPlacementHelper;
import net.createmod.catnip.placement.PlacementHelpers;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1767;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2465;
import net.minecraft.class_2586;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.NotNull;

public class SymmetricSailBlock extends class_2465 implements IWrenchable, BlockSubLevelLiftProvider, SpecialBlockItemRequirement {
   private static final int placementHelperId = PlacementHelpers.register(
      new SymmetricSailPlacementHelper(SymmetricSailBlock::checkItem, SymmetricSailBlock::checkState)
   );
   protected final class_1767 color;

   public SymmetricSailBlock(class_2251 properties, class_1767 color) {
      super(properties);
      this.color = color;
   }

   private static boolean checkItem(class_1799 i) {
      return i.method_7909() instanceof class_1747 bi && bi.method_7711() instanceof SymmetricSailBlock;
   }

   private static boolean checkState(class_2680 state) {
      return state.method_26204() instanceof SymmetricSailBlock;
   }

   public static SymmetricSailBlock withCanvas(class_2251 properties, class_1767 color) {
      return new SymmetricSailBlock(properties, color);
   }

   public void applyDye(class_2680 state, class_1937 world, class_2338 pos, class_243 hit, @Nullable class_1767 color) {
      class_2680 newState = SimBlocks.DYED_SYMMETRIC_SAILS.get(color).getDefaultState();
      newState = BlockHelper.copyProperties(state, newState);
      if (state != newState) {
         world.method_8501(pos, newState);
      } else {
         for (class_2350 d : IPlacementHelper.orderedByDistanceExceptAxis(pos, hit, (class_2351)state.method_11654(field_11459))) {
            class_2338 offset = pos.method_10093(d);
            class_2680 adjacentState = world.method_8320(offset);
            class_2248 block = adjacentState.method_26204();
            if (block instanceof SymmetricSailBlock && state.method_11654(field_11459) == adjacentState.method_11654(field_11459) && state != adjacentState) {
               world.method_8501(offset, newState);
               return;
            }
         }

         List<class_2338> frontier = new ArrayList<>();
         frontier.add(pos);
         Set<class_2338> visited = new HashSet<>();
         int timeout = 100;

         while (!frontier.isEmpty() && timeout-- >= 0) {
            class_2338 currentPos = frontier.removeFirst();
            visited.add(currentPos);

            for (class_2350 dx : Iterate.directions) {
               if (dx.method_10166() != state.method_11654(field_11459)) {
                  class_2338 offset = currentPos.method_10093(dx);
                  if (!visited.contains(offset)) {
                     class_2680 adjacentState = world.method_8320(offset);
                     class_2248 block = adjacentState.method_26204();
                     if (block instanceof SymmetricSailBlock && adjacentState.method_11654(field_11459) == state.method_11654(field_11459)) {
                        if (state != adjacentState) {
                           world.method_8501(offset, newState);
                        }

                        frontier.add(offset);
                        visited.add(offset);
                     }
                  }
               }
            }
         }
      }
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
      class_1799 heldItem = player.method_5998(class_1268.field_5808);
      class_1767 color = SimItemService.getDyeColor(heldItem);
      if (color != null) {
         if (!level.field_9236) {
            level.method_8396(null, blockPos, class_3417.field_28391, class_3419.field_15245, 1.0F, 1.1F - level.field_9229.method_43057() * 0.2F);
         }

         this.applyDye(blockState, level, blockPos, blockHitResult.method_17784(), color);
         return class_9062.field_47728;
      } else {
         IPlacementHelper placementHelper = PlacementHelpers.get(placementHelperId);
         if (placementHelper.matchesItem(heldItem)) {
            placementHelper.getOffset(player, level, blockState, blockPos, blockHitResult)
               .placeInWorld(level, (class_1747)heldItem.method_7909(), player, interactionHand, blockHitResult);
            return class_9062.field_47728;
         } else {
            return class_9062.field_47731;
         }
      }
   }

   public class_1767 getColor() {
      return this.color;
   }

   public class_2680 method_9605(class_1750 pContext) {
      return (class_2680)this.method_9564().method_11657(field_11459, pContext.method_7715().method_10166());
   }

   public class_265 method_9530(class_2680 pState, class_1922 pLevel, class_2338 pPos, class_3726 ctx) {
      return SimBlockShapes.SYMMETRIC_SAIL.get((class_2351)pState.method_11654(field_11459));
   }

   public void method_9554(class_1937 level, class_2680 state, class_2338 pos, class_1297 entity, float fallDistance) {
      super.method_9554(level, state, pos, entity, 0.0F);
   }

   public void method_9502(class_1922 level, class_1297 entity) {
      if (entity.method_21750()) {
         super.method_9502(level, entity);
      } else {
         this.bounce(entity);
      }
   }

   private void bounce(class_1297 pEntity) {
      class_243 Vec3 = pEntity.method_18798();
      if (Vec3.field_1351 < 0.0) {
         double d0 = pEntity instanceof class_1309 ? 1.0 : 0.8;
         pEntity.method_18800(Vec3.field_1352, -Vec3.field_1351 * 0.26F * d0, Vec3.field_1350);
      }
   }

   public float sable$getLiftScalar() {
      return 0.0F;
   }

   public float sable$getParallelDragScalar() {
      return 1.75F;
   }

   public class_1799 method_9574(class_4538 level, class_2338 pos, class_2680 state) {
      return SimBlocks.WHITE_SYMMETRIC_SAIL.asStack();
   }

   @NotNull
   public class_2350 sable$getNormal(class_2680 blockState) {
      return class_2350.method_10156(class_2352.field_11056, (class_2351)blockState.method_11654(field_11459));
   }

   public ItemRequirement getRequiredItems(class_2680 state, @org.jetbrains.annotations.Nullable class_2586 blockEntity) {
      return new ItemRequirement(ItemUseType.CONSUME, SimBlocks.WHITE_SYMMETRIC_SAIL.asStack());
   }
}
