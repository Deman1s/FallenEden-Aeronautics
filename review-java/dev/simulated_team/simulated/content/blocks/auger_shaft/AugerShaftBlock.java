package dev.simulated_team.simulated.content.blocks.auger_shaft;

import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.base.RotatedPillarKineticBlock;
import com.simibubi.create.content.logistics.chute.ChuteBlock;
import com.simibubi.create.content.logistics.funnel.AbstractFunnelBlock;
import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.placement.PoleHelper;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.index.SimSoundEvents;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import net.createmod.catnip.placement.IPlacementHelper;
import net.createmod.catnip.placement.PlacementHelpers;
import net.createmod.catnip.placement.PlacementOffset;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_156;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2487;
import net.minecraft.class_259;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2754;
import net.minecraft.class_2769;
import net.minecraft.class_3419;
import net.minecraft.class_3542;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_5455;
import net.minecraft.class_6328;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;

public class AugerShaftBlock extends RotatedPillarKineticBlock implements IBE<AugerShaftBlockEntity> {
   public static final int placementHelperId = PlacementHelpers.register(new AugerShaftBlock.PlacementHelper());
   public static final class_2754<AugerShaftBlock.BarrelSection> SECTION = class_2754.method_11850("section", AugerShaftBlock.BarrelSection.class);
   public static final class_2746 COG = class_2746.method_11825("cog");
   public static final class_2746 NORTH = class_2741.field_12489;
   public static final class_2746 EAST = class_2741.field_12487;
   public static final class_2746 SOUTH = class_2741.field_12540;
   public static final class_2746 WEST = class_2741.field_12527;
   public static final class_2746 UP = class_2741.field_12519;
   public static final class_2746 DOWN = class_2741.field_12546;
   public static final class_2746 ENCASED = class_2746.method_11825("encased");
   public static final Map<class_2350, class_2746> PROPERTY_BY_DIRECTION = ImmutableMap.copyOf(
      (Map)class_156.method_654(Maps.newEnumMap(class_2350.class), map -> {
         map.put(class_2350.field_11043, NORTH);
         map.put(class_2350.field_11034, EAST);
         map.put(class_2350.field_11035, SOUTH);
         map.put(class_2350.field_11039, WEST);
         map.put(class_2350.field_11036, UP);
         map.put(class_2350.field_11033, DOWN);
      })
   );

