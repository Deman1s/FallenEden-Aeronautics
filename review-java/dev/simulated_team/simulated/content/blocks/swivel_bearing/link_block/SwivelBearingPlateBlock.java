package dev.simulated_team.simulated.content.blocks.swivel_bearing.link_block;

import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.foundation.block.IBE;
import dev.ryanhcode.sable.api.block.BlockSubLevelAssemblyListener;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimBlocks;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4970.class_2251;

public class SwivelBearingPlateBlock extends DirectionalKineticBlock implements IBE<SwivelBearingPlateBlockEntity>, BlockSubLevelAssemblyListener {
   public SwivelBearingPlateBlock(class_2251 properties) {
      super(properties);
   }

   public boolean hasShaftTowards(class_4538 world, class_2338 pos, class_2680 state, class_2350 face) {
      return face == state.method_11654(FACING);
   }

   public void beforeMove(class_3218 originLevel, class_3218 resultingLevel, class_2680 newState, class_2338 oldPos, class_2338 newPos) {
      this.withBlockEntityDo(originLevel, oldPos, SwivelBearingPlateBlockEntity::beforeAssembly);
   }

   public class_2351 getRotationAxis(class_2680 state) {
      return ((class_2350)state.method_11654(FACING)).method_10166();
   }

   public Class<SwivelBearingPlateBlockEntity> getBlockEntityClass() {
      return SwivelBearingPlateBlockEntity.class;
   }

   public class_2591<? extends SwivelBearingPlateBlockEntity> getBlockEntityType() {
      return (class_2591<? extends SwivelBearingPlateBlockEntity>)SimBlockEntityTypes.SWIVEL_BEARING_LINK_BLOCK.get();
   }

   protected class_265 method_9549(class_2680 blockState, class_1922 blockGetter, class_2338 blockPos, class_3726 collisionContext) {
      return SimBlockShapes.SWIVEL_BEARING_PLATE_COLLISION.get((class_2350)blockState.method_11654(FACING));
   }

   protected class_265 method_9530(class_2680 blockState, class_1922 blockGetter, class_2338 blockPos, class_3726 collisionContext) {
      return SimBlockShapes.SWIVEL_BEARING_PLATE.get((class_2350)blockState.method_11654(FACING));
   }

   protected class_265 method_25959(class_2680 state, class_1922 level, class_2338 pos) {
      return SimBlockShapes.SWIVEL_BEARING_PLATE.get((class_2350)state.method_11654(FACING));
   }

   protected class_9062 method_55765(
      class_1799 stack, class_2680 state, class_1937 level, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hitResult
   ) {
      if (!player.method_7294()) {
         return class_9062.field_47733;
      } else if (player.method_5715()) {
         return class_9062.field_47733;
      } else {
         if (player.method_5998(hand).method_7960()) {
            if (level.field_9236) {
               return class_9062.field_47728;
            }

            this.withBlockEntityDo(level, pos, SwivelBearingPlateBlockEntity::setParentAssembleNextTick);
         }

         return super.method_55765(stack, state, level, pos, player, hand, hitResult);
      }
   }

   public class_1269 onWrenched(class_2680 state, class_1838 context) {
      return class_1269.field_5811;
   }

   public class_1799 method_9574(class_4538 level, class_2338 pos, class_2680 state) {
      return SimBlocks.SWIVEL_BEARING.asStack();
   }

   public void afterMove(class_3218 originLevel, class_3218 resultingLevel, class_2680 newState, class_2338 oldPos, class_2338 newPos) {
      this.withBlockEntityDo(resultingLevel, newPos, SwivelBearingPlateBlockEntity::fixParentLinkingWhenMoved);
   }
}
