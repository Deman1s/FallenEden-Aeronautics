package dev.simulated_team.simulated.content.blocks.rope.rope_connector;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.api.contraption.BlockMovementChecks;
import com.simibubi.create.api.contraption.BlockMovementChecks.CheckResult;
import com.simibubi.create.foundation.block.IBE;
import dev.ryanhcode.sable.api.block.BlockSubLevelAssemblyListener;
import dev.ryanhcode.sable.api.block.BlockSubLevelCollisionShape;
import dev.simulated_team.simulated.content.blocks.rope.RopeHolderBlock;
import dev.simulated_team.simulated.content.blocks.util.AbstractDirectionalAxisBlock;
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
import net.minecraft.class_2318;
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

public class RopeConnectorBlock
   extends AbstractDirectionalAxisBlock
   implements IBE<RopeConnectorBlockEntity>,
   RopeHolderBlock<RopeConnectorBlockEntity>,
   BlockSubLevelAssemblyListener,
   BlockSubLevelCollisionShape {
   public static final MapCodec<RopeConnectorBlock> CODEC = method_54094(RopeConnectorBlock::new);
   private static final DirectionalAxisShaper SHAPE = DirectionalAxisShaper.make(SimBlockShapes.ROPE_CONNECTOR);
   private static final DirectionalAxisShaper PHYSICS_COLLIDER = DirectionalAxisShaper.make(SimBlockShapes.ROPE_CONNECTOR_COLLIDER);

   public RopeConnectorBlock(class_2251 properties) {
      super(properties);
   }

   protected MapCodec<? extends class_2318> method_53969() {
      return CODEC;
   }

   public class_265 getSubLevelCollisionShape(class_1922 blockGetter, class_2680 state) {
      return PHYSICS_COLLIDER.get((class_2350)state.method_11654(field_10927), (Boolean)state.method_11654(AXIS_ALONG_FIRST_COORDINATE));
   }

   public void method_9536(class_2680 pState, class_1937 pLevel, class_2338 pPos, class_2680 pNewState, boolean pIsMoving) {
      IBE.onRemove(pState, pLevel, pPos, pNewState);
   }

   public Class<RopeConnectorBlockEntity> getBlockEntityClass() {
      return RopeConnectorBlockEntity.class;
   }

   public class_2591<? extends RopeConnectorBlockEntity> getBlockEntityType() {
      return (class_2591<? extends RopeConnectorBlockEntity>)SimBlockEntityTypes.ROPE_CONNECTOR.get();
   }

   @Override
   protected class_2350 getFacingForPlacement(class_1750 context) {
      return context.method_8038();
   }

   @Override
   protected boolean getAxisAlignmentForPlacement(class_1750 context) {
      return context.method_8042().method_10166() != class_2351.field_11048;
   }

   public class_265 method_9530(class_2680 state, class_1922 worldIn, class_2338 pos, class_3726 context) {
      return SHAPE.get((class_2350)state.method_11654(field_10927), (Boolean)state.method_11654(AXIS_ALONG_FIRST_COORDINATE));
   }

   protected class_9062 method_55765(
      class_1799 stack, class_2680 state, class_1937 level, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hitResult
   ) {
      return !level.method_8608() && stack.method_31573(SimTags.Items.DESTROYS_ROPE)
         ? RopeHolderBlock.shearRope(this, level, pos, (class_3222)player)
         : super.method_55765(stack, state, level, pos, player, hand, hitResult);
   }

   static {
      BlockMovementChecks.registerAttachedCheck(
         (state, world, pos, direction) -> {
            class_2680 relativeState = world.method_8320(pos.method_10093(direction));
            if (state.method_26204() instanceof RopeConnectorBlock && state.method_11654(field_10927) == direction.method_10153()) {
               return CheckResult.SUCCESS;
            } else {
               return relativeState.method_26204() instanceof RopeConnectorBlock && relativeState.method_11654(field_10927) == direction
                  ? CheckResult.SUCCESS
                  : CheckResult.PASS;
            }
         }
      );
   }
}