   public AugerShaftBlock(class_2251 properties) {
      super(properties);
      this.method_9590(
         (class_2680)((class_2680)((class_2680)((class_2680)((class_2680)((class_2680)((class_2680)((class_2680)((class_2680)super.method_9564()
                                    .method_11657(SECTION, AugerShaftBlock.BarrelSection.SINGLE))
                                 .method_11657(COG, false))
                              .method_11657(NORTH, false))
                           .method_11657(EAST, false))
                        .method_11657(SOUTH, false))
                     .method_11657(WEST, false))
                  .method_11657(UP, false))
               .method_11657(DOWN, false))
            .method_11657(ENCASED, false)
      );
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder.method_11667(new class_2769[]{SECTION, COG, NORTH, EAST, SOUTH, WEST, UP, DOWN, ENCASED}));
   }

   private boolean connects(class_2338 pos, class_2680 state, class_2338 otherPos, class_2680 otherState) {
      return otherState.method_26204() == this && otherState.method_11654(AXIS) == state.method_11654(AXIS);
   }

   protected class_9062 method_55765(
      class_1799 heldItem,
      class_2680 blockState,
      class_1937 level,
      class_2338 blockPos,
      class_1657 player,
      class_1268 interactionHand,
      class_3965 blockHitResult
   ) {
      IPlacementHelper helper = PlacementHelpers.get(placementHelperId);
      if (helper.matchesItem(heldItem)) {
         return helper.getOffset(player, level, blockState, blockPos, blockHitResult)
            .placeInWorld(level, (class_1747)heldItem.method_7909(), player, interactionHand, blockHitResult);
      } else {
         if (!(blockState.method_26204() instanceof AugerCogBlock)) {
            Boolean encased = (Boolean)blockState.method_11654(ENCASED);
            if (encased && AllItems.WRENCH.isIn(player.method_5998(interactionHand))) {
               if (level.field_9236) {
                  return class_9062.field_47728;
               }

               level.method_8501(blockPos, (class_2680)blockState.method_28493(ENCASED));
               level.method_20290(2001, blockPos, class_2248.method_9507(AllBlocks.INDUSTRIAL_IRON_BLOCK.getDefaultState()));
               return class_9062.field_47728;
            }

            if (!encased && player.method_5998(interactionHand).method_31574(AllBlocks.INDUSTRIAL_IRON_BLOCK.method_8389())) {
               if (level.field_9236) {
                  return class_9062.field_47728;
               }

               level.method_8501(blockPos, (class_2680)blockState.method_28493(ENCASED));
               level.method_8396(null, blockPos, SimSoundEvents.AUGER_SHAFT_ENCASING.event(), class_3419.field_15245, 0.5F, 1.05F);
               return class_9062.field_47728;
            }
         }

         return super.method_55765(heldItem, blockState, level, blockPos, player, interactionHand, blockHitResult);
      }
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      class_1937 level = context.method_8045();
      return level.field_9236 ? class_1269.field_5812 : this.transformAuger(state, SimBlocks.AUGER_COG.getDefaultState(), context, level);
   }

   @Nullable
   protected class_1269 transformAuger(class_2680 state, class_2680 newState, class_1838 context, class_1937 level) {
      class_5455 reg = level.method_30349();
      AugerShaftBlockEntity abe = (AugerShaftBlockEntity)this.getBlockEntity(level, context.method_8037());
      if (abe != null) {
         class_2487 tag = new class_2487();
         abe.write(tag, reg, false);
         abe.beingWrenched = true;
         KineticBlockEntity.switchToBlockState(level, context.method_8037(), (class_2680)newState.method_11657(AXIS, (class_2351)state.method_11654(AXIS)));
         AugerShaftBlockEntity newBE = (AugerShaftBlockEntity)this.getBlockEntity(level, context.method_8037());
         if (newBE != null) {
            newBE.read(tag, reg, false);
            newBE.notifyUpdate();
            ((IWrenchable)level.method_8320(context.method_8037()).method_26204()).playRotateSound(level, context.method_8037());
            return class_1269.field_5812;
         } else {
            return class_1269.field_5811;
         }
      } else {
         return class_1269.field_5811;
      }
   }

   public class_2680 method_9559(class_2680 state, class_2350 dir, class_2680 neighborState, class_1936 level, class_2338 pos, class_2338 neighborPos) {
      class_2351 axis = (class_2351)state.method_11654(AXIS);
      class_2350 directionPos = class_2350.method_10156(class_2352.field_11056, axis);
      class_2350 directionNegative = class_2350.method_10156(class_2352.field_11060, axis);
      class_2338 posPos = pos.method_10093(directionPos);
      class_2338 posNeg = pos.method_10093(directionNegative);
      class_2680 statePos = level.method_8320(posPos);
      class_2680 stateNeg = level.method_8320(posNeg);
      AugerShaftBlock.BarrelSection section = AugerShaftBlock.BarrelSection.SINGLE;
      if (this.connects(pos, state, posPos, statePos) && !this.connects(pos, state, posNeg, stateNeg)) {
         section = AugerShaftBlock.BarrelSection.END;
      } else if (!this.connects(pos, state, posPos, statePos) && this.connects(pos, state, posNeg, stateNeg)) {
         section = AugerShaftBlock.BarrelSection.FRONT;
      } else if (this.connects(pos, state, posPos, statePos) && this.connects(pos, state, posNeg, stateNeg)) {
         section = AugerShaftBlock.BarrelSection.MIDDLE;
      }

      class_2680 mutState = (class_2680)state.method_11657(SECTION, section);
      boolean isFunnel = neighborState.method_26204() instanceof AbstractFunnelBlock;
      boolean hasHorizontalFacing = neighborState.method_28498(class_2741.field_12481);
      boolean hasFacing = neighborState.method_28498(class_2741.field_12525);
      if (isFunnel
            && (
               hasHorizontalFacing && neighborState.method_11654(class_2741.field_12481) == dir
                  || hasFacing && neighborState.method_11654(class_2741.field_12525) == dir
            )
         || dir.method_10166().method_10178() && neighborState.method_26204() instanceof ChuteBlock) {
         mutState = (class_2680)mutState.method_11657((class_2769)PROPERTY_BY_DIRECTION.get(dir), true);
      } else {
         mutState = (class_2680)mutState.method_11657((class_2769)PROPERTY_BY_DIRECTION.get(dir), false);
      }

      return super.method_9559(mutState, dir, neighborState, level, pos, neighborPos);
   }

   public class_265 method_9530(class_2680 state, class_1922 worldIn, class_2338 pos, class_3726 context) {
      AugerShaftBlock.BarrelSection section = (AugerShaftBlock.BarrelSection)state.method_11654(SECTION);
      if (!(Boolean)state.method_11654(ENCASED) && !section.equals(AugerShaftBlock.BarrelSection.SINGLE)) {
         class_2351 axis = (class_2351)state.method_11654(AXIS);
         return !section.equals(AugerShaftBlock.BarrelSection.MIDDLE)
            ? SimBlockShapes.AUGER_END_SHAPE
               .get(
                  section.equals(AugerShaftBlock.BarrelSection.FRONT)
                     ? class_2350.method_10156(class_2352.field_11060, axis)
                     : class_2350.method_10156(class_2352.field_11056, axis)
               )
            : SimBlockShapes.FOURTEEN_VOXEL_POLE.get(axis);
      } else {
         return class_259.method_1077();
      }
   }

   protected void method_9612(class_2680 state, class_1937 level, class_2338 pos, class_2248 neighborBlock, class_2338 neighborPos, boolean movedByPiston) {
      super.method_9612(state, level, pos, neighborBlock, neighborPos, movedByPiston);
   }

   public class_2351 getRotationAxis(class_2680 state) {
      return (class_2351)state.method_11654(AXIS);
   }

   public Class<AugerShaftBlockEntity> getBlockEntityClass() {
      return AugerShaftBlockEntity.class;
   }

   public class_2591<? extends AugerShaftBlockEntity> getBlockEntityType() {
      return (class_2591<? extends AugerShaftBlockEntity>)SimBlockEntityTypes.AUGER_SHAFT.get();
   }

   public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
      return face.method_10166() == this.getRotationAxis(state);
   }

   public static enum BarrelSection implements class_3542 {
      FRONT,
      MIDDLE,
      END,
      SINGLE;

      public String method_15434() {
         return this.toString().toLowerCase(Locale.ROOT);
      }
   }

   @class_6328
   private static class PlacementHelper extends PoleHelper<class_2351> {
      private PlacementHelper() {
         super(
            state -> state.method_26204() instanceof AugerShaftBlock,
            state -> (class_2351)state.method_11654(RotatedPillarKineticBlock.AXIS),
            RotatedPillarKineticBlock.AXIS
         );
      }

      public Predicate<class_1799> getItemPredicate() {
         return i -> i.method_7909() instanceof class_1747 bi && bi.method_7711() instanceof AugerShaftBlock;
      }

      public Predicate<class_2680> getStatePredicate() {
         return Predicates.or(SimBlocks.AUGER_SHAFT::has, SimBlocks.AUGER_COG::has);
      }

      public PlacementOffset getOffset(class_1657 player, class_1937 world, class_2680 state, class_2338 pos, class_3965 ray) {
         return super.getOffset(player, world, state, pos, ray);
      }
   }
}
