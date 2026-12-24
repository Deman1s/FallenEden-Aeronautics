package dev.simulated_team.simulated.content.blocks.swivel_bearing;

import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.CogwheelBlockItem;
import com.simibubi.create.foundation.block.IBE;
import dev.ryanhcode.sable.api.block.BlockSubLevelAssemblyListener;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimBlocks;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import dev.simulated_team.simulated.util.placement_helpers.CogwheelPlacementExtension;
import net.createmod.catnip.placement.IPlacementHelper;
import net.createmod.catnip.placement.PlacementHelpers;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_259;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class SwivelBearingBlock
   extends DirectionalKineticBlock
   implements IBE<SwivelBearingBlockEntity>,
   IRotate,
   ExtraKinetics.ExtraKineticsBlock,
   BlockSubLevelAssemblyListener {
   public static final class_2746 ASSEMBLED = class_2746.method_11825("assembled");
   public static final class_2746 POWERED = class_2741.field_12484;
   private static final int placementHelperId = PlacementHelpers.register(
      new CogwheelPlacementExtension(i -> i.method_7909() instanceof CogwheelBlockItem, SimBlocks.SWIVEL_BEARING::has)
   );

   public SwivelBearingBlock(class_2251 properties) {
      super(properties);
      this.method_9590((class_2680)((class_2680)this.method_9564().method_11657(ASSEMBLED, false)).method_11657(POWERED, false));
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder.method_11667(new class_2769[]{ASSEMBLED}).method_11667(new class_2769[]{POWERED}));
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
      if (!player.method_7294()) {
         return class_9062.field_47733;
      } else if (player.method_5715()) {
         return class_9062.field_47733;
      } else if (player.method_5998(interactionHand).method_7960()) {
         if (level.field_9236) {
            return class_9062.field_47728;
         } else {
            this.withBlockEntityDo(level, blockPos, be -> be.assembleNextTick = true);
            return class_9062.field_47728;
         }
      } else {
         class_1799 heldItem = player.method_5998(interactionHand);
         IPlacementHelper helper = PlacementHelpers.get(placementHelperId);
         return helper.matchesItem(heldItem)
            ? helper.getOffset(player, level, blockState, blockPos, blockHitResult)
               .placeInWorld(level, (class_1747)heldItem.method_7909(), player, interactionHand, blockHitResult)
            : class_9062.field_47731;
      }
   }

   public class_2351 getRotationAxis(class_2680 blockState) {
      return ((class_2350)blockState.method_11654(FACING)).method_10166();
   }

   public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
      class_2350 facing = (class_2350)state.method_11654(FACING);
      return state.method_11654(ASSEMBLED) ? face == facing.method_10153() : face.method_10166() == facing.method_10166();
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      class_1937 level = context.method_8045();
      class_2338 pos = context.method_8037();
      class_2680 rotated = this.getRotatedBlockState(state, context.method_8038());
      if (!rotated.method_26184(level, context.method_8037())) {
         return class_1269.field_5811;
      } else {
         if (!level.field_9236) {
            this.withBlockEntityDo(level, pos, SwivelBearingBlockEntity::disassemble);
         }

         rotated = this.getRotatedBlockState(level.method_8320(pos), context.method_8038());
         KineticBlockEntity.switchToBlockState(level, pos, this.updateAfterWrenched(rotated, context));
         if (level.method_8320(pos) != state) {
            this.playRotateSound(level, pos);
         }

         return class_1269.field_5812;
      }
   }

   public Class<SwivelBearingBlockEntity> getBlockEntityClass() {
      return SwivelBearingBlockEntity.class;
   }

   public class_2591<? extends SwivelBearingBlockEntity> getBlockEntityType() {
      return (class_2591<? extends SwivelBearingBlockEntity>)SimBlockEntityTypes.SWIVEL_BEARING.get();
   }

   @Override
   public IRotate getExtraKineticsRotationConfiguration() {
      return SwivelBearingBlockEntity.SwivelBearingCogwheelBlockEntity.EXTRA_COGWHEEL_CONFIG;
   }

   protected class_265 method_9530(class_2680 blockState, class_1922 blockGetter, class_2338 blockPos, class_3726 collisionContext) {
      return blockState.method_11654(ASSEMBLED)
         ? SimBlockShapes.SWIVEL_BEARING_ASSEMBLED.get((class_2350)blockState.method_11654(FACING))
         : class_259.method_1077();
   }

   public void beforeMove(class_3218 originLevel, class_3218 resultingLevel, class_2680 newState, class_2338 oldPos, class_2338 newPos) {
      this.withBlockEntityDo(originLevel, oldPos, SwivelBearingBlockEntity::beforeAssembly);
   }

   public void afterMove(class_3218 originLevel, class_3218 resultingLevel, class_2680 newState, class_2338 oldPos, class_2338 newPos) {
      this.withBlockEntityDo(resultingLevel, newPos, SwivelBearingBlockEntity::associatePlateWithParent);
   }
}
