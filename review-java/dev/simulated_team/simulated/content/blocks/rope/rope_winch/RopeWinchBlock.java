package dev.simulated_team.simulated.content.blocks.rope.rope_winch;

import com.simibubi.create.api.contraption.BlockMovementChecks;
import com.simibubi.create.api.contraption.BlockMovementChecks.CheckResult;
import com.simibubi.create.content.kinetics.base.DirectionalAxisKineticBlock;
import com.simibubi.create.foundation.block.IBE;
import dev.ryanhcode.sable.api.block.BlockSubLevelAssemblyListener;
import dev.ryanhcode.sable.api.block.BlockSubLevelCollisionShape;
import dev.simulated_team.simulated.content.blocks.rope.RopeHolderBlock;
import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.index.SimBlockShapes;
import dev.simulated_team.simulated.index.SimTags;
import dev.simulated_team.simulated.util.DirectionalAxisShaper;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3222;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_9062;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4970.class_2251;

public class RopeWinchBlock
   extends DirectionalAxisKineticBlock
   implements IBE<RopeWinchBlockEntity>,
   RopeHolderBlock<RopeWinchBlockEntity>,
   BlockSubLevelAssemblyListener,
   BlockSubLevelCollisionShape {
   private static final DirectionalAxisShaper ROPE_WINCH = DirectionalAxisShaper.make(SimBlockShapes.ROPE_WINCH);
   private static final DirectionalAxisShaper PHYSICS_COLLIDER = DirectionalAxisShaper.make(SimBlockShapes.ROPE_CONNECTOR_COLLIDER);

   public RopeWinchBlock(class_2251 properties) {
      super(properties);
   }

   public class_2591<? extends RopeWinchBlockEntity> getBlockEntityType() {
      return (class_2591<? extends RopeWinchBlockEntity>)SimBlockEntityTypes.ROPE_WINCH.get();
   }

   public Class<RopeWinchBlockEntity> getBlockEntityClass() {
      return RopeWinchBlockEntity.class;
   }

   protected class_2350 getFacingForPlacement(class_1750 context) {
      return context.method_8038();
   }

   protected boolean getAxisAlignmentForPlacement(class_1750 context) {
      return context.method_8042().method_10166() != class_2351.field_11048;
   }

   public class_265 method_9530(class_2680 state, class_1922 worldIn, class_2338 pos, class_3726 context) {
      return ROPE_WINCH.get((class_2350)state.method_11654(FACING), (Boolean)state.method_11654(AXIS_ALONG_FIRST_COORDINATE));
   }

   protected class_9062 method_55765(
      class_1799 stack, class_2680 state, class_1937 level, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hitResult
   ) {
      return !level.method_8608() && stack.method_31573(SimTags.Items.DESTROYS_ROPE)
         ? RopeHolderBlock.shearRope(this, level, pos, (class_3222)player)
         : super.method_55765(stack, state, level, pos, player, hand, hitResult);
   }

   public class_265 getSubLevelCollisionShape(class_1922 blockGetter, class_2680 state) {
      return PHYSICS_COLLIDER.get((class_2350)state.method_11654(FACING), (Boolean)state.method_11654(AXIS_ALONG_FIRST_COORDINATE));
   }

   static {
      BlockMovementChecks.registerAttachedCheck(
         (state, world, pos, direction) -> {
            class_2680 relativeState = world.method_8320(pos.method_10093(direction));
            if (state.method_26204() instanceof RopeWinchBlock && state.method_11654(FACING) == direction.method_10153()) {
               return CheckResult.SUCCESS;
            } else {
               return relativeState.method_26204() instanceof RopeWinchBlock && relativeState.method_11654(FACING) == direction
                  ? CheckResult.SUCCESS
                  : CheckResult.PASS;
            }
         }
      );
   }
}
